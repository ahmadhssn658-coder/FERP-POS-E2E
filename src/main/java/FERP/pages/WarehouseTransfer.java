package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.validations.SuccessToast;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.List;

public class WarehouseTransfer {
    private final GUIDriver driver;
    public WarehouseTransfer(GUIDriver driver) {
        this.driver = driver;
    }
    //Locators


    private final By  branchDD= By.xpath("//select[@ng-model='transfer.BranchId']");
    private final By  branchChoice= By.xpath("//select[@ng-model='transfer.BranchId']//option[normalize-space()='branchTest']");
    private final By  transferTypeDD= By.xpath("//select[@ng-model='transfer.DocumentTypeId']");
    private final By  transferTypeChoice= By.xpath("//select[@ng-model='transfer.DocumentTypeId']//option[normalize-space()='تحويل']");
    private final By  costCalculationMethodDD= By.xpath("//select[@ng-model='transfer.CostCalcMethod']");
    private final By  costCalculationMethodChoice= By.xpath("//select[@ng-model='transfer.CostCalcMethod']//option[normalize-space()='Cost Average']");
    private final By  wareHouseTransferDD= By.xpath("//span[starts-with(@id, 'select3-singleSelect-') and contains(@class, 'select3-selection__rendered') and normalize-space(@title)='-- Select Warehouse --']");
    private final By  wareHouseTransferChoice= By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع رئيسي']");
    private final By  recevingWareHouseDD= By.xpath("//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Warehouse--']");
    private final By  recevingWareHouseChoice= By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع فرعي']");
    private final By  costCenterDD= By.xpath("//select[@ng-model='transfer.CostCenterId']");
    private final By  costCenterChoice= By.xpath("//select[@ng-model='transfer.CostCenterId']//option[normalize-space()='مخازن']");
    private final By  addDetailsBTN= By.xpath("//a[@ng-click='addTransferDetail()']");
    private final By  selectItemDD= By.xpath("(//span[starts-with(@id, 'select3-singleSelect-') and contains(@class, 'select3-selection__rendered') and @title='-- Select Item--'])[last()]");
    private final By  selectUnitDD= By.xpath("(//select[@ng-model='transferDetail.UnitId'])[last()]");
    private final By  quantity= By.xpath("(//input[@ng-model='transferDetail.Quantity'])[last()]");
    private final By  availableQuantity= By.xpath("(//span[contains(@class, 'form-control') and contains(@class, 'grayBackground')])[last()]");
    private final By  saveBTN= By.xpath("//input[@type='submit' and @value='Save' and contains(@class, 'btn-success')]");

    public By getSelectItemChoice(String itemName) {
        return By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), '" + itemName + "')]");
    }
    public By getItemUnitChoice(String unitName) {
        return By.xpath("(//select[@ng-model='transferDetail.UnitId'])[last()]//option[contains(normalize-space(), '" + unitName + "')]");
    }


    //Actions


    @Step("Create A WareHouse Transfer")
    public WarehouseTransfer createWarehouseTransfer(List<RawItem> rawItems, List<SemiFinishedItem> semiItems) throws InterruptedException {
        // 1. إدخال بيانات الـ Header
        driver.element().clickElement(branchDD).clickElement(branchChoice);
        driver.element().clickElement(transferTypeDD).clickElement(transferTypeChoice);
        driver.element().clickElement(costCalculationMethodDD).clickElement(costCalculationMethodChoice);
        driver.element().clickElement(wareHouseTransferDD).clickElement(wareHouseTransferChoice);
        driver.element().clickElement(recevingWareHouseDD).clickElement(recevingWareHouseChoice);


        // 2. حلقة تكرار إضافة المواد الخام (Raw Items)
        if (rawItems != null && !rawItems.isEmpty()) {
            for (RawItem rawItem : rawItems) {
                addItemRowWithHalfAvailableQty(rawItem.getName(), rawItem.getUnitCode());
            }
        }

        // 3. حلقة تكرار إضافة الأصناف نصف المصنعة (Semi-Finished Items)
        if (semiItems != null && !semiItems.isEmpty()) {
            for (SemiFinishedItem semiItem : semiItems) {
                addItemRowWithHalfAvailableQty(semiItem.getName(), semiItem.getUnitCode());
            }
        }

        driver.element().clickElement(saveBTN);
        SuccessToast.verify(driver, "Warehouse Transfer");

        return this;
    }

    private void addItemRowWithHalfAvailableQty(String itemName, String unitName) throws InterruptedException {
        // إضافة سطر جديد
        driver.element().clickElement(addDetailsBTN);

        // اختيار الصنف
        driver.element().clickElement(selectItemDD);
        driver.element().clickElement(getSelectItemChoice(itemName));

        // اختيار الوحدة
        driver.element().clickElement(selectUnitDD);
        driver.element().clickElement(getItemUnitChoice(unitName));

        // انتظار بسيط حتى يقوم AngularJS بتحديث قيمة الكمية المتاحة بعد اختيار الوحدة
        Thread.sleep(500);

        // قراءة الكمية المتاحة وحساب نصفها
        String availableQtyText = driver.element().getElementText(availableQuantity).trim();
        double availableQtyValue = Double.parseDouble(availableQtyText);
        double halfQtyValue = availableQtyValue / 2.0;

        // إدخال نصف الكمية المتاحة في حقل الكمية
        driver.element().typeText(quantity, String.valueOf(halfQtyValue));
    }


}
