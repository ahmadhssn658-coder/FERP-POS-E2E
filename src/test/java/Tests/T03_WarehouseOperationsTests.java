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
public class T03_WarehouseOperationsTests extends BaseTest {

    @Test(priority = 1, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 2, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 4, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 5, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 6, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 7, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 8, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 9, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 10, retryAnalyzer = RetryAnalyzer.class)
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
}