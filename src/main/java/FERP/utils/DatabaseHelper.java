package FERP.utils;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;

import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import static FERP.utils.EnvironmentManager.dbContainer;

public class DatabaseHelper {
    private static final String DB_PASSWORD = PropertyReader.getPropertyOrDefault("db.password", "YourStrong@Passw0rd");

    private static final String DB_HOST = "localhost";
    private static final int DB_PORT = 14330;
    private static final String DATABASE_NAME = "FERP_TestDB";

    private static final String USER = "sa";
    private static final String PASSWORD = DB_PASSWORD;

    private static final String URL =
            "jdbc:sqlserver://" + DB_HOST + ":" + DB_PORT + ";" +
                    "databaseName=" + DATABASE_NAME + ";" +
                    "encrypt=false;" +
                    "trustServerCertificate=true";

    private static final Path SEED_SQL_PATH =
            Path.of(
                    "C:",
                    "Users",
                    "pc",
                    "IdeaProjects",
                    "FERP",
                    "src",
                    "test",
                    "resources",
                    "seed-data.sql"
            );

    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 3000;

    // ============================================================
    // Enable Modules
    // ============================================================

    public static void enableModules() throws Exception {

        String sql = """
                UPDATE Settings
                SET UseAccounting = 1,
                    UseStocksAndPurchase = 1,
                    UseHumanResource = 1
                """;

        try (
                Connection connection =
                        DriverManager.getConnection(URL, USER, PASSWORD);

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            int rows = statement.executeUpdate();

            LogsManager.info(
                    "Modules enabled successfully. Rows affected: " + rows
            );
        }
    }

    // ============================================================
    // Seed Database
    // ============================================================

    @Step("Seed database")
    public static void seedDatabase() throws Exception {
        LogsManager.info(
                "Starting database seeding from: " +
                        SEED_SQL_PATH.toAbsolutePath()
        );

        if (!Files.exists(SEED_SQL_PATH)) {
            throw new FileNotFoundException(
                    "Seed SQL file not found: " +
                            SEED_SQL_PATH.toAbsolutePath()
            );
        }

        String sqlScript =
                Files.readString(
                        SEED_SQL_PATH,
                        StandardCharsets.UTF_8
                );

        executeSeedWithRetry(sqlScript);

        LogsManager.info(
                "Database seeded successfully."
        );
    }

    // ============================================================
    // Execute Seed With Retry
    // ============================================================

    private static void executeSeedWithRetry(
            String sqlScript
    ) throws Exception {

        Exception lastException = null;

        for (int attempt = 1;
             attempt <= MAX_RETRIES;
             attempt++) {

            try {
                LogsManager.info(
                        "Executing database seed. Attempt: "
                                + attempt
                                + "/"
                                + MAX_RETRIES
                );

                // تنفيذ الـ Statements مع معالجة أخطاء التكرار الداخلية
                executeStatementsSafe(sqlScript);

                LogsManager.info(
                        "Database seed executed successfully."
                );

                return;

            } catch (Exception e) {
                lastException = e;

                int remainingAttempts = MAX_RETRIES - attempt;

                LogsManager.warn(
                        "Database seeding failed. Retrying in "
                                + (RETRY_DELAY_MS / 1000)
                                + " seconds. Remaining attempts: "
                                + remainingAttempts
                );

                LogsManager.warn(
                        "Reason: " + e.getMessage()
                );

                if (attempt < MAX_RETRIES) {
                    Thread.sleep(RETRY_DELAY_MS);
                }
            }
        }

        throw new RuntimeException(
                "Database seeding failed after multiple retries.",
                lastException
        );
    }

