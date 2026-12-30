package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.TestDataGenerator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.List;

public class ItemsTransferRequest {
    private final GUIDriver driver;

    public ItemsTransferRequest(GUIDriver driver) {
        this.driver = driver;
    }

    // ==========================================
    // 1. Header Locators
    // ==========================================
    private final By branchDD = By.xpath("//select[@ng-model='itemTransferRequest.BranchId']");
    private final By branchChoice = By.xpath("//select[@ng-model='itemTransferRequest.BranchId']//option[normalize-space()='branchTest']");

    // تم استخدام starts-with بدلاً من الـ ID الكامل لأن المقطع (-sb-) يتغير عشوائياً
    private final By wareHouseTransferDD = By.xpath("//span[starts-with(@id, 'select3-singleSelectrequest-') and contains(@class, 'select3-selection__rendered')]");
    private final By wareHouseTransferChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع رئيسي']");

    private final By receivingWareHouseDD = By.xpath("//span[starts-with(@id, 'select3-singleSelectrequest2-') and contains(@class, 'select3-selection__rendered')]");
    private final By receivingWareHouseChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع فرعي']");

    // ==========================================
    // 2. Grid Details Locators
    // ==========================================
    private final By addItemsDetail = By.xpath("(//input[@ng-click='addItemTransferRequestDetail()'])[1]");
    private final By selectItemsDD = By.xpath("(//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Item--'])[last()]");

    private By getSelectItemChoice(String itemName) {
        return By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), '" + itemName + "')]");
    }

    private final By itemUnit = By.xpath("(//select[@ng-model='ItemTransferRequestDetail.UnitId'])[last()]");

    public By getItemUnitChoice(String unitName) {
        return By.xpath("(//select[@ng-model='ItemTransferRequestDetail.UnitId'])[last()]//option[contains(normalize-space(), '" + unitName + "')]");
    }

    private final By quantity = By.xpath("(//input[@ng-model='ItemTransferRequestDetail.Quantity'])[last()]");

    // ==========================================
    // 3. Footer & Validation Locators
    // ==========================================
    private final By saveBTN = By.xpath("//input[@type='submit' and @value='Save' and contains(@class, 'btn-success')]");
    private final By operationSuccessfullyMSG = By.xpath("//div[@class='toast-message' and normalize-space()='Operation successfully performed']");

    // ==========================================
    // Actions
    // ==========================================

    @Step("Create Item Transfer Request with Raw and Semi Items")
    public ItemsTransferRequest createItemTransferRequest(List<RawItem> rawItems, List<SemiFinishedItem> semiItems) throws InterruptedException {
        Thread.sleep(3000);

        // 1. إدخال بيانات الـ Header
        driver.element().clickElement(branchDD).clickElement(branchChoice);
        driver.element().clickElement(wareHouseTransferDD).clickElement(wareHouseTransferChoice);
        driver.element().clickElement(receivingWareHouseDD).clickElement(receivingWareHouseChoice);

        // 2. حلقة تكرار إضافة المواد الخام (Raw Items)
        if (rawItems != null && !rawItems.isEmpty()) {
            for (RawItem rawItem : rawItems) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                driver.element().clickElement(addItemsDetail);

                driver.element().clickElement(selectItemsDD);
                driver.element().clickElement(getSelectItemChoice(rawItem.getName()));

                driver.element().clickElement(itemUnit);
                driver.element().clickElement(getItemUnitChoice(rawItem.getUnitCode()));

                // إدخال الكمية (إذا كان لديك متغير للكمية داخل الكلاس مثل rawItem.getQuantity() يمكنك استخدامه بدلاً من الرقم الثابت)
                driver.element().typeText(quantity, dynamicQuantity);
            }
        }

        // 3. حلقة تكرار إضافة الأصناف نصف المصنعة (Semi Items)
        if (semiItems != null && !semiItems.isEmpty()) {
            for (SemiFinishedItem semiItem : semiItems) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                driver.element().clickElement(addItemsDetail);

                driver.element().clickElement(selectItemsDD);
                driver.element().clickElement(getSelectItemChoice(semiItem.getName()));

                driver.element().clickElement(itemUnit);
                driver.element().clickElement(getItemUnitChoice(semiItem.getUnitCode()));

                // إدخال الكمية
                driver.element().typeText(quantity, dynamicQuantity);
            }
        }

        // 4. حفظ الطلب والتحقق
        driver.element().clickElement(saveBTN);
        Thread.sleep(1000);
        validateItemTransferRequest();

        return this;
    }

    @Step("Validate That Item Transfer Request Operation Performed Successfully")
    public ItemsTransferRequest validateItemTransferRequest() {
        String operationSuccessText = driver.element().getElementText(operationSuccessfullyMSG);
        Assert.assertEquals(operationSuccessText, "Operation successfully performed", "إشعار نجاح العملية لم يظهر أو النص غير متطابق");
        return this;
    }
}