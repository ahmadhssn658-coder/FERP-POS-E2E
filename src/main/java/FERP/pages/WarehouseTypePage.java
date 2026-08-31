package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class WarehouseTypePage {
    private final GUIDriver driver;

    public WarehouseTypePage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators بناءً على الصورة التي أرسلتها
    private final By addWarehouseTypeButton = By.xpath("//a[normalize-space(.)='Add Warehouses Types']"); // أو الـ selector المناسب لزر Add
    private final By nameInput = By.cssSelector("input[ng-model='stockType.Name']");
    private final By foreignNameInput = By.cssSelector("input[ng-model='stockType.ForeignName']");
    private final By codeInput = By.cssSelector("input[ng-model*='Code']");
    private final By saveButton = By.cssSelector("input[type='submit'][value='Save'], button.green");
    private final By cancelButton = By.cssSelector("input[type='button'][value='Cancel'], button.btn-default");
    private final By messageSuccess = By.cssSelector("#toast-container .toast.toast-success .toast-message");

    // Actions
    @Step("Add Warehouse Type: {0} / {1} / {2}")
    public WarehouseTypePage addWarehouseType(String name, String foreignName, String code) throws InterruptedException {
        Thread.sleep(2000);
        // إذا كان الزر يحتاج للضغط لفتح الـ Modal (كما في الصورة)
        driver.element().clickElement(addWarehouseTypeButton);
        Thread.sleep(1000);

        driver.element().typeText(nameInput, name);
        driver.element().typeText(foreignNameInput, foreignName);
        driver.element().typeText(codeInput, code);
        driver.element().clickElement(saveButton);

        return this;
    }
    @Step("Cancel Warehouse Type")
    public WarehouseTypePage cancel() {
        driver.element().clickElement(cancelButton);
        return this;
    }

    // Validation
    public WarehouseTypePage verifySuccessfullyMessage() {
        Assert.assertTrue(driver.element().isElementVisible(messageSuccess), "Success message is not displayed");
        LogsManager.info("✅ Warehouse type added successfully.");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Warehouse Type Success");
        return this;
    }
}