package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;

public class StockAdjustment {
    private final GUIDriver driver;

    public StockAdjustment(GUIDriver driver) {
        this.driver = driver;
    }

    // ==================== Locators البيانات الأساسية (Header) ====================
    private final By branchDD = By.xpath("//select[@ng-model='stockAdjustment.BranchId']");
    private final By branchChoice = By.xpath("//select[@ng-model='stockAdjustment.BranchId']//option[normalize-space()='branchTest']");
    private final By wareHouseDD = By.xpath("//span[starts-with(@id, 'select3-singleSelect') and contains(@class, 'select3-selection__rendered') and contains(@title, 'Select Warehouse')]");

    public By getWarehouseChoice(String warehouseName) {
        return By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='" + warehouseName + "']");
    }

    private final By stockAdjustmentTypeDD = By.xpath("//select[@ng-model='stockAdjustment.StockAdjustmentType']");
    private final By stockAdjustmentTypeChoice = By.xpath("//select[@ng-model='stockAdjustment.StockAdjustmentType']//option[@value='2' and normalize-space()='Quantity']");
    private final By accountDD = By.xpath("//span[starts-with(@id, 'select3-') and contains(@class, 'select3-selection__rendered') and contains(@title, 'Select Account')]");
    private final By accountChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='صندوق نقطة البيع | 1111010002']");
    private final By detailAccountDD = By.xpath("//select[@id='codeDetailTypes']");
    private final By detailAccountChoice = By.xpath("//select[@id='codeDetailTypes']//option[normalize-space()='صندوق نقطة بيع فرع الادارة']");
    private final By costCenterDD = By.xpath("//span[starts-with(@id, 'select3-') and contains(@class, 'select3-selection__rendered') and contains(@title, 'Select Cost Center')]");
    private final By costCenterChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مخازن']");
    private final By manualCheckBox = By.xpath("//input[@type='radio' and @value='1' and @ng-model='stockAdjustment.SelectedRadioOption']/following-sibling::span");
    private final By addItemDetailBTN = By.xpath("(//input[@type='button' and @ng-click='addStockAdjustmentDetail()'])[1]");
    private final By saveBTN = By.xpath("//input[@type='submit' and @value='Save']");
    // ==================== Locators جدول الأصناف الديناميكية (لكل صف) ====================
    private final By selectItemDD = By.xpath("//span[starts-with(@id, 'select3-') and contains(@class, 'select3-selection__rendered') and normalize-space(@title)='-- Select Item --']");

    public By getStockAdjustmentItemChoice(String itemName, String itemCode) {
        String fullItemText = itemName + " || " + itemCode;
        return By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='" + fullItemText + "']");
    }

    public By getItemUnitDD(int rowIndex) {
        return By.xpath("(//select[@ng-model='stockAdjustmentDetail.ItemUnitId'])[" + rowIndex + "]");
    }

    public By getItemUnitChoice(int rowIndex, String unitCode) {
        return By.xpath("(//select[@ng-model='stockAdjustmentDetail.ItemUnitId'])[" + rowIndex + "]//option[starts-with(normalize-space(), '" + unitCode + " ||') or normalize-space()='" + unitCode + "']");
    }

    public By getAvailableQuantity(int rowIndex) {
        return By.xpath("(//input[@ng-model='stockAdjustmentDetail.Quantity'])[" + rowIndex + "]/ancestor::tr//span[contains(@class, 'grayBackground')][1]");
    }

    public By getActualQuantity(int rowIndex) {
        return By.xpath("(//input[@ng-model='stockAdjustmentDetail.Quantity'])[" + rowIndex + "]");
    }

    public By getIncomingAndOutGoing(int rowIndex) {
        return By.xpath("(//label[@type='button' and @disabled and contains(@class, 'ng-binding')])[" + rowIndex + "]");
    }
    private final By getGoodsReceivedOrOutQTY =By.xpath("//td[@ng-if=\"stockAdjustment.StockAdjustmentType==='2'\"]//span[contains(@class, 'form-control') and contains(@class, 'grayBackground')]");



    // ==================== العمليات (Actions) ====================

    @Step("إنشاء التسوية المخزنية الأولى - مستودع رئيسي")
    public StockAdjustment createMainWarehouseStockAdjustment(String[] itemNames, String[] itemCodes, String[] unitCodes) throws InterruptedException {
        Thread.sleep(5000);
        return executeStockAdjustmentFlow("مستودع رئيسي", itemNames, itemCodes, unitCodes);
    }

