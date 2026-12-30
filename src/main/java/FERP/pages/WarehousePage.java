package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.pojos.Warehouse;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class WarehousePage {
    private final GUIDriver driver;

    public WarehousePage(GUIDriver driver) {
        this.driver = driver;
    }

    // ============================================================
    // Locators
    // ============================================================
    private final By addWarehouseBtn = By.cssSelector("a[ng-click='openEditStockModel(stock)']");
    private final By nameInput = By.cssSelector("input[ng-model='stock.Name'], input#focusInput");
    private final By foreignNameInput = By.cssSelector("input[ng-model='stock.ForeignName']");

    // Dropdowns
    private final By warehouseTypeDropdown = By.xpath("//select[@ng-model='stock.StockTypeId']");
    private final By branchname = By.xpath("//select[@ng-model='stock.BranchId']");
    private final By employeeData = By.xpath("//span[contains(@class, 'select3-selection') and @role='combobox' and descendant::span[contains(@title, 'Select Employees')]]");
    private final By transactionsTypesSettingLink = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Transactions Types Setting']");
    private final By addConfigTypeBtn = By.xpath("//a[@ng-click='openEditSettingsTypeModal(settingsType)']");
    private final By transactionTypeDD = By.xpath("(//select[@ng-model='settingsType.Type'])[1]");
    private final By goodsReceivedOption = By.xpath("//select[@ng-model='settingsType.Type']/option[@value='1']");
    private final By goodsOutOption = By.xpath("//select[@ng-model='settingsType.Type']/option[@value='2']");
    private final By transferOrderOption = By.xpath("//select[@ng-model='settingsType.Type']/option[@value='3']");
    private final By nameOfTransType = By.xpath("(//input[@id='nameInput'])[1]");


    private final By cancelBtn = By.xpath("//input[@ng-click='cancel()']");
    // Address & Checkboxes
    private final By address = By.cssSelector("input[ng-model='stock.Address']"); // تم تصحيحها لـ CSS
    private final By inactiveCheckbox = By.xpath("//input[@ng-model='stock.InActive']/following-sibling::span");
    private final By scrapWarehouseCheckbox = By.xpath("//input[@ng-model='stock.ForDamaged']/following-sibling::span");
    private final By purchaseWarehouseCheckbox = By.xpath("//input[@ng-model='stock.ForPurchase']/following-sibling::span");
    private final By kitchenStockCheckbox = By.xpath("//input[@ng-model='stock.KitchenStock']/following-sibling::span");

    // Actions & Validations
    private final By saveButton = By.cssSelector("input[type='submit'][value='Save'], button.green");
    private final By cancelButton = By.cssSelector("input[type='button'][value='Cancel'], button.btn-default");
    private final By messageSuccess = By.cssSelector("#toast-container .toast.toast-success .toast-message");

    // ============================================================
    // Dynamic Helper Methods
    // ============================================================

    // دالة ديناميكية ذكية تدعم القوائم العادية (option) وقوائم (select3) بناءً على النص القادم من الـ JSON
    private By getDropdownOption(String optionText) {
        return By.xpath("//*[contains(@class, 'select3-results__option') or local-name()='option'][contains(text(), '" + optionText + "')]");
    }

    // ============================================================
    // Actions
    // ============================================================

    @Step("Add Warehouse: {0.name}")
    public WarehousePage addWarehouse(Warehouse warehouse) throws InterruptedException {
        Thread.sleep(2000);

        driver.element().clickElement(addWarehouseBtn);
        Thread.sleep(1000);

        // 1. إدخال البيانات الأساسية
        if (warehouse.getName() != null && !warehouse.getName().isEmpty()) {
            driver.element().typeText(nameInput, warehouse.getName());
        }
        if (warehouse.getForeignName() != null && !warehouse.getForeignName().isEmpty()) {
            driver.element().typeText(foreignNameInput, warehouse.getForeignName());
        }

        // 2. اختيار نوع المستودع
        if (warehouse.getWarehouseType() != null && !warehouse.getWarehouseType().isEmpty()) {
            driver.element().clickElement(warehouseTypeDropdown);
            Thread.sleep(500);
            driver.element().clickElement(getDropdownOption(warehouse.getWarehouseType()));
        }

        // 3. اختيار الفرع
        if (warehouse.getBranchName() != null && !warehouse.getBranchName().isEmpty()) {
            driver.element().clickElement(branchname);
            Thread.sleep(500);
            driver.element().clickElement(getDropdownOption(warehouse.getBranchName()));
        }

        // 4. اختيار الموظف
        if (warehouse.getEmpData() != null && !warehouse.getEmpData().isEmpty()) {
            driver.element().clickElement(employeeData);
            Thread.sleep(500);
            driver.element().clickElement(getDropdownOption(warehouse.getEmpData()));
        }

        // 5. تفعيل الخيارات (ملاحظة: يمكنك لاحقاً جعل هذه الخيارات تقرأ من الـ JSON كـ Boolean)
        driver.element().clickElement(scrapWarehouseCheckbox);
        Thread.sleep(1000);
        driver.element().clickElement(purchaseWarehouseCheckbox);
        Thread.sleep(1000);


        // 6. الحفظ
        driver.element().clickElement(saveButton);
        Thread.sleep(1000);

        return this;
    }


    @Step("Add TransactionTyps")
    public WarehousePage addTransactionTyps() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().clickElement(transactionsTypesSettingLink);
        driver.element().clickElement(addConfigTypeBtn);
        driver.element().clickElement(transactionTypeDD);
        driver.element().clickElement(goodsReceivedOption);
        driver.element().typeText(nameOfTransType,"توريد");
        driver.element().clickElement(saveButton);
        driver.element().clickElement(transactionTypeDD);
        driver.element().clickElement(goodsOutOption);
        driver.element().typeText(nameOfTransType,"صرف");
        driver.element().clickElement(saveButton);
        driver.element().clickElement(transactionTypeDD);
        driver.element().clickElement(transferOrderOption);
        driver.element().typeText(nameOfTransType,"تحويل");
        driver.element().clickElement(saveButton);
        driver.element().clickElement(cancelBtn);

        return this;
    }

    // ============================================================
    // Validation
    // ============================================================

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