package Tests;

import FERP.RetryAnalyzer;
import FERP.pages.*;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import java.util.List;

@Epic("FERP End-to-End Business Cycle")
public class T02_OpeningAndPurchasingTests extends BaseTest {

    @Test(priority = 1, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 2, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 4, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Purchasing Cycle")
    @Story("Purchase Invoice")
    @Description("Verify creating a purchase invoice for raw and semi-finished items.")
    public void addPurchaseInvoiceTest() throws InterruptedException {
        List<RawItem> rawItems = JsonReader.readList("src/test/resources/test-data/RawItems.json", RawItem.class);
        List<SemiFinishedItem> semiFinishedItems = JsonReader.readList("src/test/resources/test-data/SemiFinished.json", SemiFinishedItem.class);
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToWarehousePage();
        WarehouseModulePage warehouseModulePage = new WarehouseModulePage(guiDriver);
        warehouseModulePage.goToPurchaseInvoicePage()
                .addPurchaseInvoice(rawItems, semiFinishedItems);
    }

    @Test(priority = 5, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 6, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 7, retryAnalyzer = RetryAnalyzer.class)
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
}