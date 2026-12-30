package Tests;

import FERP.driver.GUIDriver;
import FERP.driver.WebDriverProvider;
import FERP.pages.LoginPage;
import FERP.utils.DatabaseHelper;
import FERP.utils.EnvironmentManager;
import FERP.utils.IISManager;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest implements WebDriverProvider {

    private static final int IIS_RESTART_WAIT_SECONDS = 4;
    private static boolean isModulesEnabled = false;

    protected GUIDriver guiDriver;

    // ============================================================
    // Suite Lifecycle (FERP Infrastructure Only)
    // ============================================================
    @BeforeSuite(alwaysRun = true)
    public void startFerpEnvironment() throws Exception {
        LogsManager.info("======== Starting FERP Test Environment ========");
        IISManager.validateEnvironment();
        IISManager.backupWebConfig();

        EnvironmentManager.startDatabaseContainer();
        EnvironmentManager.waitForSqlServer();
        EnvironmentManager.initializeDatabases();

        IISManager.updateWebConfig();
        IISManager.recycleAndRestartWebsite(IIS_RESTART_WAIT_SECONDS);
        LogsManager.info("✅ FERP Test Environment READY");
    }

    @AfterSuite(alwaysRun = true)
    public void stopFerpEnvironment() {
        LogsManager.info("======== Stopping FERP Test Environment ========");

        runSafely("Restore FERP IIS & Web.config", () -> {
            IISManager.restoreWebConfig();
            IISManager.recycleIISAppPool();
        });

        runSafely("Stop FERP SQL Container", EnvironmentManager::stopContainer);
        LogsManager.info("✅ FERP environment cleanup finished.");
    }

    // ============================================================
    // Class Lifecycle (Browser & FERP Login)
    // ============================================================
    @BeforeClass(alwaysRun = true)
    public void setupFerpE2E() throws Exception {
        LogsManager.info("======== Initializing FERP Browser ========");
        guiDriver = new GUIDriver();
        if (guiDriver.get() == null) {
            throw new RuntimeException("❌ WebDriver initialization failed.");
        }

        LoginPage loginPage = new LoginPage(guiDriver);
        loginPage.navigateToLoginPage();

        if (!isModulesEnabled) {
            DatabaseHelper.enableModules();
            IISManager.recycleAndRestartWebsite(IIS_RESTART_WAIT_SECONDS);
            guiDriver.browser().refreshPage();
            isModulesEnabled = true;
        }

        loginPage.enterUsernameAndPassword()
                .clickLoginButton();

        LogsManager.info("✅ FERP browser initialized and login completed.");
    }

    @AfterClass(alwaysRun = true)
    public void tearDownFerp() {
        if (guiDriver != null) {
            try {
                guiDriver.quitDriver();
                LogsManager.info("✅ FERP Browser closed successfully.");
            } catch (Exception e) {
                LogsManager.fatal("❌ WebDriver cleanup failed: " + e.getMessage());
            }
        }
    }

    @Override
    public WebDriver getDriver() {
        return guiDriver != null ? guiDriver.get() : null;
    }

    private void runSafely(String taskName, ThrowingRunnable action) {
        try {
            action.run();
        } catch (Exception e) {
            LogsManager.error("❌ Failed during [" + taskName + "]: " + e.getMessage());
        }
    }

    @FunctionalInterface
    private interface ThrowingRunnable {
        void run() throws Exception;
    }
}