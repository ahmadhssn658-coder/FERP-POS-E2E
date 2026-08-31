package Tests;

import FERP.driver.GUIDriver;
import FERP.driver.WebDriverProvider;
import FERP.pages.LoginPage;
import FERP.utils.DatabaseHelper;
import FERP.utils.EnvironmentManager;
import FERP.utils.IISManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

@Listeners({
        AllureTestNg.class,
        FERP.customlisteners.TestNGListeners.class
})
public class BaseTest implements WebDriverProvider {

    protected GUIDriver guiDriver;

    @BeforeSuite(alwaysRun = true)
    public void startEnvironment() throws Exception {
        LogsManager.info("Starting FERP Test Environment");

        IISManager.validateEnvironment();
        IISManager.backupWebConfig();

        EnvironmentManager.startDatabaseContainer();
        EnvironmentManager.waitForSqlServer();
        EnvironmentManager.initializeDatabases();



        IISManager.updateWebConfig();
        IISManager.recycleIISAppPool();
        LogsManager.info("FERP Test Environment READY");
    }

    @AfterSuite(alwaysRun = true)
    public void stopEnvironment() {
        LogsManager.info("Stopping FERP Test Environment");
        IISManager.restoreWebConfig();
        IISManager.recycleIISAppPool();
        EnvironmentManager.stopContainer();
        LogsManager.info("✅ Original environment restored.");
    }

    @BeforeClass(alwaysRun = true)
    public void setupE2E() throws Exception {
        LogsManager.info("======== Initializing E2E Browser ========");
        guiDriver = new GUIDriver();

        if (guiDriver.get() == null) {
            throw new RuntimeException("WebDriver initialization failed.");
        }

        // 1. الانتقال لصفحة تسجيل الدخول أولاً لضمان إرسال أول طلب HTTP وتوليد الجداول (Migrations) في قاعدة البيانات
        new LoginPage(guiDriver).navigateToLoginPage();

        // 2. الآن بعد أن تم إنشاء الجداول، نقوم بعمل Seeding لقاعدة البيانات وتفعيل الموديولات بأمان تام
        DatabaseHelper.seedDatabase();
        DatabaseHelper.enableModules();

        // 3. إكمال تسجيل الدخول الطبيعي
        new LoginPage(guiDriver)
                .enterUsernameAndPassword()
                .clickLoginButton();


        LogsManager.info("✅ Browser initialized, database seeded, and login completed.");
    }
    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (guiDriver != null) {
            try {
                guiDriver.quitDriver();
                LogsManager.info("✅ E2E Browser closed successfully.");
            } catch (Exception e) {
                LogsManager.fatal("❌ WebDriver cleanup failed: " + e.getMessage());
            }
        }
    }

    @Override
    public WebDriver getDriver() {
        return guiDriver != null ? guiDriver.get() : null;
    }
}