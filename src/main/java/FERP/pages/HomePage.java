package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Set;

public class HomePage {
    //constractor
    private final GUIDriver driver;
    public HomePage(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final By  userlogo=By.cssSelector("li.dropdown-user > a.dropdown-toggle");
    private final By logoutButton=By.cssSelector("form#logoutForm a");
    private final By logoFERP=By.cssSelector("img[src*='NewFERPLogoWhite']");
    private final By salesModuleBtn = By.cssSelector("button[ng-click=\"changeName('orders')\"]");
    private final By stocksModuleBtn = By.cssSelector("button[ng-click=\"changeName('stocks')\"]");
    private final By accountsModuleBtn = By.cssSelector("button[ng-click=\"changeName('accounts')\"]");
    private final By hrModuleBtn = By.cssSelector("button[ng-click=\"changeName('hr')\"]");
    private final By attendanceModuleBtn = By.cssSelector("button[ng-click=\"changeName('attendanceAndDeparture')\"]");
    private final By reportsModuleBtn = By.cssSelector("button[ng-click=\"changeName('reports')\"]");
    private final By settingsModuleBtn = By.xpath("//button[.//span[normalize-space()='Settings']]");
    private final By adminModuleBtn = By.cssSelector("button[ng-click=\"changeName('manage')\"]");
    private final By generalSettingsSpan = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='General Settings']");
    private final By manufacturingMenu  = By.xpath("//a[.//span[normalize-space()='Manufacturing']]");
    // 1. أيقونة الجرس لفتح قائمة الإشعارات
    private final By notificationBellBtn = By.xpath("//li[@id='header_notification_bar']/a");

    // 2. عناصر القائمة المنسدلة (باستخدام href أو id لضمان الثبات مع العربي والإنجليزي)
    private final By postingDocumentsToAccountsLink = By.xpath("//ul[@id='notificationULdropdown']//a[@href='/#!/PostingDocumentsToAccounts']");

    //Methods
    @Step("Click Logout Button")
    public HomePage clickOnLogoutButton() {
        driver.element().clickElement(userlogo);
        driver.element().clickElement(logoutButton);
        return this;
    }
    @Step("Open Notifications Dropdown")
    public HomePage openNotifications() {
        driver.element().clickElement(notificationBellBtn);
        return this;
    }

    @Step("Navigate to Posting Documents To Accounts")
    public postingDocumentsToAccountsLinkPage goToPostingDocumentsToAccounts() {
        openNotifications();
        driver.element().clickElement(postingDocumentsToAccountsLink);
        return new postingDocumentsToAccountsLinkPage(driver);
    }

//    @Step("Navigate to Setting Page")
//    public SettingPage navigateToSettingPage() {
//        boolean isGeneralSettingsVisible = false;
//
//        try {
//            // نحاول العثور على العنصر والتحقق من ظهوره
//            WebElement generalSettings = driver.element().findElement(generalSettingsSpan);
//            isGeneralSettingsVisible = generalSettings.isDisplayed();
//        } catch (Exception e) {
//            // إذا لم يتم العثور على العنصر في الصفحة، نعتبره غير ظاهر
//            isGeneralSettingsVisible = false;
//        }
//
//        // إذا كان العنصر غير ظاهر، انقر لفتح الموديول
//        if (!isGeneralSettingsVisible) {
//            driver.element().clickElement(settingsModuleBtn);
//            System.out.println("Setting module is closed. Clicking to open.");
//        } else {
//            // إذا كان العنصر ظاهراً، تجاهل النقر
//            System.out.println("Setting module is already open. Skipping click.");
//        }
//
//        return new SettingPage(driver);
//    }
    @Step("Click on Item Data Page")
    public SettingPage navigateToSettingPage() {
        driver.element().clickElement(settingsModuleBtn);
        return new SettingPage(driver);
    }


    @Step("Navigate to Warehouse Type Page")
    public WarehouseModulePage navigateToWarehousePage() {
        driver.element().clickElement(stocksModuleBtn);
        return new WarehouseModulePage(driver);
    }
//    @Step("Navigate to Warehouse Type Page")
//    public WarehouseModulePage navigateToWarehousePage() {
//        boolean isManufacturingVisible = false;
//
//        try {
//            // محاولة العثور على قائمة Manufacturing
//            WebElement manufacturingElement = driver.element().findElement(manufacturingMenu);
//            isManufacturingVisible = manufacturingElement.isDisplayed();
//        } catch (Exception e) {
//            // العنصر غير موجود في الشاشة
//            isManufacturingVisible = false;
//        }
//
//        // المنطق: إذا كانت ظاهرة -> لا تنقر. إذا لم تكن ظاهرة -> انقر (أو افعل شيئاً آخر).
//        if (isManufacturingVisible) {
//            System.out.println("Manufacturing menu is visible. Skipping click as requested.");
//            // هنا لا تفعل أي شيء يخص النقر
//        } else {
//            System.out.println("Manufacturing menu is NOT visible. Proceeding with click/action.");
//            // ضع هنا الكود الذي تريد تنفيذه في حال لم تكن القائمة هي Manufacturing
//            // مثلاً: driver.element().clickElement(someOtherMenuBtn);
//        }
//        return new WarehouseModulePage(driver);
//    }

    @Step("Go To Reports Module")
    public ReportsModule goToReportsModule(){
        driver.element().clickElement(reportsModuleBtn);
        return new ReportsModule(driver);
    }
    //Validation
    @Step("Validate Logout")
    public LoginPage validateLogout() {
        boolean isLogoVisible = driver.element().isElementVisible(logoFERP);
        Assert.assertTrue(isLogoVisible, "Logo is not visible");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "logout success");
        LogsManager.info("✅ Logo is visible . Logged out Successfully");
        return new LoginPage(driver);
    }


}
