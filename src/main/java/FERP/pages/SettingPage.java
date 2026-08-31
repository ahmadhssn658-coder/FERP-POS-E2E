package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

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
    private final By serviceAdditionalChargeLink = By.cssSelector("a[href='/#!/ServiceCharge']");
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
//================================= ITEM DATA PAGE =============================================
    private final By itemsDataLink = By.cssSelector("a[href='/#!/Items']");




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
    public WarehouseTypePage goToWarehouseTypePage() throws InterruptedException {

        driver.element().clickElement(warehouseSettingsDropdown);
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
}
