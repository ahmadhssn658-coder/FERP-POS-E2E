package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ItemGroupPage {
    private final GUIDriver driver;
    public ItemGroupPage(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final By addItemGroupButton = By.xpath("(//a[@ng-click=\"openItemGroupModal(itemGroup)\"])[1]");
    private final By itemNameInput = By.xpath("//input[@ng-model='itemGroup.Name']");
    private final By foreignNameInput = By.xpath("//input[@ng-model='itemGroup.ForeignName']");
    private final By saveItemGroupButton = By.cssSelector("input[type='submit'][value='Save']");
    private final By cancelItemGroupButton = By.xpath("(//input[@type='button' and @value='Close'])[1]");
    private final By messageSuccess = By.cssSelector("#toast-container .toast.toast-success .toast-message");
    private final By linkedAccountsTab = By.xpath("//a[@ng-click='setTab(2)']");
    private final By inventoryAccountDD = By.xpath("//span[contains(@id, 'select3-stockAccount') and contains(@id, 'container')]");
    private final By inventoryAccountChoice = By.xpath("//li[normalize-space()='بنك 1 | 1112010001']");
    private final By salesCostAccountDD = By.xpath("//span[contains(@id, 'select3-salesCostAccount') and contains(@id, 'container')]");
    private final By salesCostAccountChoice = By.xpath("//li[contains(@class, 'select3-results__option') and contains(text(), 'بنك 2')]");
    private final By salesReturnCostAccountDD = By.xpath("//span[contains(@id, 'select3-returnSalesCostAccount') and contains(@id, 'container')]");
    private final By salesReturnCostAccountChoice = By.xpath("//li[contains(@class, 'select3-results__option') and contains(text(), 'سلف الموظفين | 1131010001')]");
    private final By outgoingWithSellingPriceAccountDD = By.xpath("//span[contains(@id, 'select3-outgoingWithSellingPriceAccount') and contains(@id, 'container')]");
    private final By outgoingWithSellingPriceAccountChoice = By.xpath("//li[contains(@class, 'select3-results__option') and contains(text(), 'عملاء محليون | 1121010001')]");




    //Actions
    @Step("Add new item group: {0} / {1}")
    public ItemGroupPage addItemGroup(
            String name,
            String foreignName) throws InterruptedException {

        Thread.sleep(3000);

        driver.element().clickElement(addItemGroupButton);

        driver.element().typeText(
                itemNameInput,
                name
        );

        driver.element().typeText(
                foreignNameInput,
                foreignName
        );
        driver.element().clickElement(linkedAccountsTab);
        Thread.sleep(1000);
        driver.element().clickElement(inventoryAccountDD);
        Thread.sleep(1000);
        driver.element().clickElement(inventoryAccountChoice);
        Thread.sleep(1000);
        driver.element().clickElement(salesCostAccountDD);
        Thread.sleep(1000);
        driver.element().clickElement(salesCostAccountChoice);
        Thread.sleep(1000);
        driver.element().clickElement(salesReturnCostAccountDD);
        Thread.sleep(1000);
        driver.element().clickElement(salesReturnCostAccountChoice);
        Thread.sleep(1000);
        driver.element().clickElement(outgoingWithSellingPriceAccountDD);
        Thread.sleep(1000);
        driver.element().clickElement(outgoingWithSellingPriceAccountChoice);
        Thread.sleep(1000);

        driver.element().clickElement(saveItemGroupButton);

        return this;
    }


    //Validation
    public ItemGroupPage getSuccessfullyMessage() {
        Assert.assertTrue(driver.element().isElementVisible(messageSuccess));
        LogsManager.info("Successfully message is displayed");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Successfully message");
        driver.element().clickElement(cancelItemGroupButton);
        return this;
    }

}
