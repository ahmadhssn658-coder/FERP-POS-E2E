package Tests;

import FERP.pages.HomePage;
import FERP.pages.LoginPage;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Severity(SeverityLevel.BLOCKER) // 🔴 أعلى أهمية (High/Blocker)
    @Test(description = "TC01: Verify successful login with valid admin credentials")
    public void LoginTestWithAdmin() {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterUsernameAndPassword()
                .clickLoginButton()
                .validateLogin();
    }

    @Severity(SeverityLevel.CRITICAL) // 🟠 أهمية عالية (High)
    @Test(description = "TC02: Verify login failure and error message with invalid credentials")
    public void Logintestwithwrongcredentials() {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterInvalidUsernameAndPassword()
                .clickLoginButton()
                .ValidateErrorMessage();
    }

    @Severity(SeverityLevel.NORMAL) // 🟡 أهمية متوسطة (Medium/Normal)
    @Test(description = "TC03: Verify validation error when both username and password fields are empty")
    public void LoginTestWithEmptyUserNameAndPass() {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterEmptyUsernameAndPassword()
                .clickLoginButton()
                .ValidateErrorMessageInEmptyFieldLogin();
    }

    @Severity(SeverityLevel.NORMAL) // 🟡 أهمية متوسطة (Medium/Normal)
    @Test(description = "TC04: Verify validation error when only the username field is empty")
    public void LoginTestWithEmptyUserNameOnly() {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterEmptyUsername()
                .enterValidPassword()
                .clickLoginButton()
                .ValidateErrorMessageInEmptyFieldLogin();
    }

    @Severity(SeverityLevel.NORMAL) // 🟡 أهمية متوسطة (Medium/Normal)
    @Test(description = "TC05: Verify validation error when only the password field is empty")
    public void LoginTestWithEmptyPassOnly() {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterValidUserName()
                .enterEmptyPassword()
                .clickLoginButton()
                .ValidateErrorMessageInEmptyFieldLogin();
    }

    @Severity(SeverityLevel.CRITICAL) // 🟠 أهمية عالية (High)
    @Test(description = "TC06: Verify successful logout and redirection to the login page")
    public void LogoutTest() {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterUsernameAndPassword()
                .clickLoginButton()
                .validateLogin();
        new HomePage(guiDriver)
                .clickOnLogoutButton()
                .validateLogout();
    }
}