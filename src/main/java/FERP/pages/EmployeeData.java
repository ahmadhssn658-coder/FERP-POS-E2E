package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.pojos.Employee;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class EmployeeData {
    private final GUIDriver driver;
    public EmployeeData(GUIDriver driver) {
        this.driver = driver;
    }

    //Locator

    private final By addEmpBtn=By.xpath("(//a[normalize-space()='Add Employee'])[1]");
    private final By firstName=By.cssSelector("input[ng-model='employee.FirstName']");
    private final By lastName=By.cssSelector("input[ng-model='employee.LastName']");
    private final By branchDropdown = By.cssSelector("select[ng-model='employee.BranchId']");
    private final By userTypeDropdown = By.cssSelector("select[ng-model='employee.UserType']");
    private final By chiefusertype=By.xpath("//select[@ng-model='employee.UserType']/option[@value='6']");
    private final By groupDropdown = By.cssSelector("select[ng-model='employee.GroupId']");
    private final By groupOptions = By.xpath("//select[@ng-model='employee.GroupId']/option[@value='number:4']");

    private final By saveBtn = By.cssSelector("input.btn.green[value='Save']");
    private final By branchOption = By.xpath("//select[@ng-model='employee.BranchId']/option[@value='number:1']");
    //actions

    @Step("add new emp")
    public EmployeeData addNewEmployee(Employee emp) throws InterruptedException {

        driver.element().clickElement(addEmpBtn);
        Thread.sleep(1000);

        // 2. تعبئة الحقول النصية (مع حماية من القيم الفارغة)
        driver.element().typeText(firstName, emp.getFirstName() != null ? emp.getFirstName() : "");
        driver.element().typeText(lastName, emp.getLastName() != null ? emp.getLastName() : "");
        driver.element().clickElement(branchDropdown);
        driver.element().clickElement(branchOption);
        driver.element().clickElement(groupDropdown);
        driver.element().clickElement(groupOptions);
        driver.element().clickElement(userTypeDropdown);
        driver.element().clickElement(chiefusertype);
        driver.element().clickElement(saveBtn);

        LogsManager.info("Filled data for Employee: " + emp.getFirstName() + " " + emp.getLastName());

            return this;
    }

}
