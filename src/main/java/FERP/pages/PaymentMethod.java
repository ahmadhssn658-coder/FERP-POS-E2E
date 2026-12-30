package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class PaymentMethod {
    private final GUIDriver driver;
    public PaymentMethod(GUIDriver driver) {
        this.driver=driver;
    }

    // Locators

    private final By addOrderPaymentTypeBtn = By.cssSelector("a[ng-click*='openOrderPayTypeModal']");
    private final By orderPayTypeNameInput = By.cssSelector("input[ng-model='OrderPayType.Name']");
    private final By orderPayTypeForeignNameInput = By.cssSelector("input[ng-model='OrderPayType.ForeignName']");
    private final By paymentTypeSelect = By.cssSelector("select[ng-model='OrderPayType.PayType']");
    private final By paymentTypeCashOption = By.cssSelector("select[ng-model='OrderPayType.PayType'] > option[value='10']");
    private final By saveBtn = By.cssSelector("div.modal.in input[type='submit'][value='Save']");
    private final By closeBtn = By.xpath("//div[contains(@class,'modal') and contains(@class,'in')]//input[@type='button' and @value='Close' and @ng-click='cancel()']");
    private final By successToastMsg = By.cssSelector("div.toast.toast-success > div.toast-message");





    private static final String EXPECTED_SUCCESS_MSG = "Operation successfully performed";



    @Step("Add Payement Methods")
    public PaymentMethod addPaymentMethods(){


        driver.element().clickElement(addOrderPaymentTypeBtn);
        driver.element().typeText(orderPayTypeNameInput,"Cash");
        driver.element().typeText(orderPayTypeForeignNameInput,"Cash");
        driver.element().clickElement(paymentTypeSelect);
        driver.element().clickElement(paymentTypeCashOption);
        driver.element().clickElement(saveBtn);
        validateSuccessToast();
        driver.element().clickElement(closeBtn);





        return this;
    }




    @Step("Validate Success Toast Message")
    public PaymentMethod validateSuccessToast() {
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
