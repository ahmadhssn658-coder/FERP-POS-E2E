package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.time.Duration;
import java.time.Year;
import java.util.Arrays;

public class SettingPage {
    //constractor
    private final GUIDriver driver;
    public SettingPage(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final  By generalSettingsDropdown = By.xpath("//span[contains(@text, 'General Settings') or normalize-space()='General Settings']/ancestor::a");
    private final By administrativeSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Administrative Settings']/ancestor::a");
    private final By salesSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Sales Settings']/ancestor::a");
    private final By taxesAndServicesDropdown = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Taxes and Services']/ancestor::a");
    private final By printersDataDropdown = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Printers Data']/ancestor::a");
    private final By customersDataDropdown = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Customers Data']/ancestor::a");
    private final By insurancesDropdown = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Insurances']/ancestor::a");
    private final By productSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Products Settings']/ancestor::a");
    private final By offersDropdown = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Offers']/ancestor::a");
    private final By productsPriceDropdown = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Products Price']/ancestor::a");
    private final By accountSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Accounts Settings']/ancestor::a");
    private final By serviceSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Services Settings']/ancestor::a");
    private final By deliveryServiceDropdown = By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Delivery Service']/ancestor::a");
    private final By warehouseSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Warehouses Settings']/ancestor::a");
    private final By purchasesSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Purchases Settings']/ancestor::a");
    private final By warehouseSettingsItem = By.xpath("//li[contains(@class,'nav-item') and .//a[contains(@class,'nav-toggle') and .//span[normalize-space()='Warehouses Settings']]]");
    private final By hrSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='HR Settings']/ancestor::a");
    private final By attendanceSettingsDropdown = By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Attendance Settings']/ancestor::a");
    private final By locationdata=By.xpath("//span[contains(@class, 'subMenu-span3') and normalize-space()='Locations Data']/ancestor::a");
    private final By countriesLink = By.cssSelector("a[href='/#!/Countries']");
    private final By provincesLink = By.cssSelector("a[href='/#!/Governments']");
    private final By citiesLink = By.cssSelector("a[href='/#!/Cities']");
    private final By regionsLink = By.cssSelector("a[href='/#!/Regions']");
    private final By companyDataLink = By.cssSelector("a[href='/#!/Companies']");
    private final By branchesDataLink = By.cssSelector("a[href='/#!/Branches']");
    private final By nationalityDataLink = By.cssSelector("a[href='/#!/Nationality']");
    private final By financialPeriodsLink = By.cssSelector("a[href='/#!/FinancialPeriods']");
    private final By systemSettingsLink = By.cssSelector("a[href='/#!/SystemSetting']");
    private final By importFromExcelLink = By.cssSelector("a[href='/#!/ImportFromExcel']");
    private final By editDescriptionsLink = By.cssSelector("a[href='/#!/EditDescriptions']");
    private final By employeesGroupsLink = By.cssSelector("a[href='/#!/EmployeeGroup']");
    private final By employeesDataLink = By.cssSelector("a[href='/#!/Employee']");
    private final By employeesMealsLink = By.cssSelector("a[href='/#!/EmployeeMeal']");
    private final By workDaysLink = By.cssSelector("a[href='/#!/WorkDays']");
    private final By workShiftsLink = By.cssSelector("a[href='/#!/WorkTimes']");
    private final By hallsDataLink = By.cssSelector("a[href='/#!/Halls']");
    private final By tablesDataLink = By.cssSelector("a[href='/#!/Tables']");
    private final By posLink = By.cssSelector("a[href='/#!/PointOfSales']");
    private final By ordersTypesLink = By.cssSelector("a[href='/#!/OrderTypes']");
    private final By paymentMethodsLink = By.cssSelector("a[href='/#!/OrderPayType']");
    private final By orderCancelationReasonsLink = By.cssSelector("a[href='/#!/CancellationReasons']");
    private final By ordersMinimumChargeLink = By.cssSelector("a[href='/#!/MinimumCharges']");
    private final By notesLink = By.cssSelector("a[href='/#!/Note']");
    private final By taxesLink = By.cssSelector("a[href='/#!/Taxes']");
    private final By addVatTaxBtn = By.cssSelector("div.actions > a.btn");
    private final By taxNameInput = By.cssSelector("input[ng-model='tax.Name']");
    private final By branchTestCheckboxSpan = By.cssSelector("label.mt-checkbox > input[ng-model='branch.checked'][value='1'] ~ span");
    private final By taxValueInput = By.cssSelector("input[type='number'][ng-model='tax.Value']");
    private final By selectAccountDropdown = By.cssSelector("span.select3-selection__rendered[title='-- Select Account --']");
    private final By anyAccountOption = By.xpath("(//ul[contains(@class,'select3-results__options')]//li[contains(@class,'select3-results__option') and normalize-space()!='' and not(contains(normalize-space(),'-- Select'))])[2]");
    private final By serviceAdditionalChargeLink = By.cssSelector("a[href='/#!/ServiceCharge']");
    private final By saveBtn00 = By.cssSelector("input[type='submit'][value='Save'].btn-success");
    private final By closeModalBtn = By.cssSelector("div.modal.in input[type='button'][value='Close'][ng-click='cancel()']");
    private final By printersDataLink = By.cssSelector("a[href='/#!/Printers']");
    private final By printersSettingsLink = By.cssSelector("a[href='/#!/PrinterSettings']");
    private final By customersClassificationLink = By.cssSelector("a[href='/#!/CustomerType']");
    private final By customersDataLink = By.cssSelector("a[href='/#!/Customer']");
    private final By insuranceGroupsLink = By.cssSelector("a[href='/#!/InsuranceGroup']");
    private final By insurancesLink = By.cssSelector("a[href='/#!/Insurance']");
    private final By mealsPeriodsLink = By.cssSelector("a[href='/#!/Meals']");
    private final By productsUnitsLink = By.cssSelector("a[href='/#!/ProductVolumes']");
    private final By productsTypesLink = By.cssSelector("a[href='/#!/ProductType']");
    private final By productsClassificationLink = By.cssSelector("a[href='/#!/ProductClass']");
    private final By productsGroupLink = By.cssSelector("a[href='/#!/ProductGroup']");
    private final By productsLink = By.cssSelector("a[href='/#!/Product']");
    private final By productsOrderLink = By.cssSelector("a[href='/#!/OrderOfProducts']");
    private final By tagManagementLink = By.cssSelector("a[href='/#!/TagManagement']");
    private final By weightsSettingsLink = By.cssSelector("a[href='/#!/BarcodeSettings']");
    private final By productsOffersLink = By.cssSelector("a[href='/#!/Promos']");
    private final By customersPromotionalOffersLink = By.cssSelector("a[href='/#!/CustomerDiscounts']");
    private final By pricesClassificationLink = By.cssSelector("a[href='/#!/PricingClasses']");
    private final By pricingPriorityLink = By.cssSelector("a[href='/#!/ProducPricingPriority']");
    private final By accountsSettingsLink = By.cssSelector("a[href='/#!/accounting/settings']");
    private final By inputsConfigurationLink = By.cssSelector("a[href='/#!/accounting/Jv']");
    private final By currencyCategoriesLink = By.cssSelector("a[href='/#!/Category/All']");
    private final By currenciesLink = By.cssSelector("a[href='/#!/Currency/All']");
    private final By accountsGroupLink = By.cssSelector("a[href='/#!/accounting/accGroup']");
    private final By chartOfAccountsLink = By.cssSelector("a[href='/#!/accounting/']");
    private final By costCentersLink = By.cssSelector("a[href='/#!/accounting/costcenter']");
    private final By cashesLink = By.cssSelector("a[href='/#!/CashInHands/All']");
    private final By banksLink = By.cssSelector("a[href='/#!/CashAtBanks/All']");
    private final By intermediaryAccountsLink = By.cssSelector("a[href='/#!/accounting/IntermediateAccounts']");
    private final By driversDataLink = By.cssSelector("a[href='/#!/Drivers']");
    private final By deliveryPriceLink = By.cssSelector("a[href='/#!/RegionsDelivery']");
    private final By warehousesTypesLink = By.cssSelector("a[href='/#!/StockTypes']");
    private final By warehousesLink = By.cssSelector("a[href='/#!/Stocks']");
    private final By transactionsTypesSettingLink = By.cssSelector("a[href='/#!/SettingsTypes']");
    private final By itemsUnitsLink = By.cssSelector("a[href='/#!/Units']");
    private final By itemsClassificationLink = By.cssSelector("a[href='/#!/ItemGroups']");
    private final By vendorsGroupsLink = By.cssSelector("a[href='/#!/VendorGroup']");
    private final By vendorsLink = By.cssSelector("a[href='/#!/AddVendors']");
    private final By generalCodingsLink = By.cssSelector("a[href='/#!/GeneralCodings']");
    private final By salaryArticlesCodingLink = By.cssSelector("a[href='/#!/CodingSalaryArticles']");
    private final By managementPeriodsLink = By.cssSelector("a[href='/#!/HrManagmentPeriods']");
    private final By officialHolidaysLink = By.cssSelector("a[href='/#!/OfficialVacations']");
    private final By organizationalStructureLink = By.cssSelector("a[href='/#!/OrganizationStructure']");
    private final By attendanceEmployeesDataLink = By.cssSelector("a[href='/#!/EmployeeData']");
    private final By attendanceSheetsLink = By.cssSelector("a[href='/#!/Schedules']");
    private final By hrSchedulePolicyLink = By.cssSelector("a[href='/#!/HrSchedulePolicys']");
    private final By settingsModuleBtn = By.cssSelector("button[ng-click=\"changeName('settings')\"]");

