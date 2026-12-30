package Tests;

import FERP.RetryAnalyzer;
import FERP.pages.*;
import FERP.pojos.*;
import FERP.utils.dataReader.JsonReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import java.util.List;

@Epic("FERP End-to-End Business Cycle")
public class T01_SetupAndMasterDataTests extends BaseTest {

    private void addItem(ItemDataPage itemDataPage, RawItem item) throws Exception {
        itemDataPage.createItem(
                item.getName() != null ? item.getName() : "",
                item.getItemCode() != null ? item.getItemCode() : "",
                item.getForeignName() != null ? item.getForeignName() : "",
                item.getGroupName() != null ? item.getGroupName() : "",
                item.getDescription() != null ? item.getDescription() : "",
                item.getMinQuantity() != null ? String.valueOf(item.getMinQuantity()) : "",
                item.getMaxRequest() != null ? String.valueOf(item.getMaxRequest()) : "",
                item.getPurchaseQuantity() != null ? String.valueOf(item.getPurchaseQuantity()) : "",
                item.getGtin() != null ? String.valueOf(item.getGtin()) : "",
                item.getHsn() != null ? String.valueOf(item.getHsn()) : ""
        ).addItemUnit(item.getUnitCode() != null ? item.getUnitCode() : "");

        LogsManager.info("Added item: " + item.getName());
        itemDataPage.saveItem();
    }

    @Test(priority = 1, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Finance Setup")
    @Story("Currency Management")
    @Description("Verify adding a new currency from Settings -> Account Page.")
    public void addCurrency() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .goToAccountPage().addCurrency();
    }

    @Test(priority = 2, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Finance Setup")
    @Story("Chart of Accounts Import")
    @Description("Verify importing the chart of accounts from an Excel file.")
    public void importAccounting() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .importaccountsfromexcel();
    }

