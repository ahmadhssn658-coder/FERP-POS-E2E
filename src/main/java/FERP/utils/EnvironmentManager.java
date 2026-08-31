package FERP.utils;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import com.github.dockerjava.api.model.ExposedPort;
import com.github.dockerjava.api.model.PortBinding;
import com.github.dockerjava.api.model.Ports;
import org.testcontainers.containers.Container;
import org.testcontainers.containers.MSSQLServerContainer; // 👈 تأكد من إضافة هذا الـ Import

import java.time.Duration;
import java.time.Instant;

public class EnvironmentManager {

    private static final int SQL_CONTAINER_PORT = 1433;
    private static final int FIXED_DB_PORT = 14330;
    private static final String DB_PASSWORD = PropertyReader.getPropertyOrDefault("db.password", "YourStrong@Passw0rd");
    private static final String TEST_DB_NAME = "FERP_TestDB";
    private static final String MASTER_DB_NAME = "HashediDB";

    // تعريف الـ Container الخاص بـ SQL Server بشكل صحيح
    public static final MSSQLServerContainer<?> dbContainer =
            new MSSQLServerContainer<>("mcr.microsoft.com/mssql/server:2022-latest")
                    .acceptLicense()
                    .withPassword(DB_PASSWORD)
                    .withCreateContainerCmdModifier(cmd ->
                            cmd.getHostConfig().withPortBindings(
                                    new PortBinding(
                                            Ports.Binding.bindPort(FIXED_DB_PORT),
                                            new ExposedPort(SQL_CONTAINER_PORT)
                                    )
                            )
                    );

    public static void startDatabaseContainer() {
        LogsManager.info("Starting SQL Server Testcontainer...");
        try {
            if (!dbContainer.isRunning()) {
                dbContainer.start();
            }
        } catch (Exception e) {
            LogsManager.fatal("❌ SQL Server container failed: " + e.getMessage());
            throw e;
        }
        LogsManager.info("✅ SQL Server container started. JDBC URL: " + dbContainer.getJdbcUrl());
    }

    public static void waitForSqlServer() throws Exception {
        LogsManager.info("Waiting for SQL Server...");
        Instant timeout = Instant.now().plus(Duration.ofSeconds(90));
        Exception lastException = null;

        while (Instant.now().isBefore(timeout)) {
            try {
                Container.ExecResult result = dbContainer.execInContainer(
                        "/opt/mssql-tools18/bin/sqlcmd",
                        "-S", "localhost", "-U", "sa", "-P", DB_PASSWORD, "-C", "-Q", "SELECT 1"
                );
                if (result.getExitCode() == 0) {
                    LogsManager.info("✅ SQL Server is READY.");
                    return;
                }
            } catch (Exception e) {
                lastException = e;
            }
            Thread.sleep(2000);
        }
        throw new IllegalStateException("SQL Server did not become ready within 90 seconds.", lastException);
    }

    public static void initializeDatabases() throws Exception {
        LogsManager.info("Initializing databases: " + MASTER_DB_NAME + " & " + TEST_DB_NAME);
        String sql = "IF DB_ID(N'" + MASTER_DB_NAME + "') IS NULL BEGIN CREATE DATABASE [" + MASTER_DB_NAME + "]; END; " +
                "IF DB_ID(N'" + TEST_DB_NAME + "') IS NULL BEGIN CREATE DATABASE [" + TEST_DB_NAME + "]; END;";
        executeSql(sql);
        LogsManager.info("✅ All Required Databases Created and Checked.");
    }

    public static void executeSql(String sql) throws Exception {
        Container.ExecResult result = dbContainer.execInContainer(
                "/opt/mssql-tools18/bin/sqlcmd",
                "-S", "localhost", "-U", "sa", "-P", DB_PASSWORD, "-C", "-Q", sql
        );
        if (result.getExitCode() != 0) {
            throw new RuntimeException("SQL execution failed: " + result.getStderr());
        }
    }

    public static void stopContainer() {
        try {
            if (dbContainer != null && dbContainer.isRunning()) {
                dbContainer.stop();
                LogsManager.info("✅ SQL Server container stopped.");
            }
        } catch (Exception e) {
            LogsManager.fatal("❌ Failed to stop SQL container: " + e.getMessage());
        }
    }
}