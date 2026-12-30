package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.List;

public class GoodsOutRequest {
    private final GUIDriver driver;

    public GoodsOutRequest(GUIDriver driver) {
        this.driver = driver;
    }

    // Locator
    private final By branchDD = By.xpath("//select[@ng-model='goodsOutRequest.BranchId']");
    private final By branchChoice = By.xpath("//select[@ng-model='goodsOutRequest.BranchId']//option[normalize-space()='branchTest']");
    private final By warehouseDD = By.xpath("//span[starts-with(@id, 'select3-vandor1-') and contains(@class, 'select3-selection__rendered')]");
    private final By warehouseChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع رئيسي']");
    private final By approvedCheckBox = By.xpath("//input[@ng-model='goodsOutRequest.Approved']/following-sibling::span");
    private final By addDetailBTN = By.xpath("(//a[@ng-click='addGoodsOutRequestDetail()'])[1]");
    private final By selectItemsDD = By.xpath("(//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Item --'])[last()]");

    public By selectItemsChoice(String itemName) {
        return By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), '" + itemName + "')]");
    }

    private final By itemUnitDD = By.xpath("(//select[@ng-model='goodsOutRequestDetail.UnitId'])[last()]");

    public By itemUnitChoice(String unitName) {
        return By.xpath("(//select[@ng-model='goodsOutRequestDetail.UnitId'])[last()]//option[contains(normalize-space(), '" + unitName + "')]");
    }

    private final By availableQuantity = By.xpath("(//td[contains(@class, 'quantity-col2') and @ng-show='showAvailableQuantity'])[last()]");
    private final By quantity = By.xpath("(//input[@ng-model='goodsOutRequestDetail.Quantity'])[last()]");
    private final By saveBTN = By.xpath("//input[@type='submit' and @value='Save']");
    private final By operationSuccessfullyMSG = By.xpath("//div[@class='toast-message' and normalize-space()='Operation successfully performed']");


    //Actions
    @Step("Add Goods Out Request with Raw and Semi Items")
    public GoodsOutRequest createGoodsOutRequest(List<RawItem> rawItems, List<SemiFinishedItem> semiItems) throws InterruptedException {
        Thread.sleep(5000);

        // 1. إدخال بيانات الـ Header
        driver.element().clickElement(branchDD);
        driver.element().clickElement(branchChoice);
        driver.element().clickElement(warehouseDD);
        driver.element().clickElement(warehouseChoice);
        driver.element().clickElement(approvedCheckBox);

        // 2. حلقة تكرار إضافة المواد الخام (Raw Items)
        if (rawItems != null && !rawItems.isEmpty()) {
            for (RawItem rawItem : rawItems) {
                driver.element().clickElement(addDetailBTN);

                driver.element().clickElement(selectItemsDD);
                driver.element().clickElement(selectItemsChoice(rawItem.getName()));

                driver.element().clickElement(itemUnitDD);
                driver.element().clickElement(itemUnitChoice(rawItem.getUnitCode()));

                // --- منطق احتساب الكمية (الكمية المتاحة / 2) ---
                String availableQtyText = driver.element().getElementText(availableQuantity);
                // تحويل النص إلى رقم عشري (مثلاً "300.000" تصبح 300.0)
                double availableNumber = Double.parseDouble(availableQtyText.trim());
                double calculatedQuantity = availableNumber / 2;

                // إرسال النصف إلى حقل الكمية
                driver.element().typeText(quantity, String.valueOf(calculatedQuantity));
            }
        }

        // 3. حلقة تكرار إضافة الأصناف نصف المصنعة (Semi Items)
        if (semiItems != null && !semiItems.isEmpty()) {
            for (SemiFinishedItem semiItem : semiItems) {
                driver.element().clickElement(addDetailBTN);

                driver.element().clickElement(selectItemsDD);
                driver.element().clickElement(selectItemsChoice(semiItem.getName()));

                driver.element().clickElement(itemUnitDD);
                driver.element().clickElement(itemUnitChoice(semiItem.getUnitCode()));

                // --- منطق احتساب الكمية (الكمية المتاحة / 2) ---
                String availableQtyText = driver.element().getElementText(availableQuantity);
                double availableNumber = Double.parseDouble(availableQtyText.trim());
                double calculatedQuantity = availableNumber / 2;

                // إرسال النصف إلى حقل الكمية
                driver.element().typeText(quantity, String.valueOf(calculatedQuantity));
            }
        }

        // 4. حفظ الطلب
        driver.element().clickElement(saveBTN);
        Thread.sleep(1000);
        validateGoodsOutRequest();
        return this;
    }

    @Step("validate That Purchase Invoice Is Right")
    public GoodsOutRequest validateGoodsOutRequest() throws InterruptedException {
        String operationSuccessText = driver.element().getElementText(operationSuccessfullyMSG);
        Assert.assertEquals(operationSuccessText, "Operation successfully performed", "إشعار نجاح العملية لم يظهر أو النص غير متطابق");
        return this;
    }
}






