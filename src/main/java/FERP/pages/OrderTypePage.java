package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class OrderTypePage {
    private final GUIDriver driver;

    public OrderTypePage(GUIDriver driver) {
        this.driver = driver;
    }
    // Locators

    private final By addOrderTypesBtn = By.xpath("//a[@ng-click='openOrderTypeModal(orderType)']");
    private final By orderTypeNameInput = By.xpath("//input[@ng-model='orderType.Name']");

    // Dropdown
    private final By orderTypeSelect = By.xpath("//select[@ng-model='orderType.Value']");

    // Individual Order Type Options
    private final By takeAwayOption = By.xpath("//select[@ng-model='orderType.Value']/option[@value='1']");
    private final By deliveryServiceOption = By.xpath("//select[@ng-model='orderType.Value']/option[@value='2']");
    private final By reservationOption = By.xpath("//select[@ng-model='orderType.Value']/option[@value='3']");
    private final By inDoorsOption = By.xpath("//select[@ng-model='orderType.Value']/option[@value='4']");

    private final By closeModalBtn = By.xpath("//input[@type='button' and @value='Close' and @ng-click='cancel()']");

    private static final String EXPECTED_SUCCESS_MSG = "Operation successfully performed";

    private final By saveBtn = By.xpath("//input[@type='submit' and @value='Save'] | //button[@type='submit' and normalize-space()='Save']");
    private final By successToastMsg = By.xpath("//div[contains(@class,'toast-success')]//div[@class='toast-message']");

    //Actions

    @Step("Add Orders Type ")
    public OrderTypePage addOrderType() throws InterruptedException {
        driver.element().clickElement(addOrderTypesBtn);
        driver.element().typeText(orderTypeNameInput, "Take Away");
        driver.element().triggerAngularEvents(orderTypeNameInput);
        driver.element().clickElement(orderTypeSelect);
        driver.element().clickElement(takeAwayOption);
        driver.element().clickElement(saveBtn);
        validateOrderTypeSuccessToast();
        Thread.sleep(2000);
        driver.element().clickElement(closeModalBtn);
        return this;
    }

    @Step("Validate Order Type Success Toast")
    public OrderTypePage validateOrderTypeSuccessToast() {
        String actualToast = driver.element().getElementText(successToastMsg).trim();
        Assert.assertEquals(
                actualToast,
                EXPECTED_SUCCESS_MSG,
                "❌ Order Type success toast did not appear or text mismatched!"
        );
        return this;
    }
}
