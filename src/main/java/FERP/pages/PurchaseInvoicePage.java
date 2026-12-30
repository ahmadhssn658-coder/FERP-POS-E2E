package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.TestDataGenerator;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;

import java.util.List;

public class PurchaseInvoicePage {

    // ============================================================
    // Constants
    // ============================================================
    private static final int MAX_ATTEMPTS = 2; // المحاولة الأولى + إعادة محاولة واحدة
    private static final int MIN_QUANTITY = 50;
    private static final int MAX_QUANTITY = 200;
    private static final String DEFAULT_WAREHOUSE = "مستودع رئيسي";
    private static final String EXPECTED_OPERATION_MSG = "Operation successfully performed";
    private static final String EXPECTED_POSTED_MSG = "Posted to accounts successfully";

    private final GUIDriver driver;

    public PurchaseInvoicePage(GUIDriver driver) {
        this.driver = driver;
    }

    // ============================================================
    // Locators - Navigation
    // ============================================================
    private final By homeBtn = By.xpath("//a[@href='/' and .//i[contains(@class, 'icon-home')]]");

    // ============================================================
    // Locators - Invoice Header
    // ============================================================
    private final By branchDropdown = By.xpath("//select[@id='focusInput']");
    private final By branchChoice = By.xpath("//select[@id='focusInput']/option[normalize-space()='branchTest']");
    private final By vendorDropdown = By.xpath("(//span[@role='combobox' and contains(@class, 'select3-selection--single')])[1]");
    private final By vendorChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='Ahmed']");
    private final By warehouseDropdown = By.xpath("//select[@ng-model='purchaseInvoice.StockId']");
    private final By incomingTypeDropdown = By.xpath("//select[@ng-model='purchaseInvoice.DocumentTypeId']");
    private final By incomingTypeChoice = By.xpath("//select[@ng-model='purchaseInvoice.DocumentTypeId']//option[normalize-space()='توريد']");
    private final By paymentTypeDropdown = By.xpath("//select[@ng-model='purchaseInvoice.PayType']");
    private final By paymentTypeChoice = By.xpath("//select[@ng-model='purchaseInvoice.PayType']//option[normalize-space()='Cash']");
    private final By accountDropdown = By.xpath("//span[@id='select3-namesdp-container']");
    private final By accountChoice = By.xpath("//li[contains(@class, 'select3-results__option') and contains(text(), 'صندوق نقطة البيع | 1111010002')]");
    private final By accountDetailDropdown = By.xpath("//select[@ng-model='purchaseInvoice.AccountDetailId']");
    private final By accountDetailChoice = By.xpath("//select[@ng-model='purchaseInvoice.AccountDetailId']/option[@value='number:1']");
    private final By currencyDropdown = By.xpath("//select[@ng-model='purchaseInvoice.CurrencyId']");
    private final By currencyChoice = By.xpath("//select[@ng-model='purchaseInvoice.CurrencyId']//option[normalize-space()='جنيه']");

    // ============================================================
    // Locators - Invoice Item Details
    // ============================================================
    private final By addDetailBtn = By.xpath("(//a[@ng-click='addPurchaseInvoiceDetail()'])[1]");
    private final By selectItemDetailsDropdown = By.xpath("(//span[starts-with(@id, 'select3-item') and contains(@id, '-container')])[last()]");
    private final By itemUnitDropdown = By.xpath("(//select[@ng-model='purchaseInvoiceDetail.UnitId'])[last()]");
    private final By quantityInput = By.xpath("(//input[@ng-model='purchaseInvoiceDetail.Quantity'])[last()]");
    private final By costInput = By.xpath("(//input[@ng-model='purchaseInvoiceDetail.Cost'])[last()]");

    // ============================================================
    // Locators - Actions & Notifications
    // ============================================================
    private final By saveBtn = By.xpath("//input[@type='submit' and @value='Save']");
    private final By operationSuccessMsg = By.xpath("//div[@class='toast-message' and normalize-space()='" + EXPECTED_OPERATION_MSG + "']");
    private final By postedMsg = By.xpath("//div[@class='toast-message' and normalize-space()='" + EXPECTED_POSTED_MSG + "']");

    // ============================================================
    // Dynamic Locators
    // ============================================================
    public By getStockOptionByName(String stockName) {
        return By.xpath("//select[@ng-model='purchaseInvoice.StockId']//option[contains(normalize-space(), '" + stockName + "')]");
    }

    public By getItemOptionByName(String itemName) {
        return By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), '" + itemName + "')]");
    }

    public By getUnitOptionByName(String unitName) {
        return By.xpath("(//select[@ng-model='purchaseInvoiceDetail.UnitId'])[last()]//option[contains(normalize-space(), '" + unitName + "')]");
    }

    // ============================================================
    // Main Actions
    // ============================================================
    @Step("Add Purchase Invoice with Raw and Semi-Finished Items")
    public PurchaseInvoicePage addPurchaseInvoice(List<RawItem> rawItems, List<SemiFinishedItem> semiItems) {
        String purchaseInvoiceUrl = driver.get().getCurrentUrl();

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                if (attempt > 1) {
                    LogsManager.warn("🔄 Retry #" + (attempt - 1) + ": الرجوع إلى الصفحة الرئيسية ثم إعادة فتح فاتورة المشتريات...");
                    goHomeAndReopenPurchaseInvoice(purchaseInvoiceUrl);
                }

                executeAddPurchaseInvoice(rawItems, semiItems);
                return this;

            } catch (Exception | AssertionError e) {
                LogsManager.error("❌ فشلت المحاولة رقم (" + attempt + ") لإضافة فاتورة المشتريات: " + e.getMessage());

                if (attempt == MAX_ATTEMPTS) {
                    if (e instanceof AssertionError) {
                        throw (AssertionError) e;
                    }
                    throw new RuntimeException("فشلت إضافة فاتورة المشتريات بعد " + MAX_ATTEMPTS + " محاولات", e);
                }
            }
        }
        return this;
    }

    @Step("Go to Home and Reopen Purchase Invoice")
    public PurchaseInvoicePage goHomeAndReopenPurchaseInvoice(String invoiceUrl) {
        driver.element().clickElement(homeBtn);
        // إعادة فتح شاشة فاتورة المشتريات عبر رابطها المحفوظ (أو استبدل السطر التالي بالانتقال من القائمة)
        driver.get().navigate().to(invoiceUrl);
        return this;
    }

    // ============================================================
    // Validations
    // ============================================================
    @Step("Validate That Purchase Invoice Is Created and Posted")
    public PurchaseInvoicePage validatePurchaseInvoiceToasts() {
        String operationSuccessText = driver.element().getElementText(operationSuccessMsg).trim();
        Assert.assertEquals(
                operationSuccessText,
                EXPECTED_OPERATION_MSG,
                "❌ إشعار نجاح العملية لم يظهر أو النص غير متطابق"
        );

        String postedText = driver.element().getElementText(postedMsg).trim();
        Assert.assertEquals(
                postedText,
                EXPECTED_POSTED_MSG,
                "❌ إشعار الترحيل للحسابات لم يظهر أو النص غير متطابق"
        );

        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Purchase_Invoice_Operation_And_Posted");
        return this;
    }

    // ============================================================
    // Private Helper Methods
    // ============================================================
    private void executeAddPurchaseInvoice(List<RawItem> rawItems, List<SemiFinishedItem> semiItems) {
        fillInvoiceHeader();
        addRawItems(rawItems);
        addSemiFinishedItems(semiItems);

        driver.element().clickElement(saveBtn);
        validatePurchaseInvoiceToasts();
    }

    @Step("Fill Invoice Header Details")
    private void fillInvoiceHeader() {


        selectOption(branchDropdown, branchChoice);
        selectOption(warehouseDropdown, getStockOptionByName(DEFAULT_WAREHOUSE));
        selectOption(incomingTypeDropdown, incomingTypeChoice);
        selectOption(paymentTypeDropdown, paymentTypeChoice);
        selectOption(vendorDropdown, vendorChoice);
        selectOption(accountDropdown, accountChoice);
        selectOption(accountDetailDropdown, accountDetailChoice);
        selectOption(currencyDropdown, currencyChoice);
    }

    private void addRawItems(List<RawItem> rawItems) {
        if (rawItems == null || rawItems.isEmpty()) {
            return;
        }
        for (RawItem item : rawItems) {
            addInvoiceItemDetail(item.getName(), item.getUnitCode());
        }
    }

    private void addSemiFinishedItems(List<SemiFinishedItem> semiItems) {
        if (semiItems == null || semiItems.isEmpty()) {
            return;
        }
        for (SemiFinishedItem item : semiItems) {
            addInvoiceItemDetail(item.getName(), item.getUnitCode());
        }
    }

    @Step("Add Item Detail: [{0}] with Unit: [{1}]")
    private void addInvoiceItemDetail(String itemName, String unitCode) {
        String dynamicQuantity = TestDataGenerator.getRandomQuantity(MIN_QUANTITY, MAX_QUANTITY);
        String dynamicCost = TestDataGenerator.getRandomCost();

        driver.element().clickElement(addDetailBtn);

        selectOption(selectItemDetailsDropdown, getItemOptionByName(itemName));
        selectOption(itemUnitDropdown, getUnitOptionByName(unitCode));

        typeAndTriggerAngular(quantityInput, dynamicQuantity);
        typeAndTriggerAngular(costInput, dynamicCost);

        Allure.step("✅ Item Added: [" + itemName + "] | Unit: [" + unitCode + "] | Qty: [" + dynamicQuantity + "] | Cost: [" + dynamicCost + "]");
    }

    private void selectOption(By dropdown, By option) {
        driver.element().clickElement(dropdown);
        driver.element().clickElement(option);
    }

    private void typeAndTriggerAngular(By inputLocator, String value) {
        driver.element().typeText(inputLocator, Keys.chord(Keys.CONTROL, "a", Keys.DELETE) + value);
        driver.element().triggerAngularEvents(inputLocator);
    }
}