//    @Step("إنشاء التسوية المخزنية الثانية - مستودع فرعي")
//    public StockAdjustment createSubWarehouseStockAdjustment(String[] itemNames, String[] itemCodes, String[] unitCodes) {
//        return executeStockAdjustmentFlow("مستودع فرعي", itemNames, itemCodes, unitCodes);
//    }

    @Step("تنفيذ خطوات التسوية المخزنية للمستودع: {warehouseName}")
    private StockAdjustment executeStockAdjustmentFlow(String warehouseName, String[] itemNames, String[] itemCodes, String[] unitCodes) throws InterruptedException {
        // 1. إدخال البيانات الأساسية في أعلى الصفحة
        Thread.sleep(2000);
        driver.element().clickElement(branchDD);
        driver.element().clickElement(branchChoice);
        Thread.sleep(3000);
        driver.element().clickElement(wareHouseDD).clickElement(getWarehouseChoice(warehouseName));
        Thread.sleep(3000);
        driver.element().clickElement(stockAdjustmentTypeDD).clickElement(stockAdjustmentTypeChoice);
        Thread.sleep(3000);
        driver.element().clickElement(accountDD).clickElement(accountChoice);
        Thread.sleep(3000);
        driver.element().clickElement(detailAccountDD).clickElement(detailAccountChoice);
        Thread.sleep(3000);
        driver.element().clickElement(manualCheckBox);

        // 2. حلقة تكرارية (Loop) لإضافة الأصناف
        for (int i = 0; i < itemNames.length; i++) {
            int rowIndex = i + 1;

            // إضافة الصنف واختياره مع الوحدة
            driver.element().clickElement(addItemDetailBTN);
            Thread.sleep(3000);
            driver.element().clickElement(selectItemDD);
            Thread.sleep(2000);
            driver.element().clickElement(getStockAdjustmentItemChoice(itemNames[i], itemCodes[i]));
            Thread.sleep(3000);
            driver.element().clickElement(getItemUnitDD(rowIndex))
                    .clickElement(getItemUnitChoice(rowIndex, unitCodes[i]));
            Thread.sleep(3000);

            // --- التعديل الأول: إزالة الفاصلة قبل التحويل ---
            // قراءة الكمية المتاحة (Available Quantity)
            String availText = driver.element().getElementText(getAvailableQuantity(rowIndex)).trim().replace(",", "");
            double availableQty = Double.parseDouble(availText);

            // حساب الكمية الفعلية (Actual Quantity) بأسلوب مبسط
            // أول صنفين: إضافة 20 | ثاني صنفين: طرح 20 (مع ضمان عدم النزول عن الصفر)
            double actualQtyToEnter = (i < 2) ? (availableQty + 20.0) : Math.max(0, availableQty - 20.0);

            // إدخال الكمية الفعلية مع إرسال TAB لإجبار Angular على تحديث الحسابات
            driver.element().typeText(getActualQuantity(rowIndex), actualQtyToEnter + Keys.TAB.toString());
            Thread.sleep(3000);

            // 3. انتظار ذكي (Smart Wait) حتى يظهر رقم الفرق بدلاً من أن يكون فارغاً
            String diffText = "";
            for (int wait = 0; wait < 5; wait++) {
                diffText = driver.element().getElementText(getGoodsReceivedOrOutQTY).trim();
                if (!diffText.isEmpty()) {
                    break;
                }
                try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }

            // حماية من تعطل الكود
            if (diffText.isEmpty()) {
                Assert.fail("الصف رقم " + rowIndex + ": فشل النظام في حساب وعرض (Goods Received/Out Qty) والنتيجة فارغة!");
            }

            // 4. التحقق من حالة (Incoming / Outgoing)
            String inOutStatus = driver.element().getElementText(getIncomingAndOutGoing(rowIndex)).trim();
            if (i < 2) {
                Assert.assertTrue(inOutStatus.contains("In") || inOutStatus.contains("Received") || inOutStatus.contains("وارد"),
                        "الصف رقم " + rowIndex + ": متوقع ظهور حالة وارد، ولكن ظهر: " + inOutStatus);
            } else {
                Assert.assertTrue(inOutStatus.contains("Out") || inOutStatus.contains("صادر"),
                        "الصف رقم " + rowIndex + ": متوقع ظهور حالة صادر، ولكن ظهر: " + inOutStatus);
            }

            // --- التعديل الثاني: إزالة الفاصلة قبل التحويل ---
            // 5. التحقق من أن فرق الكمية يساوي |المتاح - الفعلي| وأنه موجب دائماً
            double displayedDiffQty = Double.parseDouble(diffText.replace(",", ""));
            double expectedDiffQty = Math.abs(availableQty - actualQtyToEnter);

            Assert.assertTrue(displayedDiffQty >= 0,
                    "الصف رقم " + rowIndex + ": يجب أن تظهر كمية (Goods Received/Out Qty) كقيمة موجبة دائماً!");

            Assert.assertEquals(displayedDiffQty, expectedDiffQty, 0.001,
                    "الصف رقم " + rowIndex + ": كمية (Goods Received/Out Qty) لا تطابق الفرق بين الكمية المتاحة والفعلية!");
        }

        // 6. الحفظ بعد الانتهاء من جميع الأصناف
        driver.element().clickElement(saveBTN);

        return this;
    }


    }