    private final By itemsDataLink = By.cssSelector("a[href='/#!/Items']");
    private final By importTypeDropdown = By.xpath("//select[@ng-model='importFromExcel.ImportTypeId']");
    private final By accountsOption = By.xpath("//option[normalize-space()='Accounts']");
    private final By fileTypeDropdown = By.xpath("//select[@ng-model='importFromExcel.FileType']");
    private final By externalFileOption = By.xpath("//select[@ng-model='importFromExcel.FileType']/option[@value='2']");
    // استهداف حقل رفع الملفات بناءً على نوعه ودالة الـ onchange الخاصة بـ Angular
    private final By chooseFileInput = By.xpath("//input[@type='file' and contains(@onchange, 'importExcel')]");
    private final By saveimport = By.xpath("//input[@type='submit' and @value='Save']");
    // تحديد حقل "من تاريخ" (From Date)
    private final By fromDateInput = By.xpath("//input[@ng-model='setting.FromDate']");

    // تحديد حقل "إلى تاريخ" (To Date)
    private final By toDateInput = By.xpath("//input[@ng-model='setting.ToDate']");
    private final By saveBtn = By.xpath("//button[@type='submit' and normalize-space()='Save']");


    // باستخدام ng-model (الأفضل في Angular)
    private final By discountAccountDropdown = By.xpath("//select[@ng-model='intermediateAccounts.DiscountAccount']");
    private final By discountAccountChoice = By.xpath("//select[@name='DiscountAccount']/option[@label='بنك 1 => 1112010001']");
    private final By deliveryServiceAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.DeliveryAccount']");
    private final By deliveryServiceAccountChoice = By.xpath("//select[@name='DeliveryAccount']/option[@label='بنك 2 => 1112010002']");
    private final By cashiersRevenuesAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.CashierRevenueAccount']");
    private final By cashiersRevenuesAccountChoice = By.xpath("//select[@name='CashierRevenueAccount']/option[@label='شيكات مستحقة القبض => 1113010001']");
    private final By insuranceAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.InsuranceAccount']");
    private final By insuranceAccountChoice = By.xpath("//select[@name='InsuranceAccount']/option[@label='سلف عهدة => 1132010001']");
    private final By transferAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.TransferAccount']");
    private final By transferAccountChoice = By.xpath("//select[@name='TransferAccount']/option[@label='سلف عهدة => 1132010001']");
    private final By returnPurchaseAndIncomingAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.ReturnPurchaseAndIncomingAccount']");
    private final By returnPurchaseAndIncomingAccountChoice = By.xpath("//select[@name='ReturnPurchaseAndIncomingAccount']/option[@label='مخزون => 1141010001']");
    private final By profitAndLossAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.ProfitAndLossAccount']");
    private final By profitAndLossAccountChoice = By.xpath("//select[@name='ProfitAndLossAccount']/option[@label='مخزون => 1141010001']");
    private final By roundingAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.RoundingAccount']");
    private final By roundingAccountChoice = By.xpath("//select[@name='RoundingAccount']/option[@label='مخزون => 1141010001']");
    private final By outgoingWithSellingPriceAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.OutgoingWithSellingPriceAccount']");
    private final By outgoingWithSellingPriceAccountChoice = By.xpath("//select[@name='OutgoingWithSellingPriceAccount']/option[@label='مخزون => 1141010001']");
    private final By minimumOrdersAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.MinimumOrdersAccount']");
    private final By minimumOrdersAccountChoice = By.xpath("//select[@name='MinimumOrdersAccount']/option[@label='مخزون => 1141010001']");
    private final By salesCommissionAccountDD = By.xpath("//select[@ng-model='intermediateAccounts.SalesCommissionAccount']");
    private final By salesCommissionAccountChoice = By.xpath("(//select[@name='MinimumOrdersAccount']/option[@label='مخزون => 1141010001'])[2]");
    private final By saveBTNForAcoounts = By.xpath("//input[@type='submit' and @value='Save']");
    private final By successToast = By.xpath("//div[contains(@class, 'toast-success')]//div[@class='toast-message']");
    private final By successToastMsg = By.cssSelector("div.toast.toast-success > div.toast-message");

