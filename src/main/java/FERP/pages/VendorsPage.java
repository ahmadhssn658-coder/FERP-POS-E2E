package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class VendorsPage {
    private final GUIDriver driver;
    public VendorsPage(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators

    private final By vendorGroupsPage=By.cssSelector("a[href=\"/#!/VendorGroup\"]");
    private final By vendorsPage=By.cssSelector("a[href=\"/#!/AddVendors\"]");
    private final By addVendorGroup=By.xpath("//a[contains(., 'Add Vendor Group')]");
    private final By nameVendorGroup=By.xpath("//input[@id='focusInput']");
    private final By foreignNameVendorGroup=By.cssSelector("input[ng-model='vendorGroup.ForeignName']");
    private final By saveVendorGroups=By.xpath("(//input[@value='Save'])[1]");
    private final By nameVendorData=By.cssSelector("input[ng-model='vendor.Name']");
    private final By groupdropdown=By.xpath("//select[@id='repeatSelect']");
    private final By groupdropdownSelect=By.xpath("//select[@id='repeatSelect']/option[2]");
    private final By account = By.cssSelector("#namesdp");
    private final By saveVendors=By.xpath("(//input[@value='Save'])[2]");
    private final By cancelvendorgroups=By.xpath("//input[@value='Cancel']");

    private final By currencyDropdown = By.xpath("//select[@ng-model='vendor.CurrencyId']");
    private final By egpCurrencyOption = By.xpath("//select[@ng-model='vendor.CurrencyId']/option[@value='number:1']");

// Actions

    @Step("Add Vendors Groups")
    public VendorsPage addVendorsGroups() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().clickElement(vendorGroupsPage);
        driver.element().clickElement(addVendorGroup);
        driver.element().typeText(nameVendorGroup,"Ahmed");
        driver.element().typeText(foreignNameVendorGroup,"AhmedHassan");
        driver.element().clickElement(saveVendorGroups);
        driver.element().clickElement(cancelvendorgroups);
        return new VendorsPage(driver);
    }

    @Step("Add Vendor data")
    public VendorsPage addVendorData() throws InterruptedException {
        Thread.sleep(2000);

        driver.element().clickElement(vendorsPage);
        driver.element().typeText(nameVendorData,"Ahmed");
        driver.element().clickElement(groupdropdown);
        driver.element().clickElement(groupdropdownSelect);
        driver.element().typeText(account,"موردون محليون | 2111010001");
        driver.element().clickElement(currencyDropdown);
        driver.element().clickElement(egpCurrencyOption);

        driver.element().clickElement(saveVendors);

        return new VendorsPage(driver);
    }
}
