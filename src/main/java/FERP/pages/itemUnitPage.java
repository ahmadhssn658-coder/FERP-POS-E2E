package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.testng.Assert;

public class itemUnitPage {
    private final GUIDriver driver;
    public itemUnitPage(GUIDriver driver) {
        this.driver = driver;
    }
    //Locators
    private final By addUnit=By.xpath("//a[@ng-click='openEditUnitModal(Unit)']");
    private final By unitType=By.xpath("//select[@name='singleSelect']");
    private final By weightUnit=By.xpath("//select[@name='singleSelect']/option[normalize-space()='Weight']");
    private final By countUnit=By.xpath("//select[@name='singleSelect']/option[@value='number:2']");
    private final By sizeUnit=By.xpath("//select[@name='singleSelect']/option[@value='number:3']");
    private final By nameOfUnit=By.xpath("//input[@id='focusInput']");
    private final By unitCode=By.xpath("//input[@ng-model='unit.Code']");
    private final By foreignName= By.cssSelector("input[ng-model='unit.ForeignName']");
    private final By integerQuantityCheckBox= By.xpath("//input[@ng-model='unit.IntegerQuantity']/following-sibling::span");
    private final By activeUnit= By.cssSelector("input[ng-model='unit.IsActive'] + span");
    private final By saveUnit= By.cssSelector("input[type='submit'][value='Save']");
    private final By cancelUnit= By.xpath("//input[@type='button' and @value='Cancel']");
    private final By messageSuccessfullyAfterAddUnit= By.xpath("//div[contains(@class,'toast-success')]//div[contains(@class,'toast-message')]");
    public By getModifyButton(String unitName) {

        return By.xpath(
                "//tr[td[normalize-space()='" + unitName + "']]//a[normalize-space()='Modify']"
        );
    }
    public By getDeleteButton(String unitName) {

        return By.xpath(
                "//tr[td[normalize-space()='" + unitName + "']]//a[normalize-space()='Delete']"
        );
    }
    private final By deleteUnitConfirmation= By.cssSelector(".sa-confirm-button-container button.confirm");
    private By unitOption(String unitName) {
        return By.xpath(
                "//ul[@role='listbox' and @aria-hidden='false']" +
                        "//li[@role='option' and normalize-space()='" +
                        unitName + "']"
        );
    }

    // Actions
    public void addWeightedUnit(String name, String code, String foreignname) {

        driver.element().clickElement(addUnit);

        driver.element().clickElement(unitType);
        driver.element().clickElement(weightUnit);

        driver.element().typeText(nameOfUnit, name);
        driver.element().typeText(unitCode, code);
        driver.element().typeText(foreignName, foreignname);

        driver.element().clickElement(saveUnit);
        getSuccessfullyMessage();
    }


    //Validation
    public void getSuccessfullyMessage() {
        Assert.assertTrue(driver.element().isElementVisible(messageSuccessfullyAfterAddUnit));
        LogsManager.info("Successfully message is displayed");
      ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Successfully message");
      driver.element().clickElement(cancelUnit);
    }
}
