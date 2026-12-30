package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AccountPage {
    private final GUIDriver driver;
    public AccountPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators
    private final By currencyCategoriesLink = By.cssSelector("a[href='/#!/Category/All']");
    private final By currenciesLink = By.cssSelector("a[href='/#!/Currency/All']");
    private final By addCurrencyBTN = By.xpath("//a[@ng-click='openEditCurrencyModal(currency)']");
    private final By nameInput = By.id("nameInput");
    private final By codeInput = By.xpath("//input[@ng-model='currency.Code']");
    private final By decimalNoInput = By.xpath("//input[@ng-model='currency.FractionName']");
    private final By exchangeRateInput = By.xpath("//input[@ng-model='currency.ExchangeRate']");
    private final By stockCurrencyCheckboxSpan = By.xpath("//input[@ng-model='currency.IsStock']/following-sibling::span");
    private final By localCurrencyRadioSpan = By.xpath("//input[@ng-model='currency.CurrencyType' and @value='2']/following-sibling::span");
    private final By saveBtn = By.xpath("//input[@type='submit' and @value='Save']");
    private final By cancelBTN = By.xpath("//input[@type='button' and @value='Cancel']");
    private final By cashesLNK = By.xpath("//a[@href='/#!/CashInHands/All']");
    private final By addCashBtn = By.xpath("//a[@ng-click='openEditCashInHandModal(cashInHand)']");
    private final By nameInputCashes = By.id("nameInput");
    private final By accountDropdown = By.xpath("//select[@ng-model='cashInHand.AccountId']");
    private final By posAccountOption = By.xpath("//select[@ng-model='cashInHand.AccountId']/option[@value='number:7']");
    private final By branchDropdown = By.xpath("//select[@ng-model='cashInHand.BranchId']");
    private final By branchTestOption = By.xpath("//select[@ng-model='cashInHand.BranchId']/option[@value='number:1']");
    private final By currencyCheckboxSpan = By.xpath("//input[@ng-model='currency.Checked']/following-sibling::span");
    private final By defaultCurrencyCheckboxSpan = By.xpath("//input[@ng-model='currency.IsDefault']/following-sibling::span");
    private final By cashNatureDropdown = By.xpath("//select[@ng-model='Type']");
    private final By receiptAndPaymentOption = By.xpath("//select[@ng-model='Type']/option[@value='3']");

    //Actions

    @Step("Add Currency")
    public AccountPage addCurrency() throws InterruptedException {
        driver.element().clickElement(currenciesLink)
                .clickElement(addCurrencyBTN)
                .typeText(nameInput, "جنيه")
                .typeText(codeInput,"100")
                .typeText(decimalNoInput,"قرش")
                .clickElement(localCurrencyRadioSpan)
                .clickElement(stockCurrencyCheckboxSpan)
                .clickElement(saveBtn)
                .clickElement(cancelBTN);
        return this;
    }

    @Step("Add Cashes ")
    public AccountPage addCashes() throws InterruptedException {
        driver.element().clickElement(cashesLNK);
        driver.browser().refreshPage();
        Thread.sleep(2000);
        driver.element().clickElement(addCashBtn);
        Thread.sleep(2000);
    try{
        driver.element().typeText(nameInputCashes,"صندوق نقطة بيع فرع الادارة");
        driver.element().clickElement(accountDropdown);
        driver.element().clickElement(posAccountOption);
        driver.element().clickElement(cashNatureDropdown);
        driver.element().clickElement(receiptAndPaymentOption);
        driver.element().clickElement(branchDropdown);
        driver.element().clickElement(branchTestOption);
        driver.element().clickElement(currencyCheckboxSpan);
        driver.element().clickElement(defaultCurrencyCheckboxSpan);
        driver.element().clickElement(saveBtn);
        Thread.sleep(2000);
        driver.element().clickElement(cancelBTN);
    }catch(InterruptedException e){
        LogsManager.info("Error In Adding Cashes ");
    }


        return this;
    }

}