    private static final int MAX_ATTEMPTS = 2; // 1st run + 1 retry
    private static final String EXPECTED_SUCCESS_MSG = "Operation successfully performed";

    private final By homeBtn = By.xpath("//a[@href='/' and .//i[contains(@class, 'icon-home')]]");

    //methods
    @Step("Go To Item Data Page")
    public ItemDataPage goToItemDataPage() throws InterruptedException {
        boolean iswarehouseappear=driver.element().isElementVisible(warehouseSettingsDropdown);
        if (!iswarehouseappear){
            driver.element().clickElement(settingsModuleBtn);
        }
        Thread.sleep(2000);
        driver.element().clickElement(warehouseSettingsDropdown);
        Thread.sleep(2000);
        driver.element().clickElement(itemsDataLink);
        return new ItemDataPage(driver);
    }

    @Step("Add System period for the current year")
    public void addCurrentYearSystemPeriod() throws InterruptedException {
        int year = Year.now().getValue();
        addSystemPeriod("01/01/" + year, "12/31/" + year);
    }

    @Step("Add System period from {0} to {1}")
    public void addSystemPeriod(String fromDate, String toDate) throws InterruptedException {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                if (attempt > 1) {
                    LogsManager.warn("🔄 Retry #" + (attempt - 1) + ": Navigating to Home then reopening System Settings...");
                    goToHome();
                }

                executeAddSystemPeriod(fromDate, toDate);
                return;

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw e;
            } catch (Exception | AssertionError e) {
                LogsManager.error("❌ Attempt " + attempt + " failed in addSystemPeriod: " + e.getMessage());

                if (attempt == MAX_ATTEMPTS) {
                    if (e instanceof AssertionError) {
                        throw (AssertionError) e;
                    }
                    throw new RuntimeException("Failed to add system period after " + MAX_ATTEMPTS + " attempts", e);
                }
            }
        }
    }


    @Step("Go To Product Pricing Class")
    public PricesClassifacion goToProductPrices(){
        driver.element().clickElement(productSettingsDropdown);
        driver.element().clickElement(productsPriceDropdown);
        driver.element().clickElement(pricesClassificationLink);
        return new PricesClassifacion(driver);
    }


    @Step("Add Payment Method")
    public PaymentMethod goToAddPaymentPage(){
        driver.element().clickElement(salesSettingsDropdown);
        driver.element().clickElement(paymentMethodsLink);

        return new PaymentMethod(driver);
    }

    @Step("add VAT Tax")
    public void addVATTax() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().clickElement(taxesAndServicesDropdown);
        Thread.sleep(2000);
        driver.element().clickElement(taxesLink);
        Thread.sleep(2000);
        driver.element().clickElement(addVatTaxBtn);
        driver.element().typeText(taxNameInput,"VAT");
        driver.element().clickElement(branchTestCheckboxSpan);
        driver.element().typeText(taxValueInput,"14");
        driver.element().clickElement(selectAccountDropdown);
        driver.element().clickElement(anyAccountOption);
        driver.element().clickElement(saveBtn00);
        validateSuccessToast();
        driver.element().clickElement(closeModalBtn);



    }

    @Step("Navigate to Home")
    private void goToHome() {
        driver.element().clickElement(homeBtn);
    }

    private void executeAddSystemPeriod(String fromDate, String toDate) throws InterruptedException {
        driver.element().clickElement(generalSettingsDropdown);
        driver.element().clickElement(systemSettingsLink);
        Thread.sleep(2000);

        driver.element().typeText(fromDateInput, fromDate);
        driver.element().typeText(toDateInput, toDate);
        driver.element().clickElement(saveBtn);

        validateSuccessToast();
    }

    @Step("Add order types")
    public OrderTypePage addOrderTypes() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().clickElement(salesSettingsDropdown);
        driver.element().clickElement(ordersTypesLink);

        return new OrderTypePage(driver);

    }





    // ============================================================
