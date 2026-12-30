package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.TestDataGenerator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.List;

public class GoodsReceivedPage {
    private final GUIDriver driver;
    public GoodsReceivedPage(GUIDriver driver) {
        this.driver=driver;
    }
    //Locators

    private final By branchName=By.xpath("//select[@id='focusInput']");
    private final By branchNameselected=By.xpath("//select[@ng-model='Incoming.BranchId']//option[normalize-space()='branchTest']");
    private final By incomingTypeDropDown=By.xpath("//select[@ng-model='Incoming.DocumentTypeId']");
    private final By incomingTypeChoice=By.xpath("//select[@ng-model='Incoming.DocumentTypeId']//option[normalize-space()='توريد']");
    private final By paymentTypeDD=By.xpath("//select[@ng-model='Incoming.PayType']");
    private final By paymentTypeChoice=By.xpath("//select[@ng-model='Incoming.PayType']//option[normalize-space()='Cash']");
    private final By warhouseDD=By.xpath("//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Warehouse --']");
    private final By warhouseChoice=By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع رئيسي']");
    private final By vendorsDD=By.xpath("//span[starts-with(@id, 'select3-') and contains(@id, '-container') and @title='--- Select ---']");
    private final By vendorsChoice=By.xpath("//li[contains(@class, 'select3-results__option') and contains(translate(., 'AHMED', 'ahmed'), 'ahmed')]");
    private final By accountDD=By.xpath("//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Account ---']");
    private final By accountChoice=By.xpath("//li[contains(@class, 'select3-results__option') and contains(., 'صندوق نقطة البيع | 1111010002')]");
    private final By detailaccountDD=By.xpath("//select[@ng-model='Incoming.AccountDetailId']");
    private final By detailaccountChoice=By.xpath("//select[@ng-model='Incoming.AccountDetailId']//option[normalize-space()='صندوق نقطة بيع فرع الادارة']");
    private final By costCenterDD=By.xpath("//span[contains(@class, 'select3-selection__rendered') and contains(@title, '--')]");
    private final By costCenterChoice=By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مخازن']");
    private final By addDetailBTN=By.xpath("(//a[@ng-click='addIncomingDetail()'])[1]");
    private final By selectItemDD=By.xpath("(//span[contains(@class, 'select3-selection__rendered') and @title='-- Select Item --'])[last()]");
    public By getItemChoiceByName(String itemName) {
        return By.xpath("//li[contains(@class, 'select3-results__option') and contains(normalize-space(), '" + itemName + "')]");
    }
    private final By unitDD = By.xpath("(//select[@ng-model='incomingDetail.UnitId'])[last()]");

    public By getUnitOptionByName(String unitName) {
        return By.xpath("(//select[@ng-model='incomingDetail.UnitId'])[last()]//option[contains(normalize-space(), '" + unitName + "')]");
    }
    private final By quantity=By.xpath("(//input[@ng-model='incomingDetail.Quantity'])[last()]");
    private final By unitCost=By.xpath("(//input[@ng-model='incomingDetail.Cost'])[last()]");
    private final By saveBTN=By.xpath("//input[@type='submit' and @value='Save']");
    private final By postedMSG = By.xpath("//div[@class='toast-message' and normalize-space()='Posted to accounts successfully']");
    private final By operationSuccessfullyMSG = By.xpath("//div[@class='toast-message' and normalize-space()='Operation successfully performed']");


    //Actions

    @Step("Add Goods Received  with Raw and Semi Items")
    public GoodsReceivedPage addGoodsReceived(List<RawItem> rawItems, List<SemiFinishedItem> semiItems) throws InterruptedException {
        Thread.sleep(5000);
    driver.element().clickElement(branchName);
    driver.element().clickElement(branchNameselected);
    driver.element().clickElement(incomingTypeDropDown);
    driver.element().clickElement(incomingTypeChoice);
    driver.element().clickElement(paymentTypeDD);
    driver.element().clickElement(paymentTypeChoice);
    driver.element().clickElement(warhouseDD);
    driver.element().clickElement(warhouseChoice);
    driver.element().clickElement(vendorsDD);
    driver.element().clickElement(vendorsChoice);
    driver.element().clickElement(accountDD);
    driver.element().clickElement(accountChoice);
    driver.element().clickElement(detailaccountDD);
    driver.element().clickElement(detailaccountChoice);


        // 2. حلقة تكرار إضافة المواد الخام (Raw Items)
        if (rawItems != null && !rawItems.isEmpty()) {
            for (RawItem rawItem : rawItems) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                String dynamicCost = TestDataGenerator.getRandomCost();
                driver.element().clickElement(addDetailBTN);
                driver.element().clickElement(selectItemDD);
                driver.element().clickElement(getItemChoiceByName(rawItem.getName()));

                driver.element().clickElement(unitDD);
                driver.element().clickElement(getUnitOptionByName(rawItem.getUnitCode()));

                driver.element().typeText(quantity, dynamicQuantity);
                driver.element().typeText(unitCost, dynamicCost);
            }
        }

        // 3. حلقة تكرار إضافة الأصناف نصف المصنعة (Semi Items)
        if (semiItems != null && !semiItems.isEmpty()) {
            for (SemiFinishedItem semiItem : semiItems) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                String dynamicCost = TestDataGenerator.getRandomCost();
                driver.element().clickElement(addDetailBTN);
                driver.element().clickElement(selectItemDD);
                driver.element().clickElement(getItemChoiceByName(semiItem.getName()));

                driver.element().clickElement(unitDD);
                driver.element().clickElement(getUnitOptionByName(semiItem.getUnitCode()));

                driver.element().typeText(quantity, dynamicQuantity);
                driver.element().typeText(unitCost, dynamicCost);
            }
        }

        // 4. الضغط على زر الحفظ
        driver.element().clickElement(saveBTN);

        Thread.sleep(1000);
        validateGoodsReceievedToasts();

    return this;
    }


    @Step("validate That Purchase Invoice Is Right")
    public GoodsReceivedPage validateGoodsReceievedToasts() throws InterruptedException {
        // 1. جلب النص والتحقق من الإشعار الأول
        String operationSuccessText = driver.element().getElementText(operationSuccessfullyMSG);
        Assert.assertEquals(operationSuccessText, "Operation successfully performed", "إشعار نجاح العملية لم يظهر أو النص غير متطابق");

        // 2. جلب النص والتحقق من الإشعار الثاني
        String postMSGText = driver.element().getElementText(postedMSG);
        Assert.assertEquals(postMSGText, "Posted to accounts successfully", "إشعار الترحيل للحسابات لم يظهر أو النص غير متطابق");

        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Successfully Message Operatio & Posted");
        return this;
    }

}