    @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Finance Setup")
    @Story("Intermediary Accounts Configuration")
    @Description("Verify configuring and saving intermediary accounts in system settings.")
    public void addingintermediaryAccounts() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .addingintermediaryAccounts();
    }

    @Test(priority = 4, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Item Groups Creation")
    @Description("Verify creating multiple item groups loaded from ItemGroups.json.")
    public void addItemGroupsTest() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemGroupPage();
        ItemGroupPage groupPage = new ItemGroupPage(guiDriver);

        List<ItemGroup> groups = JsonReader.getItemGroups("ItemGroups.json");
        for (ItemGroup group : groups) {
            groupPage.addItemGroup(group.getName(), group.getForeignName())
                    .getSuccessfullyMessage();
        }
    }

    @Test(priority = 5, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Item Units Creation")
    @Description("Verify adding weighted measurement units loaded from Units.json.")
    public void testAddWeightedUnit() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemUnitPage();
        itemUnitPage itemUnitPage = new itemUnitPage(guiDriver);

        List<ItemUnit> units = JsonReader.getItemUnits("Units.json");
        for (ItemUnit unit : units) {
            itemUnitPage.addWeightedUnit(unit.getName(), unit.getCode(), unit.getForeignName());
        }
    }

    @Test(priority = 6, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Raw Items Creation")
    @Description("Verify creating raw material items with their default units from RawItems.json.")
    public void addItemDataTest() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemDataPage = new ItemDataPage(guiDriver);

        List<RawItem> items = JsonReader.getRawItems("RawItems.json");
        for (RawItem item : items) {
            Allure.step("Add Item: " + item.getName(), () -> {
                Allure.step("Item Name: " + item.getName());
                Allure.step("Item Code: " + item.getItemCode());
                Allure.step("Group Name: " + item.getGroupName());
                addItem(itemDataPage, item);
            });
        }
    }

    @Test(priority = 7, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Semi-Finished Items Creation")
    @Description("Verify creating semi-finished items along with their unit options from SemiFinished.json.")
    public void addSemiFinishedItemsTestFromJson() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemDataPage = new ItemDataPage(guiDriver);

        List<SemiFinishedItem> items = JsonReader.getSemiFinishedItems("SemiFinished.json");
        for (SemiFinishedItem item : items) {
            itemDataPage.createSemiFinishedItem(
                    item.getName(), item.getItemCode(), item.getForeignName(),
                    item.getGroupName(), item.getDescription(), item.getMinQuantity(),
                    item.getMaxRequest(), item.getPurchaseQuantity(), item.getGtin(), item.getHsn()
            );

            for (ItemUnitOption unit : item.getUnits()) {
                itemDataPage.addItemUnitWithOptions(
                        unit.getCode(), unit.getEqualizer(), unit.isPurchaseUnit(),
                        unit.isTransferUnit(), unit.isRequestUnit(),
                        unit.isMovementReportUnit(), unit.isInventoryUnit()
                );
            }
            itemDataPage.saveItem();
            LogsManager.info("Added Semi-Finished item: " + item.getName());
        }
    }

    @Test(priority = 8, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Manufacturing Items & Recipes Creation")
    @Description("Verify creating final manufacturing items and their recipes from Manufacturing.json.")
    public void createManufacturingItemsTestFromJson() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemDataPage = new ItemDataPage(guiDriver);

        List<ManufacturingItem> manufacturingItems = JsonReader.getManufacturingItems("Manufacturing.json");
        for (ManufacturingItem item : manufacturingItems) {
            itemDataPage.createManufacturingItemFromJson(item);
        }
    }

    @Test(priority = 9, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Warehouses & HR")
    @Story("Warehouse Types Creation")
    @Description("Verify creating warehouse types loaded from WarehouseTypes.json.")
    public void addWarehouseTypesTest() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToWarehouseTypePage();
        WarehouseTypePage typePage = new WarehouseTypePage(guiDriver);

        List<WarehouseType> warehouseTypes = JsonReader.getWarehouseTypes("WarehouseTypes.json");
        for (WarehouseType type : warehouseTypes) {
            typePage.addWarehouseType(type.getName(), type.getForeignName(), type.getCode())
                    .verifySuccessfullyMessage()
                    .cancel();
        }
    }

    @Test(priority = 10, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Warehouses & HR")
    @Story("Employee Groups Creation")
    @Description("Verify creating employee groups loaded from EmpGroups.json.")
    public void addEmployeeGroupsTest() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToAdminstrativePageEmpGroup();
        EmployeeGroup empGroupPage = new EmployeeGroup(guiDriver);

        List<EmpGroup> empGroups = JsonReader.getEmpGroups("EmpGroups.json");
        for (EmpGroup group : empGroups) {
            empGroupPage.addEmpGroup(group.getName(), group.getForeignName())
                    .verifySuccessfullyMessage()
                    .cancelAddEmpGroup();
        }
        LogsManager.info("✅ All Employee Groups from JSON were added successfully.");
    }

    @Test(priority = 11, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Warehouses & HR")
    @Story("Employees Creation")
    @Description("Verify adding employee records loaded from Employees.json.")
    public void addEmployeeTestFromJson() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToAdminstrativePageEmpData();

        EmployeeData employeePage = new EmployeeData(guiDriver);
        List<Employee> employees = JsonReader.getEmployees("Employees.json");
        for (Employee emp : employees) {
            employeePage.addNewEmployee(emp);
        }
    }

    @Test(priority = 12, description = "Create Multiple Warehouses from JSON Data", retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Warehouses & HR")
    @Story("Warehouses Creation")
    @Description("Verify creating multiple warehouses from Warehouses.json and validating success messages.")
    public void create_Warehouse() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage().goToWarehousePage();

        WarehousePage warehousePage = new WarehousePage(guiDriver);
        List<Warehouse> warehouses = JsonReader.getWarehouses("Warehouses.json");
        for (Warehouse wh : warehouses) {
            LogsManager.info("▶️ Starting to add warehouse: " + wh.getName());
            warehousePage.addWarehouse(wh)
                    .verifySuccessfullyMessage();
        }
    }

    @Test(priority = 13, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Warehouses & HR")
    @Story("Warehouse Transaction Types")
    @Description("Verify adding incoming and warehouse transaction types.")
    public void addIncomingType() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .goToWarehousePage();
        WarehousePage warehousePage = new WarehousePage(guiDriver);
        warehousePage.addTransactionTyps();
    }

    @Test(priority = 14, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Vendors")
    @Story("Vendor Groups & Vendors Creation")
    @Description("Verify creating vendor groups and adding vendor master data.")
    public void addvendorsTest() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .gotoVendorsPage();
        VendorsPage vendorsPage = new VendorsPage(guiDriver);
        vendorsPage.addVendorsGroups()
                .addVendorData();
    }

    @Test(priority = 15, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Finance Setup")
    @Story("Cash Box / Treasury Setup")
    @Description("Verify adding a new cash box (POS treasury) linked to account, branch, and currency.")
    public void addCashes() throws Exception {
        guiDriver.browser().refreshPage();
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .goToAccountPage()
                .addCashes();
    }

    @Test(priority = 16, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Finance Setup")
    @Story("Fiscal / Transaction Period Setup")
    @Description("Verify adding the system transaction period from 01/01/2026 to 12/31/2026.")
    public void addTransactionPeriod() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .addSystemPeriod("01/01/2026", "12/31/2026");
    }


      @Test(priority = 17, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Finance Setup")
    @Story("Adding Order Types")
    @Description("Adding Order Types")
    public void addingOrderTypes() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .addOrderTypes()
                .addOrderType();

    }

    @Test(priority = 18, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Finance Setup")
    @Story("Adding Tax")
    @Description("Adding Tax")
    public void addingTaxes() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage()
                .addVATTax();
    }



    @Test(priority = 19, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Item Update Units Validation")
    @Description("Verify that updating a semi-finished item shows the inserted units and Equivalent from General Unit values.")
    public void checkUpdateCaseInItems() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemDataPage = new ItemDataPage(guiDriver);
        itemDataPage.checkUpdateItems();
    }


    @Test(priority = 20, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Add New Payment Methods")
    @Description("Add New Payment Methods And Verify it added")
    public void addNewPaymentMethods() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToAddPaymentPage();
        PaymentMethod paymentMethod=new PaymentMethod(guiDriver);
        paymentMethod.addPaymentMethods();
    }

    @Test(priority = 21, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Add Product Type")
    @Description("Add New Product Types")
    public void add_Product_Type() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.gotoProductsPage();
       ProductPage productPage = new ProductPage(guiDriver);
       productPage.addProductTypes();
    }

    @Test(priority = 22, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Add Prices Classifications")
    @Description("Add New Payment Methods And Verify it added")
    public void add_Prices_Classifications() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToProductPrices();
        PricesClassifacion  pricesClassifacion = new PricesClassifacion(guiDriver);
        pricesClassifacion.addPricesClassifications();
    }

    @Test(priority = 23, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Add Product Group")
    @Description("Add New Product Group")
    public void add_Product_Group() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.gotoProductsPage();
        ProductPage productPage = new ProductPage(guiDriver);
        productPage.addProductGroup("وجبات كشرى","تسعيره عامه");
    }

    @Test(priority = 24, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Master Data - Items & Units")
    @Story("Add Product Units")
    @Description("Add New Product Units")
    public void add_Product_Units() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.gotoProductsPage();
        ProductPage productPage = new ProductPage(guiDriver);
        productPage.addProductsUnits();
    }



}