// Validation
// ============================================================
    @Step("Validate Success Toast Message")
    public void validateSuccessToast0() {
        String actualMessage = driver.element().getElementText(successToast).trim();
        Assert.assertEquals(
                actualMessage,
                EXPECTED_SUCCESS_MSG,
                "❌ Failed to save system period or success toast did not appear!"
        );
    }


    @Step("Import Accounts From Excel")
    public void importaccountsfromexcel() throws InterruptedException {
        driver.element().clickElement(generalSettingsDropdown);
        driver.element().clickElement(importFromExcelLink);
        driver.element().clickElement(importTypeDropdown);
        driver.element().clickElement(accountsOption);
        driver.element().clickElement(fileTypeDropdown);
        driver.element().clickElement(externalFileOption);
        Thread.sleep(2000);
                // فقط مرر المسار النسبي لملف الإكسيل داخل مشروعك:
        driver.element().uploadFile(chooseFileInput, "src/test/resources/test-data/Accounts.xlsx");
        Thread.sleep(5000);
        driver.element().clickElement(saveimport);
        Thread.sleep(3000);
        validateImportSuccess();

    }


    @Step("Validate Excel Import Success Toast")
    public void validateImportSuccess() {
        String actualMessage = driver.element().getElementText(successToast);
        Assert.assertEquals(
                actualMessage.trim(),
                "Operation successfully performed",
                "❌ Accounts Excel import failed or success toast did not appear!"
        );
    }

    @Step("Go To Item Units Page")
    public itemUnitPage goToItemUnitPage() throws InterruptedException {
        Thread.sleep(1000);
        driver.element().clickElement(warehouseSettingsDropdown);
        Thread.sleep(2000);
        driver.element().clickElement(itemsUnitsLink);
        return new itemUnitPage(driver);
    }
    @Step("Go To Item Group Page")
    public ItemGroupPage goToItemGroupPage() throws InterruptedException {
        driver.element().clickElement(warehouseSettingsDropdown);
        Thread.sleep(1000);
        driver.element().clickElement(itemsClassificationLink);
        return new ItemGroupPage(driver);
    }
    @Step("Go To Warehouse Type Page")
    public WarehouseTypePage goToWarehouseTypePage() {
        String liClasses = driver.get().findElement(warehouseSettingsItem).getAttribute("class");
        boolean isOpen = liClasses != null && Arrays.asList(liClasses.split("\\s+")).contains("open");

        if (!isOpen) {
            driver.element().clickElement(warehouseSettingsDropdown);
            new WebDriverWait(driver.get(), Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(warehousesTypesLink));
        }

        driver.element().clickElement(warehousesTypesLink);
        return new WarehouseTypePage(driver);
    }

    @Step("Go To Warehouse Page")
    public WarehousePage goToWarehousePage() throws InterruptedException {
        driver.element().clickElement(warehouseSettingsDropdown);
        driver.element().clickElement(warehousesLink);
        return new WarehousePage(driver);
    }

    @Step("Go To Adminstrative page")
    public EmployeeGroup goToAdminstrativePageEmpGroup() throws InterruptedException {
        driver.element().clickElement(administrativeSettingsDropdown);
        driver.element().clickElement(employeesGroupsLink);

        return new EmployeeGroup(driver);
    }
    @Step("Go To Employee data page")
    public EmployeeData goToAdminstrativePageEmpData(){
        driver.element().clickElement(administrativeSettingsDropdown);
        driver.element().clickElement(employeesDataLink);

     return new EmployeeData(driver);
    }

    @Step("Go To Accounts Page")
    public AccountPage goToAccountPage(){
        driver.element().clickElement(settingsModuleBtn);
        driver.element().clickElement(accountSettingsDropdown);

        return new AccountPage(driver);
    }

    @Step("Adding Intermediary Accounts")
    public SettingPage addingintermediaryAccounts() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().clickElement(settingsModuleBtn);
        Thread.sleep(2000);
        driver.element().clickElement(accountSettingsDropdown);
        Thread.sleep(2000);
        driver.element().clickElement(intermediaryAccountsLink);
        Thread.sleep(2000);
        driver.element().clickElement(discountAccountDropdown);
        driver.element().clickElement(discountAccountChoice);
        driver.element().clickElement(deliveryServiceAccountDD);
        driver.element().clickElement(deliveryServiceAccountChoice);
        driver.element().clickElement(cashiersRevenuesAccountDD);
        driver.element().clickElement(cashiersRevenuesAccountChoice);
        driver.element().clickElement(insuranceAccountDD);
        driver.element().clickElement(insuranceAccountChoice);
        driver.element().clickElement(transferAccountDD);
        driver.element().clickElement(transferAccountChoice);
        driver.element().clickElement(returnPurchaseAndIncomingAccountDD);
        driver.element().clickElement(returnPurchaseAndIncomingAccountChoice);
        driver.element().clickElement(profitAndLossAccountDD);
        driver.element().clickElement(profitAndLossAccountChoice);
        driver.element().clickElement(roundingAccountDD);
        driver.element().clickElement(roundingAccountChoice);
        driver.element().clickElement(outgoingWithSellingPriceAccountDD);
        driver.element().clickElement(outgoingWithSellingPriceAccountChoice);
        driver.element().clickElement(minimumOrdersAccountDD);
        driver.element().clickElement(minimumOrdersAccountChoice);
        driver.element().clickElement(salesCommissionAccountDD);
        driver.element().clickElement(salesCommissionAccountChoice);
        driver.element().clickElement(saveBTNForAcoounts);


        return this;


    }
    @Step("Go to Product Page")
    public ProductPage gotoProductsPage(){
        driver.element().clickElement(productSettingsDropdown);
    return new ProductPage(driver);
    }

    @Step ("Go To Purchase screen for vendors")
    public VendorsPage gotoVendorsPage() throws InterruptedException {
        Thread.sleep(2000);

        driver.element().clickElement(purchasesSettingsDropdown);
        return new VendorsPage(driver);
    }



    @Step("Validate Success Toast Message")
    public SettingPage validateSuccessToast() {
        String actualToast = driver.element().getElementText(successToastMsg).trim();
        Assert.assertEquals(
                actualToast,
                EXPECTED_SUCCESS_MSG,
                "❌ رسالة النجاح لم تظهر أو النص غير مطابق!"
        );
        return this;
    }
}
