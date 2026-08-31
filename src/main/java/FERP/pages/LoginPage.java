package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class LoginPage {

    //constructor

    private final GUIDriver driver;

    public LoginPage(GUIDriver driver) {
        this.driver = driver;
    }


//Locators
    private final By username = By.id("userNameKeyboard");
    private final By password = By.id("passWordKeyboard");
    private final By loginButton = By.id("SubmitButton");
    private final By logoFERP = By.id("MenuLogo");
    private final By errorMessagelogin = By.cssSelector("div.errorDiv");
    private final By errorMessageloginForEmptyField = By.cssSelector("div.validation-summary-errors span");


//Methods
    @Step("Navigate to Login Page")
    public LoginPage navigateToLoginPage() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseURLweb"));
        return this;
    }
    @Step("Enter username and password")
    public LoginPage enterUsernameAndPassword( ) {
        driver.element().typeText(this.username, "1");
        driver.element().typeText(this.password, "123456");
        return this;
    }
    @Step("Click login button")
    public LoginPage clickLoginButton() {
        driver.element().clickElement(this.loginButton);
        return this;
    }
    @Step("Enter Invalid username and password")
    public LoginPage enterInvalidUsernameAndPassword( ) {
        driver.element().typeText(this.username, "12");
        driver.element().typeText(this.password, "1234516");
        return this;
    }
    @Step("Enter empty username and password")
    public LoginPage enterEmptyUsernameAndPassword( ) {
        driver.element().typeText(this.username, "");
        driver.element().typeText(this.password, "");
        return this;
    }
    @Step("Enter empty username")
    public LoginPage enterEmptyUsername( ) {
        driver.element().typeText(this.username, "");
        return this;
    }
    @Step("Enter empty password")
    public LoginPage enterEmptyPassword( ) {
        driver.element().typeText(this.password, "");
        return this;
    }
    @Step("Enter valid User Name")
    public LoginPage enterValidUserName( ) {
        driver.element().typeText(this.username, "1");
        return this;
    }
    @Step("Enter valid Password")
    public LoginPage enterValidPassword( ) {
        driver.element().typeText(this.password, "123456");
        return this;
    }






    //Validation
    @Step("Validate login")
    public LoginPage validateLogin() {
        boolean isLogoVisible = driver.element().isElementVisible(logoFERP);
       Assert.assertTrue(isLogoVisible, "Logo is not visible");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "login success");
       LogsManager.info("✅ Logo is visible . Logged in Successfully");
        return this;
    }
    @Step("Validate Error Message In Invaild Login Input")
    public  LoginPage ValidateErrorMessage(){
        boolean errormessage =driver.element().isElementVisible(errorMessagelogin);
        Assert.assertTrue(errormessage, "Error message is not visible");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Invalid login attempt");
        LogsManager.info("✅ Error message is visible for invalid login attempt");
        return this;
    }
    @Step("Validate Error Message In Empty Field for Login ")
    public LoginPage ValidateErrorMessageInEmptyFieldLogin(){
        boolean errormessage=driver.element().isElementVisible(errorMessageloginForEmptyField);
        Assert.assertTrue(errormessage, "Error message for empty field is not visible");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Empty field login attempt");
        LogsManager.info("✅ Error message is visible for empty field login attempt");
        return this;
    }
}
