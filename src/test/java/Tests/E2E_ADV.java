package Tests;

import FERP.RetryAnalyzer;
import FERP.media.ScreenShotsManager;
import FERP.pages.*;
import FERP.pojos.*;
import FERP.utils.DatabaseHelper;
import FERP.utils.TestDataGenerator;
import FERP.utils.dataReader.JsonReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("FERP End-to-End Business Cycle")
public class E2E_ADV extends BaseTest {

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
    @Feature("Inventory & Warehouse Operations")
    @Story("Opening Balance")
    @Description("Verify creating an opening balance for raw and semi-finished items in the first branch.")
    public void addOpeningBalance() throws Exception {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehousePage = new WarehouseModulePage(guiDriver);
        warehousePage.goToOpenBalancePage();
        OpenBalance openBalancePage = new OpenBalance(guiDriver);
        openBalancePage.addOpenBalance()
                .openBalanceFirstBranch()
                .addItemsInOpenBalance(rawItems, semiFinishedItems)
                .validateOpenBalanceCreated();
    }

    @Test(priority = 18, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Opening Balance")
    @Description("Verify warehouse item quantities and costs report after creating Opening Balance.")
    public void validateWareHouseQuantityAndCostsItems1() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 19, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Purchasing Cycle")
    @Story("Purchase Request")
    @Description("Verify creating and validating a purchase request for raw and semi-finished items.")
    public void createPurchaseRequest() throws Exception {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehousePage = new WarehouseModulePage(guiDriver);
        warehousePage.goToPurchaseRequesPage()
                .createPurchaseRequest(rawItems, semiFinishedItems)
                .validateCreatedPurchaseRequest();
    }

    @Test(priority = 20, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Purchasing Cycle")
    @Story("Purchase Invoice")
    @Description("Verify creating a purchase invoice for raw and semi-finished items with failure screenshot capture.")
    public void addPurchaseInvoiceTest() throws InterruptedException {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);

        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage.goToPurchaseInvoicePage()
                .addPurchaseInvoice(rawItems, semiFinishedItems);
    }

    @Test(priority = 21, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Purchase Invoice")
    @Description("Verify warehouse item quantities and costs report after creating Purchase Invoice.")
    public void validateWareHouseQuantityAndCostsItems2() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 22, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory & Warehouse Operations")
    @Story("Goods Received Note")
    @Description("Verify adding a Goods Received document for raw and semi-finished items.")
    public void addGoodsReceivedPage() throws InterruptedException {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage.goToReceivedPage()
                .addGoodsReceived(rawItems, semiFinishedItems);
    }

    @Test(priority = 23, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Goods Received")
    @Description("Verify warehouse item quantities and costs report after Goods Received.")
    public void validateWareHouseQuantityAndCostsItems3() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 24, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory & Warehouse Operations")
    @Story("Goods Out Request")
    @Description("Verify creating a Goods Out Request for raw and semi-finished items.")
    public void addGoodsOutRequest() throws InterruptedException {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage.goToGoodsOutRequest()
                .createGoodsOutRequest(rawItems, semiFinishedItems);
    }

    @Test(priority = 25, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Goods Out Request")
    @Description("Verify warehouse item quantities and costs report after Goods Out Request.")
    public void validateWareHouseQuantityAndCostsItems4() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 26, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory & Warehouse Operations")
    @Story("Goods Out")
    @Description("Verify executing a Goods Out transaction for raw and semi-finished items.")
    public void addGoodsOut() throws InterruptedException {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage.goToGoodsOut()
                .createGoodsOut(rawItems, semiFinishedItems);
    }

    @Test(priority = 27, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Goods Out")
    @Description("Verify warehouse item quantities and costs report after Goods Out transaction.")
    public void validateWareHouseQuantityAndCostsItems5() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 28, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory & Warehouse Operations")
    @Story("Item Transfer Request")
    @Description("Verify creating an Item Transfer Request between warehouses.")
    public void addItemTransferRequest() throws InterruptedException {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage.goToItemsTransferRequest()
                .createItemTransferRequest(rawItems, semiFinishedItems);
    }

    @Test(priority = 29, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Item Transfer Request")
    @Description("Verify warehouse item quantities and costs report after Item Transfer Request.")
    public void validateWareHouseQuantityAndCostsItems6() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 30, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory & Warehouse Operations")
    @Story("Warehouse Transfer")
    @Description("Verify executing a Warehouse Transfer for raw and semi-finished items.")
    public void addWareHouseTransfer() throws InterruptedException {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage
                .goToWareHouseTransfer()
                .createWarehouseTransfer(rawItems, semiFinishedItems);
    }

    @Test(priority = 31, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Warehouse Transfer")
    @Description("Verify warehouse item quantities and costs report after Warehouse Transfer.")
    public void validateWareHouseQuantityAndCostsItems7() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 32, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory & Warehouse Operations")
    @Story("Warehouse Receipt")
    @Description("Verify creating a Warehouse Receipt to receive transferred items.")
    public void addWareHouseReceipt() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage
                .goToWareHouseReceipt()
                .createWareHouseReceipt();
    }

    @Test(priority = 33, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Warehouse Receipt")
    @Description("Verify warehouse item quantities and costs report after Warehouse Receipt.")
    public void validateWareHouseQuantityAndCostsItems8() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 34, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Manufacturing")
    @Story("Manufacturing Order")
    @Description("Verify creating a Manufacturing Order to produce finished items.")
    public void createManufacturingOrder() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage
                .goToManufacturingOrder()
                .createManufacturingOrder();
    }

    @Test(priority = 35, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Manufacturing Order")
    @Description("Verify warehouse item quantities and costs report after Manufacturing Order.")
    public void validateWareHouseQuantityAndCostsItems9() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 36, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory & Warehouse Operations")
    @Story("Stock Adjustment")
    @Description("Verify creating a Stock Adjustment for main warehouse items (P-1, R-1, A-1, SF-1).")
    public void createStockAdjustment() throws InterruptedException {
        String[] itemNames = {"مكرونة", "رز", "عدس", "نصف مصنع كشرى"};
        String[] itemCodes = {"P-1", "R-1", "A-1", "SF-1"};
        String[] unitCodes = {"KG", "KG", "KG", "KG"};
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage
                .goStockAdjustment()
                .createMainWarehouseStockAdjustment(itemNames, itemCodes, unitCodes);
    }

    @Test(priority = 37, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Stock Adjustment")
    @Description("Verify warehouse item quantities and costs report after Stock Adjustment.")
    public void validateWareHouseQuantityAndCostsItems10() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }

    @Test(priority = 38, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Purchasing Cycle")
    @Story("Purchase Return")
    @Description("Verify creating a Purchase Return transaction.")
    public void createPurchaseReturn() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage
                .goToPurchaseReturn()
                .createPurchaseReturn();
    }

    @Test(priority = 39, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Inventory Reports & Validation")
    @Story("Stock & Cost Validation - After Purchase Return")
    @Description("Verify final warehouse item quantities and costs report after Purchase Return.")
    public void validateWareHouseQuantityAndCostsItems11() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToReportsModule();
        ReportsModule reportsModule = new ReportsModule(guiDriver);
        reportsModule.goToItemQuatityReports()
                .showItemQuatityReport()
                .verifyWarehouseReportCostsAndQuantities();
    }
}