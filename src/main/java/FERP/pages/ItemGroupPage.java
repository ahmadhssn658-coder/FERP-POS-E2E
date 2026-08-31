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
