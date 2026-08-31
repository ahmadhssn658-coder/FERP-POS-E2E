package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class WarehousePage {
    private final GUIDriver driver;

    public WarehousePage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators (بناءً على النمط المعتمد في نظام FERP)
    private final By addWarehouseBtn = By.cssSelector("a[ng-click='openEditStockModel(stock)']");
    private final By nameInput = By.cssSelector("input[ng-model='stock.Name'], input#focusInput");
    private final By foreignNameInput = By.cssSelector("input[ng-model='stock.ForeignName']");
    private final By warehouseTypeDropdown = By.xpath("//select[@ng-model='stock.StockTypeId']");
    private final By warehouseTypeSelection = By.xpath("//select[@ng-model='stock.StockTypeId']/option[2]");
    private final By saveButton = By.cssSelector("input[type='submit'][value='Save'], button.green");
    private final By branchname=By.xpath("//select[@ng-model='stock.BranchId']");
    private final By branchnameSelection = By.xpath("//select[@ng-model='stock.BranchId']/option[2]");
    private final By employeeData= By.xpath("//span[contains(@class, 'select3-selection') and @role='combobox' and descendant::span[contains(@title, 'Select Employees')]]");
    private final By adress =By.xpath("input[ng-model='stock.Address']");
    private final By inactiveCheckbox = By.xpath("//input[@ng-model='stock.InActive']/following-sibling::span");
    private final By scrapWarehouseCheckbox = By.xpath("//input[@ng-model='stock.ForDamaged']/following-sibling::span");
    private final By purchaseWarehouseCheckbox = By.xpath("//input[@ng-model='stock.ForPurchase']/following-sibling::span");
    private final By kitchenStockCheckbox = By.xpath("//input[@ng-model='stock.KitchenStock']/following-sibling::span");
    private final By messageSuccess = By.cssSelector("#toast-container .toast.toast-success .toast-message");
    private final By cancelButton = By.cssSelector("input[type='button'][value='Cancel'], button.btn-default");

    // دالة مساعدة لاختيار نوع المستودع من القائمة المنسدلة (Select2 / Dropdown)
    private By warehouseTypeOption(String typeName) {
        return By.xpath("//ul[@role='listbox' and @aria-hidden='false']//li[@role='option' and contains(normalize-space(), '" + typeName + "')]");
    }

    // Actions
    @Step("Add Warehouse: {0} with Type: {3}")
    public WarehousePage addWarehouse(String name, String foreignName, String code, String warehouseType) throws InterruptedException {
        Thread.sleep(2000);

        // 1. الضغط على زر إضافة مستودع جديد لفتح النافذة المنبثقة
        driver.element().clickElement(addWarehouseBtn);
        Thread.sleep(1000);

        // 2. إدخال البيانات الأساسية
        driver.element().typeText(nameInput, name);
        driver.element().typeText(foreignNameInput, foreignName);


        // 3. اختيار نوع المستودع من القائمة المنسدلة إذا تم توفيره
        if (warehouseType != null && !warehouseType.isEmpty()) {
            driver.element().clickElement(warehouseTypeDropdown);
            Thread.sleep(1000);
            driver.element().clickElement(warehouseTypeOption(warehouseType));
            Thread.sleep(1000);
        }

        // 4. الحفظ
        driver.element().clickElement(saveButton);
        Thread.sleep(1000);

        return this;
    }

    // Validation
    @Step("Verify Warehouse Successfully Added")
    public WarehousePage verifySuccessfullyMessage() {
        Assert.assertTrue(driver.element().isElementVisible(messageSuccess), "Success message is not displayed");
        LogsManager.info("✅ Warehouse successfully added and verified.");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Warehouse Success");

        // إغلاق النافذة المنبثقة بأمان
        try {
            driver.element().clickElement(cancelButton);
        } catch (Exception ignored) {}

        return this;
    }
}