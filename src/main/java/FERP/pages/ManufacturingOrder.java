package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ManufacturingOrder {
    private final GUIDriver driver;
    public ManufacturingOrder(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators


    private final By branchDD=By.xpath("//select[@ng-model='incomingComposite.BranchId']");
    private final By branchChoice=By.xpath("//select[@ng-model='incomingComposite.BranchId']//option[normalize-space()='branchTest']");
    private final By wareHouseDD=By.xpath("(//span[starts-with(@id, 'select3-singleSelect-') and contains(@class, 'select3-selection__rendered') and normalize-space(@title)='-- Select Warehouse --'])[1]");
    private final By wareHouseChoice=By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع فرعي']");
    private final By toWarehouseDD=By.xpath("(//span[starts-with(@id, 'select3-singleSelect-') and contains(@class, 'select3-selection__rendered') and normalize-space(@title)='-- Select Warehouse --'])[1]");
    private final By toWarehouseChoice=By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='مستودع فرعي']");
    private final By addDetailsBTN=By.xpath("(//a[@ng-click='addIncomingCompositeDetail()'])[1]");
    private final By selectItemDD=By.xpath("//span[starts-with(@id, 'select3-singleSelect-') and contains(@class, 'select3-selection__rendered') and normalize-space(@title)='-- Select Item --']");
    private final By selectItemChoice=By.xpath("//li[contains(@class, 'select3-results__option') and normalize-space()='تصنيع كشرى || K-11']");
    private final By saveBTN=By.xpath("//input[@type='submit' and @value='Save']");
    private final By postedToAccountsMsg = By.xpath("//div[@class='toast-message' and normalize-space()='Posted to accounts successfully']");
    private final By operationSuccessMsg = By.xpath("//div[@class='toast-message' and normalize-space()='Operation successfully performed']");



    // Actions
    @Step("Create Manufacturing Order")
    public ManufacturingOrder createManufacturingOrder() throws InterruptedException {
        Thread.sleep(5000);
        driver.element().clickElement(branchDD).clickElement(branchChoice);
        driver.element().clickElement(wareHouseDD).clickElement(wareHouseChoice);
        driver.element().clickElement(toWarehouseDD).clickElement(toWarehouseChoice);
        driver.element().clickElement(addDetailsBTN);
        driver.element().clickElement(selectItemDD).clickElement(selectItemChoice);
        Thread.sleep(1000);
        driver.element().clickElement(saveBTN);


        validateSuccessToastMessages();
        return this;
    }

    @Step("Validate success toast messages appear after saving")
    public void validateSuccessToastMessages() {
        // التحقق من ظهور رسالة ترحيل الحسابات
        driver.element().isElementVisible(postedToAccountsMsg);
        Assert.assertTrue(driver.element().isElementVisible(postedToAccountsMsg),
                "رسالة 'Posted to accounts successfully' لم تظهر!");

        // التحقق من ظهور رسالة نجاح العملية
        driver.element().isElementVisible(operationSuccessMsg);
        Assert.assertTrue(driver.element().isElementVisible(operationSuccessMsg),
                "رسالة 'Operation successfully performed' لم تظهر!");
    }





}