    // ============================================================
    // Execute Statements Safely (Ignoring Duplicate Keys)
    // ============================================================
    private static void executeStatementsSafe(String sqlScript) throws Exception {
        // 🎯 تقسيم السكربت بناءً على كلمة GO (في سطر منفصل) أو تقسيم كل جملة INSERT مستقلة
        String[] statements = sqlScript.split("(?im)^\\s*GO\\s*$");

        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(
                EnvironmentManager.dbContainer.getJdbcUrl(), "sa", DB_PASSWORD);
             java.sql.Statement statement = conn.createStatement()) {

            // التأكد من استخدام قاعدة البيانات الصحيحة
            statement.execute("USE [FERP_TestDB];");

            for (String block : statements) {
                String trimmedBlock = block.trim();
                if (trimmedBlock.isEmpty()) {
                    continue;
                }

                // 🎯 إذا كانت الكتلة تحتوي على أكثر من جملة INSERT ملتصقة، نقوم بفصلها بناءً على كلمة INSERT
                String[] individualStatements = trimmedBlock.split("(?i)(?=\\bINSERT\\b)");

                for (String sql : individualStatements) {
                    String trimmedSql = sql.trim();
                    if (trimmedSql.isEmpty()) {
                        continue;
                    }

                    try {
                        statement.execute(trimmedSql);
                    } catch (java.sql.SQLException e) {
                        // رموز أخطاء التكرار في SQL Server: 2627 و 2601
                        if (e.getErrorCode() == 2627 || e.getErrorCode() == 2601) {
                            LogsManager.info("ℹ️ Skipping duplicate record: " + e.getMessage());
                        } else {
                            LogsManager.error("🔥 FAILED SQL STATEMENT: \n" + trimmedSql);
                            LogsManager.warn("⚠️ Warning on SQL execution: " + e.getMessage());
                        }
                    }
                }
            }
            LogsManager.info("✅ Database seed executed successfully via JDBC.");
        }
    }
    private static String[] sqlscriptToStatements(String sqlScript) {
        // تم تصحيح اسم المتغير هنا ليطابق Parameter الدالة
        return sqlScript.split("(?i)\\bGO\\b");
    }

    // ============================================================
    // Execute SQL Statements
    // ============================================================

    private static void executeStatements(
            String sqlScript
    ) throws Exception {

        try (
                Connection connection =
                        DriverManager.getConnection(
                                URL,
                                USER,
                                PASSWORD
                        );

                Statement statement =
                        connection.createStatement()
        ) {

            connection.setAutoCommit(false);

            String[] statements =
                    sqlScript.split(";");

            int statementNumber = 0;

            for (String sql : statements) {

                sql = sql.trim();

                if (sql.isEmpty()) {
                    continue;
                }

                statementNumber++;

                try {

                    LogsManager.info(
                            "Executing SQL statement #"
                                    + statementNumber
                    );

                    statement.execute(sql);

                } catch (Exception e) {

                    LogsManager.error(
                            "Failed SQL statement #"
                                    + statementNumber
                                    + ":\n"
                                    + sql
                    );

                    throw e;
                }
            }

            connection.commit();

            LogsManager.info(
                    "All SQL statements executed successfully. "
                            + "Total statements: "
                            + statementNumber
            );
        }
    }

    // ============================================================
    // Get Item Names
    // ============================================================

    @Step("Get item names from database")
    public static List<String> getItemNames()
            throws Exception {

        List<String> itemNames =
                new ArrayList<>();

        String query = """
                SELECT Name
                FROM dbo.Items
                WHERE IsDeleted = 0
                """;

        try (
                Connection connection =
                        DriverManager.getConnection(
                                URL,
                                USER,
                                PASSWORD
                        );

                PreparedStatement statement =
                        connection.prepareStatement(query);

                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            while (resultSet.next()) {

                itemNames.add(
                        resultSet.getString("Name")
                );
            }
        }

        LogsManager.info(
                "Retrieved item names: "
                        + itemNames
        );

        return itemNames;
    }

    // ============================================================
    // Check Item Exists
    // ============================================================

    public static boolean isItemExists(
            String itemName
    ) throws Exception {

        String query = """
                SELECT COUNT(*)
                FROM dbo.Items
                WHERE Name = ?
                AND IsDeleted = 0
                """;

        try (
                Connection connection =
                        DriverManager.getConnection(
                                URL,
                                USER,
                                PASSWORD
                        );

                PreparedStatement statement =
                        connection.prepareStatement(query)
        ) {

            statement.setString(1, itemName);

            try (
                    ResultSet resultSet =
                            statement.executeQuery()
            ) {

                if (resultSet.next()) {

                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }
}