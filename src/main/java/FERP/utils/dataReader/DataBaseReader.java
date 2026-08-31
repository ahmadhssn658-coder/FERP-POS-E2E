package FERP.utils.dataReader;

import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataBaseReader {

    private static Connection connection;

    @Step("Connect to FERP SQL Database")
    public static void connectToSQLDatabase() {
        try {
            if (connection != null && !connection.isClosed()) {
                return; // الاتصال مفتوح بالفعل
            }

            // سحب القيم ديناميكياً من ملفات الـ properties
            String dbUrl = PropertyReader.getProperty("db.url");
            String user = PropertyReader.getProperty("db.user");
            String pass = PropertyReader.getProperty("db.password");

            if (dbUrl.isEmpty()) {
                // قيم افتراضية مطابقة للإعدادات التي استخرجناها من جهازك
                dbUrl = "jdbc:sqlserver://localhost;instanceName=YSEFA;databaseName=Quiz;encrypt=true;trustServerCertificate=true;";
            }

            // إذا كنت تستخدم Windows Authentication، لن تحتاج ليوزر وباسورد
            if (user != null && !user.isEmpty()) {
                connection = DriverManager.getConnection(dbUrl, user, pass);
            } else {
                connection = DriverManager.getConnection(dbUrl);
            }

            LogsManager.info("✅ Successfully connected to FERP SQL Database.");
        } catch (Exception e) {
            LogsManager.error("❌ Failed to connect to SQL Database: " + e.getMessage());
        }
    }

    @Step("Close SQL Database Connection")
    public static void closeSQLConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                LogsManager.info("🔌 SQL Database connection closed safely.");
            }
        } catch (Exception e) {
            LogsManager.error("❌ Failed to close SQL connection: " + e.getMessage());
        }
    }





}