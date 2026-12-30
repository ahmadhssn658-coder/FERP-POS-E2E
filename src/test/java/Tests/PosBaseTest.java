package Tests;

import FERP.driver.GUIDriver;
import FERP.driver.WebDriverProvider;
import FERP.utils.EnvironmentManager;
import FERP.utils.PosDatabaseHelper;
import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class PosBaseTest implements WebDriverProvider {

    private static final String DEFAULT_POS_URL = "http://localhost:42001";

    protected GUIDriver guiDriver;

    // ============================================================
    // Suite Lifecycle (POS Infrastructure Only)
    // ============================================================
    @BeforeSuite(alwaysRun = true)
    public void startPosEnvironment() {
        LogsManager.info("======== Starting POS Test Environment ========");
        EnvironmentManager.startPosMongoContainer();
        PosDatabaseHelper.restorePosDatabase();
        PosDatabaseHelper.recyclePosAppPool();
        LogsManager.info("✅ POS Test Environment READY");
    }

    @AfterSuite(alwaysRun = true)
    public void stopPosEnvironment() {
        LogsManager.info("======== Stopping POS Test Environment ========");
        try {
            EnvironmentManager.stopPosMongoContainer();
        } catch (Exception e) {
            LogsManager.error("❌ Failed to stop POS MongoDB container: " + e.getMessage());
        }
        LogsManager.info("✅ POS environment cleanup finished.");
    }

    // ============================================================
    // Class Lifecycle (Browser & POS Navigation)
    // ============================================================
    @BeforeClass(alwaysRun = true)
    public void setupPosE2E() {
        LogsManager.info("======== Initializing POS Browser ========");
        guiDriver = new GUIDriver();
        if (guiDriver.get() == null) {
            throw new RuntimeException("❌ WebDriver initialization failed.");
        }

        String posUrl = PropertyReader.getPropertyOrDefault("basePOSUrl", DEFAULT_POS_URL);
        guiDriver.get().get(posUrl);
        LogsManager.info("✅ POS browser initialized and navigated to: " + posUrl);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownPos() {
        if (guiDriver != null) {
            try {
                guiDriver.quitDriver();
                LogsManager.info("✅ POS Browser closed successfully.");
            } catch (Exception e) {
                LogsManager.fatal("❌ POS WebDriver cleanup failed: " + e.getMessage());
            }
        }
    }

    @Override
    public WebDriver getDriver() {
        return guiDriver != null ? guiDriver.get() : null;
    }
}