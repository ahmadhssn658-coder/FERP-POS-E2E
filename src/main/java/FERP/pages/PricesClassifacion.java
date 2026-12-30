package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class PricesClassifacion {
    private final GUIDriver driver;
    public PricesClassifacion(GUIDriver driver) {
        this.driver=driver;
    }


    //Locators

    private final By addPricesClassificationsBtn = By.cssSelector("a[ng-click*='openPricingClassModal']");
    private final By pricingClassNameInput = By.cssSelector("input[ng-model='pricingClass.Name']");
    private final By closeBtn = By.cssSelector("div.modal.in div.form-group.pull-right > input[type='button'][value='Close'][ng-click='cancel()']");
    private final By saveBtn = By.cssSelector("div.modal.in div.form-group.pull-right > input[type='submit'][value='Save']");

    private final By productsPricingDataBtn = By.cssSelector("a[href^='/#!/ManageProductPricingClass/']");

    private static final String EXPECTED_SUCCESS_MSG = "Operation successfully performed";

    private final By successToastMsg = By.cssSelector("div.toast.toast-success > div.toast-message");
    private final By modalBackdrop = By.cssSelector(".modal-backdrop");



    //Actions

    @Step("Add Prices Classifications")
    public PricesClassifacion addPricesClassifications() {
        driver.element().clickElement(addPricesClassificationsBtn);

        driver.element().typeText(pricingClassNameInput, "تسعيره عامه");
        driver.element().triggerAngularEvents(pricingClassNameInput);

        driver.element().clickElement(saveBtn);
        validateSuccessToast();

        driver.element().clickElement(closeBtn);
        new WebDriverWait(driver.get(), Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(modalBackdrop));

        return this;
    }


    //Validations

    @Step("Validate Success Toast Message")
    public PricesClassifacion validateSuccessToast() {
        new WebDriverWait(driver.get(), Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(successToastMsg));

        String actualToast = driver.element().getElementText(successToastMsg).trim();
        Assert.assertEquals(
                actualToast,
                EXPECTED_SUCCESS_MSG,
                "❌ رسالة النجاح لم تظهر أو النص غير مطابق!"
        );
        return this;
    }




}
