package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class WareHouseReceipt {
    private final GUIDriver driver;
    public WareHouseReceipt(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators

    private final By branchDD= By.xpath("//select[@ng-model='receivingTransfer.BranchId']");
    private final By branchChoice= By.xpath("//select[@ng-model='receivingTransfer.BranchId']//option[normalize-space()='branchTest']");
    private final By receivingWarehouseDD = By.xpath("//span[starts-with(@id, 'select3-singleSelectReceivingStock-') and contains(@class, 'select3-selection__rendered') and normalize-space(@title)='-- Select Warehouse --']");
    private final By receivingWarehouseChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع فرعي']");
    private final By wareHouseTransferDD = By.xpath("//span[starts-with(@id, 'select3-singleSelect-') and contains(@class, 'select3-selection__rendered') and normalize-space(@title)='-- Select Warehouse --']");
    private final By wareHouseTransferChoice = By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع رئيسي']");
    private final By transferNumberDD = By.xpath("//select[@ng-model='receivingTransfer.Transfer.DocumentId']");
    private final By transferNumberChoice = By.xpath("//select[@ng-model='receivingTransfer.Transfer.DocumentId']//option[normalize-space()='1']");
    private final By costCenterDD = By.xpath("//select[@ng-model='receivingTransfer.CostCenterId']");
    private final By costCenterChoice = By.xpath("//select[@ng-model='receivingTransfer.CostCenterId']//option[normalize-space()='مخازن']");
    private final By  saveBTN= By.xpath("//input[@type='submit' and @value='Save' and contains(@class, 'btn-success')]");

    // Locator لجميع صفوف الجدول لمعرفة عددها الإجمالي
    private final By receivingRows = By.xpath("//tr[@ng-repeat='detail in receivingTransfer.ReceivingTransferDetails']");

    // Locator لقراءة قيمة Total Cost النهائية أسفل الجدول
    private final By totalCostLabel = By.xpath("//th[normalize-space()='Total Cost']/ancestor::table//tbody/tr/td");

    // دالة ديناميكية لجلب Transfer Quantity لصف معين (تبدأ من 1)
    public By getRowTransferQuantity(int rowIndex) {
        return By.xpath("(//tr[@ng-repeat='detail in receivingTransfer.ReceivingTransferDetails'])[" + rowIndex + "]/td[not(@ng-show)]/span[contains(@class, 'grayBackground')]");
    }

    // دالة ديناميكية لجلب Cost لصف معين (تبدأ من 1)
    public By getRowCost(int rowIndex) {
        return By.xpath("(//tr[@ng-repeat='detail in receivingTransfer.ReceivingTransferDetails'])[" + rowIndex + "]/td[@ng-show='showCost']/span[contains(@class, 'grayBackground')]");
    }

    //Actions

    @Step("Create WareHouse Receipt")
    public WareHouseReceipt createWareHouseReceipt() throws InterruptedException {
        driver.element().clickElement(branchDD).clickElement(branchChoice);
        driver.element().clickElement(receivingWarehouseDD).clickElement(receivingWarehouseChoice);
        driver.element().clickElement(wareHouseTransferDD).clickElement(wareHouseTransferChoice);
        driver.element().clickElement(transferNumberDD).clickElement(transferNumberChoice);
//        driver.element().clickElement(costCenterDD).clickElement(costCenterChoice);
        Thread.sleep(2000);
        validateTotalCostCalculation();

        driver.element().clickElement(saveBTN);

        return this;
    }






    //Validations

    @Step("Validate Total Cost equals the sum of (Transfer Quantity * Cost) for all rows")
    public void validateTotalCostCalculation() {
        // 1. معرفة عدد الصفوف الموجودة في الجدول
        int rowCount = driver.element().findElements(receivingRows).size();
        double expectedTotalCost = 0.0;

        // 2. المرور على كل صف لحساب (Transfer Quantity * Cost)
        for (int i = 1; i <= rowCount; i++) {
            String transferQtyText = driver.element().getElementText(getRowTransferQuantity(i)).trim().replace(",", "");
            String costText = driver.element().getElementText(getRowCost(i)).trim().replace(",", "");

            double transferQty = Double.parseDouble(transferQtyText);
            double cost = Double.parseDouble(costText);

            // ضرب الكمية في التكلفة وإضافتها للمجموع الكلي
            expectedTotalCost += (transferQty * cost);
        }

        // 3. قراءة قيمة Total Cost الظاهرة في الشاشة وإزالة الفاصلة (,)
        String actualTotalCostText = driver.element().getElementText(totalCostLabel).trim().replace(",", "");
        double actualTotalCost = Double.parseDouble(actualTotalCostText);

        // 4. المقارنة مع السماح بهامش فروق الكسور العشرية البسيط (Delta = 0.05)
        // ملاحظة: النظام قد يعتمد على الكسور الكاملة في الـ Backend (مثل 79.406432...) بينما يعرض 4 أرقام عشرية فقط
        Assert.assertEquals(actualTotalCost, expectedTotalCost, 0.05,
                "إجمالي التكلفة المحسوب لا يتطابق مع Total Cost الظاهر في الشاشة!");
    }


}
