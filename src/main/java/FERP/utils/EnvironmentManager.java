package FERP.utils;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import com.github.dockerjava.api.model.ExposedPort;
import com.github.dockerjava.api.model.PortBinding;
import com.github.dockerjava.api.model.Ports;
import org.testcontainers.containers.Container;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.MSSQLServerContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.lifecycle.Startables;
import org.testcontainers.utility.MountableFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;

public class EnvironmentManager {

    // ============================================================
    // FERP SQL Server Configuration
    // ============================================================
    private static final int SQL_CONTAINER_PORT = 1433;
    private static final int FIXED_DB_PORT = 14330;
    private static final String DB_PASSWORD = PropertyReader.getPropertyOrDefault("db.password", "YourStrong@Passw0rd");
    private static final String TEST_DB_NAME = "FERP_TestDB";
    private static final String MASTER_DB_NAME = "HashediDB";

    // ============================================================
    // POS MongoDB Configuration
    // ============================================================
    private static final int MONGO_CONTAINER_PORT = 27017;
    private static final int FIXED_MONGO_PORT = 27018;
    private static final Path POS_BACKUP_PATH = Path.of(System.getProperty("user.dir"), "src", "test", "resources", "Automation");
    private static final String MONGO_CONTAINER_BACKUP_PATH = "/tmp/Automation";

    // ============================================================
    // Containers
    // ============================================================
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

    public static GenericContainer<?> posMongoContainer;

    // ============================================================
    // Combined Lifecycle (Parallel Start / Stop)
    // ============================================================
    public static void startAllContainers() {
        LogsManager.info("⏳ Starting FERP (SQL Server) & POS (MongoDB) containers in parallel...");
        initPosMongoContainer();
        Startables.deepStart(dbContainer, posMongoContainer).join();
        LogsManager.info("✅ Both SQL Server (port " + FIXED_DB_PORT + ") & POS MongoDB (port " + FIXED_MONGO_PORT + ") containers started.");
    }

    public static void stopAllContainers() {
        stopPosMongoContainer();
        stopContainer();
    }

    // ============================================================
    // FERP SQL Server Lifecycle
    // ============================================================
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

    // ============================================================
    // POS MongoDB Lifecycle
    // ============================================================
    private static void initPosMongoContainer() {
        if (posMongoContainer != null) {
            return;
        }

        if (!Files.exists(POS_BACKUP_PATH)) {
            throw new IllegalStateException("❌ POS MongoDB backup folder not found at: " + POS_BACKUP_PATH.toAbsolutePath());
        }

        posMongoContainer = new GenericContainer<>("mongo:4.4")
                .withExposedPorts(MONGO_CONTAINER_PORT)
                .withCopyFileToContainer(MountableFile.forHostPath(POS_BACKUP_PATH), MONGO_CONTAINER_BACKUP_PATH)
                .waitingFor(Wait.forListeningPort().withStartupTimeout(Duration.ofSeconds(60)))
                .withCreateContainerCmdModifier(cmd ->
                        cmd.getHostConfig().withPortBindings(
                                new PortBinding(
                                        Ports.Binding.bindPort(FIXED_MONGO_PORT),
                                        new ExposedPort(MONGO_CONTAINER_PORT)
                                )
                        )
                );
    }

    public static void startPosMongoContainer() {
        LogsManager.info("Starting POS MongoDB Testcontainer on port " + FIXED_MONGO_PORT + "...");
        try {
            initPosMongoContainer();
            if (!posMongoContainer.isRunning()) {
                posMongoContainer.start();
            }
            LogsManager.info("✅ POS MongoDB container started on localhost:" + FIXED_MONGO_PORT);
        } catch (Exception e) {
            LogsManager.fatal("❌ POS MongoDB container failed: " + e.getMessage());
            throw e;
        }
    }

    public static void stopPosMongoContainer() {
        try {
            if (posMongoContainer != null && posMongoContainer.isRunning()) {
                posMongoContainer.stop();
                LogsManager.info("✅ POS MongoDB container stopped.");
            }
        } catch (Exception e) {
            LogsManager.fatal("❌ Failed to stop POS MongoDB container: " + e.getMessage());
        } finally {
            posMongoContainer = null;
        }
    }
}