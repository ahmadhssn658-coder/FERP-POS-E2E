package Tests;

import FERP.RetryAnalyzer;
import FERP.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("FERP End-to-End Business Cycle")
public class T04_ManufacturingAndReturnsTests extends BaseTest {

    @Test(priority = 1, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 2, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 4, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 5, retryAnalyzer = RetryAnalyzer.class)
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

    @Test(priority = 6, retryAnalyzer = RetryAnalyzer.class)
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