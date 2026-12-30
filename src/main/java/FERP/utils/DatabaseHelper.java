package FERP.utils;

import FERP.pages.DataObject;
import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.testng.Assert;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseHelper {

    // ============================================================
    // Database Configuration
    // ============================================================
    private static final String DB_HOST = "localhost";
    private static final int DB_PORT = 14330;
    private static final String DATABASE_NAME = "FERP_TestDB";
    private static final String USER = "sa";
    private static final String DB_PASSWORD = PropertyReader.getPropertyOrDefault("db.password", "YourStrong@Passw0rd");
    private static final String CONTAINER_NAME = "recursing_black"; // اسم حاوية الدوكر

    // URLs
    private static final String MASTER_URL = "jdbc:sqlserver://" + DB_HOST + ":" + DB_PORT + ";databaseName=master;encrypt=false;trustServerCertificate=true";
    private static final String TEST_DB_URL = "jdbc:sqlserver://" + DB_HOST + ":" + DB_PORT + ";databaseName=" + DATABASE_NAME + ";encrypt=false;trustServerCertificate=true";

    // Seeding Configuration
    private static final Path SEED_SQL_PATH = Path.of(System.getProperty("user.dir"), "src", "test", "resources", "seed-data.sql");
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 3000;

    // ============================================================
    // Connection Providers
    // ============================================================
    private static Connection getMasterConnection() throws SQLException {
        // 1. جلب رابط الاتصال الديناميكي من Testcontainers مباشرة
        String dynamicJdbcUrl = EnvironmentManager.dbContainer.getJdbcUrl();

        // 2. تعديل الرابط ليتصل بقاعدة بيانات master بدلاً من القاعدة الافتراضية
        String masterUrl = dynamicJdbcUrl + ";databaseName=master;encrypt=false;trustServerCertificate=true";

        return DriverManager.getConnection(masterUrl, USER, DB_PASSWORD);
    }

    private static Connection getTestDbConnection() throws SQLException {
        // جلب الرابط الخاص بقاعدة بيانات الاختبار
        String testDbUrl = EnvironmentManager.dbContainer.getJdbcUrl() + ";databaseName=" + DATABASE_NAME + ";encrypt=false;trustServerCertificate=true";
        return DriverManager.getConnection(testDbUrl, USER, DB_PASSWORD);
    }

    // ============================================================
    // Database Restoration (Docker Backup Method)
    // ============================================================
    @Step("Restore Clean Database from Backup")
    public static void restoreDatabase() {
        copyBackupToDocker();
        String dockerPath = "/var/opt/mssql/data/Clean_FERP_DB.bak";

        String restoreScript =
                "USE master; " +
                        "ALTER DATABASE [" + DATABASE_NAME + "] SET SINGLE_USER WITH ROLLBACK IMMEDIATE; " +
                        "RESTORE DATABASE [" + DATABASE_NAME + "] FROM DISK = '" + dockerPath + "' WITH REPLACE; " +
                        "ALTER DATABASE [" + DATABASE_NAME + "] SET MULTI_USER;";

        try (Connection conn = getMasterConnection();
             Statement stmt = conn.createStatement()) {
            LogsManager.info("⏳ Restoring database: " + DATABASE_NAME);
            stmt.execute(restoreScript);
            LogsManager.info("✅ Database restored successfully! The environment is clean.");
        } catch (Exception e) {
            LogsManager.error("❌ Failed to restore database: " + e.getMessage());
            throw new RuntimeException("Database Restore Failed!", e);
        }
    }



    private static void copyBackupToDocker() {
        try {
            String windowsBackupPath = Path.of(System.getProperty("user.dir"), "src", "test", "resources", "Clean_FERP_DB.bak").toString();

            // 🔥 هنا السر: جلب الـ ID الخاص بالحاوية الحالية من Testcontainers
            String containerId = EnvironmentManager.dbContainer.getContainerId();

            // استخدام الـ ID الجديد كهدف للنسخ
            String dockerDestination = containerId + ":/var/opt/mssql/data/Clean_FERP_DB.bak";

            LogsManager.info("🔄 Copying backup file to dynamic container: " + containerId);

            ProcessBuilder pb = new ProcessBuilder("docker", "cp", windowsBackupPath, dockerDestination);
            Process process = pb.start();
            process.waitFor();

            if (process.exitValue() == 0) {
                LogsManager.info("✅ Backup copied to Docker successfully.");
            } else {
                LogsManager.warn("⚠️ Docker CP failed. Check container state.");
            }
        } catch (Exception e) {
            LogsManager.error("❌ Error executing docker cp: " + e.getMessage());
        }
    }


    // ============================================================
    // Enable Modules
    // ============================================================
    @Step("Enable System Modules")
    public static void enableModules() throws Exception {
        String sql = "UPDATE Settings SET UseAccounting = 1, UseStocksAndPurchase = 1, UseHumanResource = 1";
        try (Connection connection = getTestDbConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            int rows = statement.executeUpdate();
            LogsManager.info("✅ Modules enabled successfully. Rows affected: " + rows);
        }
    }

    // ============================================================
    // Seed Database
    // ============================================================
    @Step("Seed database")
    public static void seedDatabase() throws Exception {
        LogsManager.info("Starting database seeding from: " + SEED_SQL_PATH.toAbsolutePath());
        if (!Files.exists(SEED_SQL_PATH)) {
            throw new FileNotFoundException("Seed SQL file not found: " + SEED_SQL_PATH);
        }

        String sqlScript = Files.readString(SEED_SQL_PATH, StandardCharsets.UTF_8);

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                LogsManager.info("Executing database seed. Attempt: " + attempt + "/" + MAX_RETRIES);
                executeStatementsSafe(sqlScript);
                LogsManager.info("✅ Database seeded successfully.");
                return;
            } catch (Exception e) {
                LogsManager.warn("Database seeding failed. Retrying in " + (RETRY_DELAY_MS / 1000) + "s. Reason: " + e.getMessage());
                if (attempt < MAX_RETRIES) Thread.sleep(RETRY_DELAY_MS);
                else throw new RuntimeException("Database seeding failed after multiple retries.", e);
            }
        }
    }

    private static void executeStatementsSafe(String sqlScript) throws Exception {
        // تقسيم السكربت بناءً على كلمة GO أو الفاصلة المنقوطة
        String[] statements = sqlScript.split("(?im)^\\s*GO\\s*$|;");

        try (Connection conn = getTestDbConnection();
             Statement statement = conn.createStatement()) {

            for (String sql : statements) {
                String trimmedSql = sql.trim();
                if (trimmedSql.isEmpty()) continue;

                try {
                    statement.execute(trimmedSql);
                } catch (SQLException e) {
                    // تجاهل الأخطاء الخاصة بالقيم المكررة (Duplicate Keys)
                    if (e.getErrorCode() == 2627 || e.getErrorCode() == 2601) {
                        LogsManager.info("ℹ️ Skipping duplicate record.");
                    } else {
                        LogsManager.error("🔥 FAILED SQL STATEMENT: \n" + trimmedSql);
                        LogsManager.warn("⚠️ Warning: " + e.getMessage());
                    }
                }
            }
        }
    }

    // ============================================================
    // Queries
    // ============================================================
    @Step("Get item names from database")
    public static List<String> getItemNames() throws Exception {
        List<String> itemNames = new ArrayList<>();
        String query = "SELECT Name FROM dbo.Items WHERE IsDeleted = 0";

        try (Connection connection = getTestDbConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                itemNames.add(resultSet.getString("Name"));
            }
        }
        LogsManager.info("Retrieved item names: " + itemNames);
        return itemNames;
    }

    @Step("Check if item exists: {0}")
    public static boolean isItemExists(String itemName) throws Exception {
        String query = "SELECT COUNT(*) FROM dbo.Items WHERE Name = ? AND IsDeleted = 0";

        try (Connection connection = getTestDbConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, itemName);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }
        return false;
    }


    // 1. إضافة DataObject. هنا
    public static Map<String, DataObject.ItemCostData> getExpectedItemCostsFromDB() {

        Map<String, DataObject.ItemCostData> dbData = new HashMap<>();

        String url = "jdbc:sqlserver://localhost:14330;databaseName=FERP_TestDB;encrypt=true;trustServerCertificate=true;";
        String user = "sa";
        String password = "YourStrong@Passw0rd";

        // 1. تحديث استعلام SQL للربط مع جدول ItemUnits وجلب معامل التحويل (Conversion Factor)
        String query = "SELECT S.Name AS StockName, I.Name AS ItemName, IU.SizeFromMainUnit AS ConversionFactor, " +
                "IC.AvailableQuantity, IC.CostAverage " +
                "FROM ItemCosts IC " +
                "INNER JOIN Items I ON IC.ItemId = I.Id " +
                "INNER JOIN Stocks S ON IC.StockId = S.Id " +
                "LEFT JOIN ItemUnits IU ON IU.ItemId = I.Id AND IU.IsReportUnit = 1";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String stockName = rs.getString("StockName").trim();
                String itemName = rs.getString("ItemName").trim();

                // 2. قراءة معامل التحويل (Conversion Factor)
                double conversionFactor = rs.getDouble("ConversionFactor");

                // حماية الكود: إذا كانت القيمة 0 أو لم يجد النظام معامل تحويل، نجعله 1 لتجنب مشاكل القسمة
                if (conversionFactor == 0) {
                    conversionFactor = 1.0;
                }

                double availableQty = rs.getDouble("AvailableQuantity");
                double costAvg = rs.getDouble("CostAverage");

                // 3. تمرير معامل التحويل إلى DataObject (بدلاً من unitName)
                dbData.put(stockName + "_" + itemName, new DataObject.ItemCostData(availableQty, costAvg, conversionFactor));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            Assert.fail("Failed to connect to the database or execute query: " + e.getMessage());
        }
        return dbData;
    }
}
