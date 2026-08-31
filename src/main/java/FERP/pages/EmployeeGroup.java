package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class EmployeeGroup {
    private final GUIDriver driver;
    public EmployeeGroup(GUIDriver driver) {
        this.driver = driver;
    }
    //Locator

    private final By  addEmpGroup= By.cssSelector("a[ng-click='openEmployeeGroupModal(employeeGroup)']");
    private final By  EmpGroupName = By.cssSelector("input[ng-model='employeeGroup.Name']");
    private final By  EmpGroupForiegnName = By.cssSelector("input[ng-model='employeeGroup.ForiegnName']");
    private final By  save = By.cssSelector("input[type='submit'][value='Save']");
    private final By  cancel = By.cssSelector("input[type='button'][ng-click='cancel()']");
    private final By messageSuccess = By.cssSelector("#toast-container .toast.toast-success .toast-message");

    //Actions
    @Step("Add Emp Group")
    public EmployeeGroup addEmpGroup(String Name , String ForiegnName) {
        driver.element().clickElement(addEmpGroup);
        driver.element().typeText(EmpGroupName, Name);
        driver.element().typeText(EmpGroupForiegnName, ForiegnName);
        driver.element().clickElement(save);
        return this;
    }

    @Step("Cancel Add Emp Group")
    public EmployeeGroup cancelAddEmpGroup() {
        driver.element().clickElement(cancel);
        return this;
    }

    //Validation
    public EmployeeGroup verifySuccessfullyMessage() {
        Assert.assertTrue(driver.element().isElementVisible(messageSuccess), "Operation successfully performed");
        LogsManager.info("✅ Employee group added successfully.");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Employee Group Success");
        return this;
    }

}