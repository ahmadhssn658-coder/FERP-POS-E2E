package FERP.pages;

import FERP.driver.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class WarehouseModulePage {
    private final GUIDriver driver;
    public WarehouseModulePage(GUIDriver driver) {
        this.driver=driver;
    }
    //Locator


    //Purchase Section
    private final By purchase=By.xpath("(//span[contains(text(), 'Purchases')]/parent::a)[2]");
    private final By openingBalanceLink = By.cssSelector("a[href='/#!/OpenStock']");
    private final By purchaseRequestLink = By.cssSelector("a[href='/#!/ManageAddingPurchaseRequest']");
    private final By purchaseInvoiceLink = By.cssSelector("a[href='/#!/ManageAddingPurchaseInvoice']");
    private final By goodsReceivedLink = By.cssSelector("a[href='/#!/ManageAddingIncoming']");


    // Stock Movement Section
    private final By stockMovement = By.xpath("//span[normalize-space()='Stock Movements']");
    private final By goodsOutRequest = By.xpath("//a[@href='/#!/ManageAddingGoodsOutRequest']");
    private final By goodsOut = By.xpath("//a[@href='/#!/ManageAddingOutgoing']/i");
    private final By itmesTransferRequest = By.xpath("//a[@href='/#!/ManageAddingItemTransferRequest']");
    private final By warehouseTransfer = By.xpath("//a[@href='/#!/ManageAddingTransfer']");
    private final By warehouseReceipt = By.xpath("//a[@href='/#!/ManageAddingReceivingTransfer']");

    //Manufacturing

    private final By manufacturing = By.xpath("//span[contains(@class, 'title') and contains(@class, 'subMenu-span2') and normalize-space()='Manufacturing']");
    private final By productOperatingOrder = By.xpath("//a[@href='/#!/ManageAddingProductOperatingOrder']");
    private final By manufacturingOrder = By.xpath("//a[@href='/#!/ManageAddingIncomingComposite']");

    //Inventory And Settlement
    private final By inventoryAndSettlement = By.xpath("//span[contains(@class, 'title') and contains(@class, 'subMenu-span2') and normalize-space()='Inventory And Settlement']");
    private final By stockAdjustment = By.xpath("//a[@href='/#!/ManageAddingStockAdjustment']");


    // Return And Transfer

    private final By returnAndTransfer= By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Returns And Transfer']");
    private final By purchaseReturn= By.xpath("//a[.//span[contains(@class, 'subMenu-span3') and contains(normalize-space(), 'Purchase Returns')]]/i");
    private final By incomingReturn= By.xpath("//span[contains(@class, 'subMenu-span3') and contains(normalize-space(), 'Incoming Return')]");
    private final By salesQuantitiesTransfer= By.xpath("//span[contains(@class, 'subMenu-span3') and contains(normalize-space(), 'Sales Quantities Transfer')]");



    // Actions

    @Step("Go To Open Balance Page")
    public OpenBalance goToOpenBalancePage()
    {
        driver.element().clickElement(purchase);
        driver.element().clickElement(openingBalanceLink);
        return new OpenBalance(driver);
    }
    @Step("Go To Purchase Request Page")
    public PurchaseRequesPage  goToPurchaseRequesPage(){
        driver.element().clickElement(purchase);
        driver.element().clickElement(purchaseRequestLink);
        return new PurchaseRequesPage(driver);
    }
    @Step("Go To Purchase Invoice Page")
    public PurchaseInvoicePage goToPurchaseInvoicePage(){
        driver.element().clickElement(purchase);
        driver.element().clickElement(purchaseInvoiceLink);
        return new PurchaseInvoicePage(driver);
    }
    @Step("Go To Goods Received Page")
    public GoodsReceivedPage goToReceivedPage(){
        driver.element().clickElement(purchase);
        driver.element().clickElement(goodsReceivedLink);
        return new GoodsReceivedPage(driver);
    }

    @Step("Go To Goods Out Request")
    public GoodsOutRequest goToGoodsOutRequest(){

        driver.element().clickElement(stockMovement);
        driver.element().clickElement(goodsOutRequest);

        return new GoodsOutRequest(driver);
    }
    @Step("Go To Goods Out Page")
    public GoodsOut goToGoodsOut(){
        driver.element().clickElement(stockMovement);
        driver.element().clickElement(goodsOut);

        return new GoodsOut(driver);
    }

    @Step("Go To Items Transfer Request")
    public ItemsTransferRequest goToItemsTransferRequest(){
        driver.element().clickElement(stockMovement);
        driver.element().clickElement(itmesTransferRequest);

        return new ItemsTransferRequest(driver);
    }
       @Step("Go To WareHouse Transfer")
    public WarehouseTransfer goToWareHouseTransfer(){
        driver.element().clickElement(stockMovement);
        driver.element().clickElement(warehouseTransfer);

        return new WarehouseTransfer(driver);
    }

    @Step("Go To WareHouse Receipt")
    public WareHouseReceipt goToWareHouseReceipt(){
        driver.element().clickElement(stockMovement);
        driver.element().clickElement(warehouseReceipt);
        return new WareHouseReceipt(driver);
    }
    @Step("Go To Manufacturing Order")
    public ManufacturingOrder goToManufacturingOrder(){
        driver.element().clickElement(manufacturing);
        driver.element().clickElement(manufacturingOrder);

        return new ManufacturingOrder(driver);
    }
      @Step("Go To Stock Adjustment")
    public StockAdjustment goStockAdjustment(){
        driver.element().clickElement(inventoryAndSettlement);
        driver.element().clickElement(stockAdjustment);

        return new StockAdjustment(driver);
    }

    @Step("Go To Purchase Return")
    public PurchaseReturn goToPurchaseReturn(){
        driver.element().clickElement(returnAndTransfer);
        driver.element().clickElement(purchaseReturn);

        return new PurchaseReturn(driver);
    }


}
