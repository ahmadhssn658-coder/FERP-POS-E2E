package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ProductPage {
    private final GUIDriver driver;

    public ProductPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Constants
    private static final String EXPECTED_SUCCESS_MSG = "Operation successfully performed";

    // Locators
    private final By addGroup = By.cssSelector("a[ng-click='openEditProductGroupModal()']");
    private final By branchDropdown = By.cssSelector("select[ng-model='productGroup.BranchId']");
    private final By branchTestOptionByValue = By.cssSelector("select[ng-model='productGroup.BranchId'] > option[value='number:1']");
    private final By groupNameInput = By.cssSelector("input[ng-model='productGroup.Name']");
    private final By productsPriceMenu = By.xpath("//a[contains(@class,'nav-toggle') and .//span[normalize-space()='Products Price']]");
    private final By pricesClassificationMenu = By.xpath("//a[@href='/#!/PricingClasses' and .//span[normalize-space()='Prices Classification']]");
    private final By addPricesClassificationsBtn = By.cssSelector("a[ng-click*='openPricingClassModal']");
    private final By pricingClassNameInput = By.cssSelector("input[ng-model='pricingClass.Name']");
    private final By saveBtn = By.cssSelector("div.modal.in div.form-group.pull-right > input[type='submit'][value='Save']");
    private final By closeBtn = By.cssSelector("div.modal.in div.form-group.pull-right > input[type='button'][value='Close'][ng-click='cancel()']");
    private final By successToastMsg = By.cssSelector("div.toast.toast-success > div.toast-message");
    private final By modalBackdrop = By.cssSelector(".modal-backdrop");
    private final By productsTypesMenu = By.cssSelector("a.nav-link[href='/#!/ProductType']");
    private final By addProductTypesBtn = By.cssSelector("a[ng-click*='openProductTypeModal']");
    private final By productTypeNameInput = By.cssSelector("input[ng-model='productType.Name']");
    private final By productsGroupMenu = By.cssSelector("a.nav-link[href='/#!/ProductGroup']");
    private final By addGroupBtn = By.cssSelector("a[ng-click*='openEditProductGroupModal']");
    private final By productGroupBranchSelect = By.cssSelector("select[ng-model='productGroup.BranchId']");
    private final By productGroupBranchOptionByValue = By.cssSelector("select[ng-model='productGroup.BranchId'] > option[value='number:1']");
    private final By productGroupNameInput = By.cssSelector("input[ng-model='productGroup.Name']");
    private final By pricingClassSelect = By.cssSelector("select[ng-model='productGroup.PricingClassId']");
    private final By productTypeSelect = By.cssSelector("select[ng-model='productGroup.ProductTypeId']");
    private final By productTypeOptionByValue = By.cssSelector("select[ng-model='productGroup.ProductTypeId'] > option[value='number:1']");
    private final By linkedAccountsTab = By.cssSelector("li > a[ng-click='setTab(4)']");

    private final By productsMenu = By.cssSelector("li.nav-item > a.nav-link[href='/#!/Product']");
    private final By productsUnitsMenu = By.cssSelector("li.nav-item > a.nav-link[href='/#!/ProductVolumes']");
    private final By salesAccountDropdown = By.cssSelector("span.select3-selection[aria-labelledby*='SalesAccount'] span.select3-selection__rendered");
    private final By salesAccountOptionByNumber = By.cssSelector("ul.select3-results__options > li.select3-results__option[id$='-number:15']");

    private final By returnSalesAccountDropdown = By.cssSelector("span.select3-selection[aria-labelledby*='ReturnSalesAccount'] span.select3-selection__rendered");
    private final By returnSalesAccountOptionByNumber = By.cssSelector("ul.select3-results__options > li.select3-results__option[id$='-number:41']");

    private final By anySelect3Option = By.cssSelector("ul.select3-results__options > li.select3-results__option");

    private final By pricingClassOptionByValue=By.cssSelector("select[ng-model='productGroup.PricingClassId'] > option[value='number:1']");

    private final By addProductUnitBtn = By.cssSelector("a[ng-click*='openVolumeModal']");
    private final By productUnitNameInput = By.cssSelector("input[ng-model='volume.Name']");
    private final By productUnitForeignNameInput = By.cssSelector("input[ng-model='volume.ForeignName']");
    private final By parentSizeDD = By.cssSelector("select[name='singleSelect'][ng-model='volume.ParentId']");
    private final By parentSizeChoices = By.cssSelector("select[ng-model='volume.ParentId'] > option[value='number:1']");
    private final By equivalentfromParentSize = By.xpath("(//input[@type='number' and @ng-model='volume.SizeFromParent'])[2]");
    private final By volumeForeignNameInput = By.cssSelector("div.modal.in input[ng-model='volume.ForeignName']");
    private final By addProductLink = By.cssSelector("a.btn[href='/#!/AddProduct']");
    private final By productNameInput = By.cssSelector("input[ng-model='product.Name']");
    private final By productsGroupDD = By.cssSelector("select[ng-model='product.ProductGroupId']");

    private final By kosharyGroupOptionByValue = By.cssSelector("select[ng-model='product.ProductGroupId'] > option[value='number:1']");
    private final By vatCheckboxSpan = By.cssSelector("div.mt-checkbox-inline > label.mt-checkbox > input[type='checkbox'][value='1'] + span");
    private final By productsUnitsTabLink = By.cssSelector("li[ng-class*='isSet(3)'] > a[ng-click='setTab(3)']");
    private final By addUnitToProductBtn = By.cssSelector("input[type='button'][value='Add Unit to Product'][ng-click='addProductVolume()']");
    private final By productVolumeSelect = By.cssSelector("select[ng-model='productVolume.VolumeId']");
    private final By mainUnitForFirstUnit = By.xpath("(//label[contains(@class,'mt-checkbox')]/input[@type='checkbox' and @name='mainUnitRadio' and @ng-model='productVolume.MainUnit']/following-sibling::span)[1]");
    private final By smallUnitOptionForFirstUnit = By.xpath("(//select[@ng-model='productVolume.VolumeId']/option[normalize-space()='صغير'])[1]");
    private final By mediumUnitOptionForFirstUnit = By.xpath("(//select[@ng-model='productVolume.VolumeId']/option[normalize-space()='وسط'])[1]");
    private final By largeUnitOptionForFirstUnit = By.xpath("(//select[@ng-model='productVolume.VolumeId']/option[normalize-space()='كبير'])[1]");
    private final By firstRowEquivalentInput = By.xpath("(//input[@type='number' and @ng-model='productVolume.SizeFromMainUnit'])[1]");
    private final By sizeFromMainUnitInput = By.cssSelector("input[type='number'][ng-model='productVolume.SizeFromMainUnit']");
    private final By secondRowUnitSelect = By.xpath("(//select[@ng-model='productVolume.VolumeId'])[2]");
    private final By smallUnitOptionForSecondUnit = By.xpath("(//select[@ng-model='productVolume.VolumeId']/option[normalize-space()='صغير'])[2]");
    private final By mediumUnitOptionForSecondUnit = By.xpath("(//select[@ng-model='productVolume.VolumeId']/option[normalize-space()='وسط'])[2]");
    private final By largeUnitOptionForSecondUnit = By.xpath("(//select[@ng-model='productVolume.VolumeId']/option[normalize-space()='كبير'])[2]");
    private final By mainUnitForSecondUnit = By.xpath("(//label[contains(@class,'mt-checkbox')]/input[@type='checkbox' and @name='mainUnitRadio' and @ng-model='productVolume.MainUnit']/following-sibling::span)[2]");
    private final By secondRowEquivalentInput = By.xpath("(//input[@type='number' and @ng-model='productVolume.SizeFromMainUnit'])[2]");






    @Step("Add Products Units ")
    public ProductPage addProductsUnits(){
        driver.element().clickElement(productsMenu);
        driver.element().clickElement(productsUnitsMenu);
        driver.element().clickElement(addProductUnitBtn);
        driver.element().typeText(productUnitNameInput,"صغير");
        driver.element().typeText(productUnitForeignNameInput,"صغير");
        driver.element().clickElement(saveBtn);
        driver.element().typeText(productUnitNameInput,"وسط");
        driver.element().typeText(productUnitForeignNameInput,"وسط");
        driver.element().clickElement(parentSizeDD);
        driver.element().clickElement(parentSizeChoices);
        driver.element().typeText(equivalentfromParentSize,"2");
        driver.element().clickElement(saveBtn);
        driver.element().typeText(productUnitNameInput,"كبير");
        driver.element().typeText(productUnitForeignNameInput,"كبير");
        driver.element().clickElement(parentSizeDD);
        driver.element().clickElement(parentSizeChoices);
        driver.element().typeText(equivalentfromParentSize,"3");
        driver.element().clickElement(saveBtn);
        driver.element().clickElement(closeBtn);

        return this;
    }



    // Actions & Validations
    @Step("Add Pricing Classifications")
    public ProductPage addPricesClassifications() {
        driver.element().clickElement(productsPriceMenu);
        driver.element().clickElement(pricesClassificationMenu);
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
    @Step("Add Product Type ")
    public ProductPage addProductTypes() {
        driver.element().clickElement(productsTypesMenu);
        driver.element().clickElement(addProductTypesBtn);
        driver.element().typeText(productTypeNameInput,"وجبات رئيسية");
        driver.element().clickElement(saveBtn);
        validateSuccessToast();
        driver.element().clickElement(closeBtn);
        new WebDriverWait(driver.get(), Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(modalBackdrop));
        return this;
    }


    @Step("Add Product Group: Name=[{0}], PricingValue=[{1}]")
    public ProductPage addProductGroup(String groupName, String pricingOptionValue) {
        driver.element().clickElement(productsGroupMenu);
        driver.element().clickElement(addGroupBtn);

        driver.element().clickElement(productGroupBranchSelect);
        driver.element().clickElement(productGroupBranchOptionByValue);
        driver.element().triggerAngularEvents(productGroupBranchSelect);

        driver.element().typeText(productGroupNameInput, groupName);
        driver.element().triggerAngularEvents(productGroupNameInput);

        driver.element().clickElement(pricingClassSelect);
        driver.element().clickElement(pricingClassOptionByValue);
        driver.element().triggerAngularEvents(pricingClassSelect);

        driver.element().clickElement(productTypeSelect);
        driver.element().clickElement(productTypeOptionByValue);
        driver.element().clickElement(productTypeSelect);
        driver.element().clickElement(linkedAccountsTab);
        driver.element().clickElement(salesAccountDropdown);
        driver.element().clickElement(salesAccountOptionByNumber);
        driver.element().clickElement(returnSalesAccountDropdown);
        driver.element().clickElement(returnSalesAccountOptionByNumber);

        driver.element().clickElement(saveBtn);
        validateSuccessToast();
        driver.element().clickElement(closeBtn);

        new WebDriverWait(driver.get(), Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(modalBackdrop));

        return this;
    }


    @Step("Add Product Meal")
    public ProductPage addProductMeal() {

        driver.browser().refreshPage();
        driver.element().clickElement(productsMenu);
        driver.element().clickElement(addProductLink);
        driver.element().typeText(productNameInput,"علبه كشرى");
        driver.element().clickElement(productsGroupDD);
        driver.element().clickElement(kosharyGroupOptionByValue);
        driver.element().clickElement(vatCheckboxSpan);
        driver.element().clickElement(productsUnitsTabLink);
        driver.element().clickElement(addUnitToProductBtn);
        driver.element().clickElement(productVolumeSelect);
        driver.element().clickElement(smallUnitOptionForFirstUnit);
        ensureFirstUnitMainUnitChecked();
        driver.element().typeText(firstRowEquivalentInput,"1");
        driver.element().clickElement(addUnitToProductBtn);
        driver.element().clickElement(productVolumeSelect);
        driver.element().clickElement(mediumUnitOptionForSecondUnit);
        driver.element().typeText(secondRowEquivalentInput,"2");
        driver.element().clickElement(addUnitToProductBtn);
        driver.element().clickElement(productVolumeSelect);
        driver.element().clickElement(largeUnitOptionForSecondUnit);
        driver.element().typeText(secondRowEquivalentInput,"2");

        return this;
    }


    @Step("Ensure Main Unit is selected for first unit row")
    public ProductPage ensureFirstUnitMainUnitChecked() {
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
        org.openqa.selenium.WebElement checkbox = wait.until(
                ExpectedConditions.presenceOfElementLocated(mainUnitForFirstUnit)
        );

        boolean isChecked = checkbox.isSelected();
        if (!isChecked) {
            driver.element().clickElement(mainUnitForFirstUnit);
            driver.element().triggerAngularEvents(mainUnitForFirstUnit);
        }
        return this;
    }


    @Step("Validate Success Toast Message")
    public ProductPage validateSuccessToast() {
        String actualToast = driver.element().getElementText(successToastMsg).trim();
        Assert.assertEquals(
                actualToast,
                EXPECTED_SUCCESS_MSG,
                "❌ Success toast did not appear or message mismatched!"
        );
        return this;
    }
}