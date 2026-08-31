package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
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
    private final By settingsModuleBtn = By.cssSelector("button[ng-click=\"changeName('settings')\"]");
    private final By adminModuleBtn = By.cssSelector("button[ng-click=\"changeName('manage')\"]");


    //Methods
    @Step("Click Logout Button")
    public HomePage clickOnLogoutButton() {
        driver.element().clickElement(userlogo);
        driver.element().clickElement(logoutButton);
        return this;
    }


    @Step("Click on Item Data Page")
    public SettingPage navigateToSettingPage() {
        driver.element().clickElement(settingsModuleBtn);
        return new SettingPage(driver);
    }

    @Step("Navigate to Warehouse Type Page")
    public WarehouseTypePage navigateToWarehousePage() {
        driver.element().clickElement(stocksModuleBtn);
        return new WarehouseTypePage(driver);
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
