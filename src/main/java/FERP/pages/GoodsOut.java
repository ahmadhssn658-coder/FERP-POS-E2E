package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.TestDataGenerator;
import FERP.validations.SuccessToast;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.List;

public class GoodsOut {
    private final GUIDriver driver;
    public GoodsOut(GUIDriver driver) {
        this.driver=driver;
    }
    // Locators

    private final By branchDD=By.xpath("//select[@ng-model='outgoing.BranchId']");
    private final By branchChoice=By.xpath("//select[@ng-model='outgoing.BranchId']//option[normalize-space()='branchTest']");
    private final By issuanceTypeDD=By.xpath("//select[@ng-model='outgoing.DocumentTypeId']");
    private final By issuanceTypeChoice=By.xpath("//select[@ng-model='outgoing.DocumentTypeId']//option[normalize-space()='صرف']");
    private final By wareHouseDD=By.xpath("//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Warehouse--']");
    private final By wareHouseChoice=By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع رئيسي']");
    private final By accountDD=By.xpath("//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Account ---']");
    private final By accountChoice=By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), 'صندوق نقطة البيع | 1111010002')]");
    private final By detailAccountDD=By.xpath("//select[@ng-model='outgoing.AccountDetailId']");
    private final By detailAccountChoice=By.xpath("//select[@ng-model='outgoing.AccountDetailId']//option[normalize-space()='صندوق نقطة بيع فرع الادارة']");
    private final By costCenterDD=By.xpath("//span[@id='select3-namccesdp-container']");
    private final By costCenterChoice=By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), 'مخازن')]");
    private final By addDetailBTN=By.xpath("//i[contains(@class, 'fa-plus')]");
    private final By selectItemsDD=By.xpath("(//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Item--'])[last()]");
    private final By unitDD=By.xpath("//select[@id='unitlst']");
    private final By quantity=By.xpath("(//input[@ng-model='outgoingDetail.Quantity'])[last()]");
    private final By saveBTN=By.xpath("//input[@type='submit' and @value='Save']");
    public By getSelectItemChoice(String itemName) {
        return By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), '" + itemName + "')]");
    }
    public By getUnitChoiceByName(String unitName) {
        return By.xpath("//select[@id='unitlst']//option[contains(normalize-space(), '" + unitName + "')]");
    }

    //Actions

    @Step("Create Goods Out with Raw and Semi Items")
    public GoodsOut createGoodsOut(List<RawItem> rawItems, List<SemiFinishedItem> semiItems) throws InterruptedException {
        Thread.sleep(3000);

        // 1. إدخال بيانات الـ Header
        driver.element().clickElement(branchDD);
        driver.element().clickElement(branchChoice);

        driver.element().clickElement(issuanceTypeDD);
        driver.element().clickElement(issuanceTypeChoice);

        driver.element().clickElement(wareHouseDD);
        driver.element().clickElement(wareHouseChoice);

        driver.element().clickElement(accountDD);
        driver.element().clickElement(accountChoice);

        driver.element().clickElement(detailAccountDD);
        driver.element().clickElement(detailAccountChoice);



        // 2. حلقة تكرار إضافة المواد الخام (Raw Items)
        if (rawItems != null && !rawItems.isEmpty()) {
            for (RawItem rawItem : rawItems) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                String dynamicCost = TestDataGenerator.getRandomCost();
                driver.element().clickElement(addDetailBTN);

                driver.element().clickElement(selectItemsDD);
                driver.element().clickElement(getSelectItemChoice(rawItem.getName()));

                driver.element().clickElement(unitDD);
                driver.element().clickElement(getUnitChoiceByName(rawItem.getUnitCode()));
                driver.element().typeText(quantity,dynamicQuantity);
//
//                // --- منطق احتساب الكمية (الكمية المتاحة / 2) ---
//                String availableQtyText = driver.element().getElementText(availableQuantity);
//                double availableNumber = Double.parseDouble(availableQtyText.trim());
//                double calculatedQuantity = availableNumber / 2;
//
//                // إرسال النصف إلى حقل الكمية
//                driver.element().typeText(quantity, String.valueOf(calculatedQuantity));
            }
        }

        // 3. حلقة تكرار إضافة الأصناف نصف المصنعة (Semi Items)
        if (semiItems != null && !semiItems.isEmpty()) {
            for (SemiFinishedItem semiItem : semiItems) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                driver.element().clickElement(addDetailBTN);

                driver.element().clickElement(selectItemsDD);
                driver.element().clickElement(getSelectItemChoice(semiItem.getName()));

                driver.element().clickElement(unitDD);
                driver.element().clickElement(getUnitChoiceByName(semiItem.getUnitCode()));
                driver.element().typeText(quantity,dynamicQuantity);

//                // --- منطق احتساب الكمية (الكمية المتاحة / 2) ---
//                String availableQtyText = driver.element().getElementText(availableQuantity);
//                double availableNumber = Double.parseDouble(availableQtyText.trim());
//                double calculatedQuantity = availableNumber / 2;
//
//                // إرسال النصف إلى حقل الكمية
//                driver.element().typeText(quantity, String.valueOf(calculatedQuantity));
            }
        }

        // 4. حفظ الطلب
        driver.element().clickElement(saveBTN);
        SuccessToast.verify(driver, "Goods Out");



        return this;
    }


}
