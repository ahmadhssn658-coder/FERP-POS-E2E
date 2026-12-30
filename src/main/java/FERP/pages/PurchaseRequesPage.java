package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.TestDataGenerator;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.List;

public class PurchaseRequesPage {
    private final GUIDriver driver;
    public PurchaseRequesPage(GUIDriver driver) {
        this.driver=driver;
    }

    //Locators

    private final By branchdropdown=By.xpath("//select[@id='focusInput']");
    private final By branchChoice=By.xpath("//select[@id='focusInput']/option[normalize-space()='branchTest']");
    private final By vendordropDown=By.xpath("//span[@role='combobox' and contains(@class, 'select3-selection--single')]");
    private final By vendorChoice=By.xpath("//li[contains(@id, 'select3-vandor1') and @role='option']");
    private final By addItemDetailBtn=By.xpath("(//a[@ng-click='addPurchaseRequestDetail()'])[1]");
    private final By SelectItem=By.xpath("(//span[starts-with(@id, 'select3-item') and contains(@id, '-container')])[last()]");
    private final By selectItemUnit=By.xpath("(//select[@ng-model='purchaseRequestDetail.UnitId'])[last()]");
    private final By availableQuantity=By.xpath("(//td[@ng-show='showAvailableQuantity'])[last()]");
    private final By purchaseQuantity=By.xpath("(//input[@ng-model='purchaseRequestDetail.Quantity'])[last()]");
    private final By lasepurchasePrice=By.xpath("(//input[@ng-model='purchaseRequestDetail.LastPurchasePrice'])[last()]");
    private final By messageSuccess = By.cssSelector("#toast-container .toast.toast-success .toast-message");
    private final By saveBTN = By.xpath("//input[@type='submit' and @value='Save']");
    private final By approvedCheckBox = By.xpath("//input[@ng-model='purchaseRequest.Approved']/following-sibling::span");



    public By getItemOptionFromDropdown(String itemName) {
        // نبحث عن الخيار الذي يحتوي على اسم الصنف في القائمة المفتوحة الأخيرة
        return By.xpath("//li[@role='option' and contains(normalize-space(), '" + itemName + "')]");
    }
    public By getPurchaseUnitOptionByText(String unitName) {
        return By.xpath("((//select[@ng-model='purchaseRequestDetail.UnitId'])[last()]//option[contains(normalize-space(), '" + unitName + "')])");
    }

// Actions


    @Step("Create Purchase Request with items and semi-finished items")
    public PurchaseRequesPage createPurchaseRequest(List<RawItem> rawItemsList, List<SemiFinishedItem> semiFinishedList) throws InterruptedException {
Thread.sleep(3000);
        // 1. اختيار الفرع الأساسي
        driver.element().clickElement(branchdropdown);
        driver.element().clickElement(branchChoice);

        // 2. اختيار المورد (Vendor)
        driver.element().clickElement(vendordropDown);
        driver.element().clickElement(vendorChoice);
        driver.element().clickElement(approvedCheckBox);

        // 3. حلقة تكرارية لإضافة المواد الخام (Raw Items)
        if (rawItemsList != null && !rawItemsList.isEmpty()) {
            String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
            String dynamicCost = TestDataGenerator.getRandomCost();
            for (RawItem itemData : rawItemsList) {

                // أ. الضغط على زر إضافة صف جديد
                driver.element().clickElement(addItemDetailBtn);

                // ب. فتح قائمة الأصناف الأخيرة واختيار الصنف بناءً على اسمه من الـ JSON
                driver.element().clickElement(SelectItem);
                driver.element().clickElement(getItemOptionFromDropdown(itemData.getName()));

                // ج. اختيار الوحدة الخاصة بالصنف في الصف الأخير
                driver.element().clickElement(selectItemUnit);
                driver.element().clickElement(getPurchaseUnitOptionByText(itemData.getUnitCode()));

                // د. إدخال الكمية في الصف الأخير
                driver.element().typeText(purchaseQuantity, dynamicQuantity);
            }
        }

        // 4. حلقة تكرارية لإضافة الأصناف نصف المصنعة (Semi Finished Items)
        if (semiFinishedList != null && !semiFinishedList.isEmpty()) {
            for (SemiFinishedItem sfItemData : semiFinishedList) {

                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                String dynamicCost = TestDataGenerator.getRandomCost();
                // أ. الضغط على زر إضافة صف جديد
                driver.element().clickElement(addItemDetailBtn);

                // ب. فتح قائمة الأصناف الأخيرة واختيار الصنف
                driver.element().clickElement(SelectItem);
                driver.element().clickElement(getItemOptionFromDropdown(sfItemData.getName()));

                // ج. اختيار الوحدة (بما أنها قائمة مصفوفة، نختار العنصر المناسب مثل get(1) للكيلوجرام أو get(0))
                driver.element().clickElement(selectItemUnit);
                String unitCode = sfItemData.getUnits().get(1).getCode(); // أو get(0) حسب الحاجة
                driver.element().clickElement(getPurchaseUnitOptionByText(unitCode));

                // د. إدخال الكمية في الصف الأخير
                driver.element().typeText(purchaseQuantity, dynamicQuantity);
            }
        }

        // 5. الضغط على زر الحفظ النهائي
        driver.element().clickElement(saveBTN);

        return this;
    }

    //validations
    @Step("Validate That Opening Balance Created ")
    public PurchaseRequesPage validateCreatedPurchaseRequest() {
        Assert.assertTrue(driver.element().isElementVisible(messageSuccess), "Operation successfully performed");
        LogsManager.info("✅ Purchase Request Created Successfully");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Purchase Request Created Successfully");
        return new PurchaseRequesPage(driver);
    }
//    @Step("Validate Available Quantity is Correct")
//    public PurchaseRequesPage validateAvailableQuantityIsCorrect(String expectedDbQuantity) {
//
//        // 1. جلب النص من الواجهة وإزالة فواصل الألوف إن وجدت (مثل 100,000)
//        String uiQuantity = driver.element().getElementText(availableQuantity).trim();
//        String cleanedUiStr = uiQuantity.replace(",", "");
//        String cleanedDbStr = expectedDbQuantity != null ? expectedDbQuantity.replace(",", "") : "0";
//
//        // 2. التحويل إلى أرقام للمقارنة الدقيقة
//        double uiValue = Double.parseDouble(cleanedUiStr);
//        double expectedValue = Double.parseDouble(cleanedDbStr);
//
//        // 3. المقارنة باستخدام TestNG Assert مع السماح بنسبة خطأ بسيطة جداً (Delta)
//        Assert.assertEquals(uiValue, expectedValue, 0.0001,
//                "Mismatch! Available quantity on UI [" + uiQuantity + "] does not match Database [" + expectedDbQuantity + "]");
//
//        // 4. إرجاع this لاستكمال التسلسل (Fluent Design)
//        return this;
//    }

}
