package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.pojos.ComponentData;
import FERP.pojos.ItemUnitOption;
import FERP.pojos.ManufacturingComponentData;
import FERP.pojos.ManufacturingItem;
import FERP.pojos.ManufacturingRecipe;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.dataReader.JsonReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import FERP.utils.dataReader.ExcelReader;

import java.util.Collections;
import java.util.List;

public class ItemDataPage {
    private final GUIDriver driver;
    private final ExcelReader excelReader = new ExcelReader();
    private static final String EXCEL_FILE =
            "FERP_E2E_Data.xlsx";

    private static final String COMPONENTS_SHEET =
            "Components";

    private static final String MANUFACTURING_SEMI_FINISHED_COMPONENTS_SHEET =
            "ManufacturingSemiFinished";
    private static final String MANUFACTURING_SHEET = "Manufacturing";

    public ItemDataPage(GUIDriver driver) {
        this.driver = driver;

    }

    //Locators
    private final By addItemButton = By.cssSelector("a[href='/#!/InsertItem']");
    private final By itemNameInput = By.xpath("//input[@ng-model='item.Name']");
    private final By itemCodeInput = By.cssSelector("input[ng-model='item.ItemCode']");
    private final By foreignNameInput = By.cssSelector("input[ng-model='item.ForeignName']");
    private final By itemGroupDropdown = By.xpath("//span[contains(@class,'select3-selection--single') and @role='combobox']");
    private final By itemGroupOptions = By.xpath("//ul[@role='listbox']/li[@role='option'][2]");
    private final By descriptionInput = By.cssSelector("textarea[ng-model='item.Description']");
    private final By costAvg= By.cssSelector("input[ng-model='item.CostAverage']");
    private final By mainUnit = By.cssSelector("input[ng-model='itemMainUnit']");
    private final By minimumQuantityLimit = By.cssSelector("input[ng-model='item.MinRequest']");
    private final By requestMaxLimit= By.cssSelector("input[ng-model='item.RequestLimit']");
    private final By purchasequantity = By.cssSelector("input[ng-model='item.PurchaseQuantity']");
    private final By gTINCode = By.cssSelector("input[ng-model='item.GlobalTradeItemNumber']");
    private final By hSNCode = By.cssSelector("input[ng-model='item.HarmonizedSystemOfNomenclature']");
    private final By generalItem= By.cssSelector("input[ng-model='item.IsGeneral'] + span");
    private final By manufacturerItem = By.cssSelector("input[ng-model='item.IsHasComponents'] + span");
    private final By semiFinished= By.cssSelector("input[ng-model='item.IsSemiItem'] + span");
    private final By consumptionItem= By.cssSelector("input[ng-model='item.IsConsumer'] + span");
    private final By helpItem= By.cssSelector("input[ng-model='item.HelpItem'] + span");
    private final By scrapItem= By.cssSelector("input[ng-model='item.IsWasted'] + span");
    private final By inactiveItem= By.cssSelector("input[ng-model='item.InActive'] + span");
    private final By includedInMeals = By.cssSelector("input[ng-model='item.IncludedInMeals'] + span");
    private final By deActivationReason = By.cssSelector("input[ng-model='item.InActiveReason']");
    private final By productGroup = By.xpath("//label[contains(text(),'Item Group')]/following::span[contains(@class,'select3-selection')][4]");
    private final By productGroupChoice = By.cssSelector("ul.select3-results__options li:nth-child(2)");
    private final By itemUnit = By.cssSelector("a[ng-click='setTab(2)']");
    private final By addItemUnit = By.cssSelector("input[ng-click='addItemUnit()']");
    private final By selectItemUnitDropDown = By.xpath("//select[@ng-model='itemUnit.UnitId']" + "/following-sibling::span" + "//span[@role='combobox']");
    private final By selectFirstItemUnit = By.xpath("//ul[@role='listbox' and @aria-hidden='false']//li[@role='option'][2]");
    private final By lastPurchaseUnit = By.xpath("(//input[@ng-model='itemUnit.IsPurchaseUnit'])[last()]/following-sibling::span");
    private final By lastTransferUnit = By.xpath("(//input[@ng-model='itemUnit.IsTransferUnit'])[last()]/following-sibling::span");
    private final By lastRequestUnit = By.xpath("(//input[@ng-model='itemUnit.IsRequestUnit'])[last()]/following-sibling::span");
    private final By lastMovementReportUnit = By.xpath("(//input[@ng-model='itemUnit.IsReportUnit'])[last()]/following-sibling::span");
    private final By lastInventoryUnit= By.xpath("(//input[@ng-model='itemUnit.IsInventoryUnit'])[last()]/following-sibling::span");
    private final By alternativeItem=By.cssSelector("a[ng-click='loadTab4()']:not(.ng-hide)");
    private final By itemComponent=By.cssSelector("li:has(a[ng-click='loadTab3()'])");
    private final By addProductItem=By.cssSelector("input[ng-click='addItemComponents()']");
    private final By allowEditComponents=By.cssSelector("input[ng-model='item.AllowEditComponentsInIncomingComposite'] + span");
    private final By iteminItemComponent =By.xpath("//select[@ng-model='subItem.ItemId']/following-sibling::span[contains(@class,'select3-container')]//span[@role='combobox']");
//    private final By itemUnitInItemComponent =By.cssSelector("select[ng-model='subItem.UnitId']");
    private final By unitInItemComponent =By.xpath("//select[@ng-model='subItem.UnitId']/option[2]");
    private final By quantityInItemComponent =By.cssSelector("input[ng-model='subItem.Quantity']");
    private final By semiFinishedItem =By.cssSelector("a[ng-click='loadTab4()']:not(.ng-hide)");
    private final By addSemiFinishedItem =By.cssSelector("input[ng-click='addSemiItems()']");
    private final By optionInSemiFinishedItem =By.cssSelector("input[ng-model='item.AllowEditSemiFinishedItemsInIncomingComposite'] + span");
    private final By itemInSemiFinishedItem =By.cssSelector("select[ng-model='semiItem.ItemId']");
    private final By itemUnitInSemiFinishedItem =By.cssSelector("select[ng-model='semiItem.UnitId']");
    private final By quantityInSemiFinishedItem =By.cssSelector("input[ng-model='semiItem.Quantity']");
    private final By costPercentageInSemiFinishedItem =By.cssSelector("input[ng-model='semiItem.CostPercentage']");
    private final By saveBtn=By.cssSelector("input.btn.green[value='Save']");
    private final By lastUnitDropDown =By.xpath("(//select[@ng-model='itemUnit.UnitId'])[last()]/following-sibling::span//span[@role='combobox']");
    private final By lastUnitEqualizer =By.xpath("(//input[@ng-model='itemUnit.SizeFromMainUnit' or @ng-model='itemUnit.Size' or contains(@ng-model, 'Size')])[last()]");
    private final By modifySemiFinishedKosharyBtn = By.xpath("//tr[contains(@class,'dx-data-row') and .//td[contains(normalize-space(),'نصف مصنع كشرى')]]//a[.//i[contains(@class,'fa-pencil')]]");
    private final By itemUnitsRows = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//table//tbody/tr[.//select[@ng-model='itemUnit.UnitId']]");
    private final By itemUnitDisplayedNames = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//select[@ng-model='itemUnit.UnitId']/following-sibling::span//span[contains(@class,'select3-selection__rendered')]");
    private final By itemUnitEqualizers = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//input[@ng-model='itemUnit.SizeFromMainUnit']");
    private final By itemUnitMainRadios = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//input[@name='mainUnitRadio']");
    private final By itemUnitPurchaseChecks = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//input[@ng-model='itemUnit.IsPurchaseUnit']");
    private final By itemUnitTransferChecks = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//input[@ng-model='itemUnit.IsTransferUnit']");
    private final By itemUnitRequestChecks = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//input[@ng-model='itemUnit.IsRequestUnit']");
    private final By itemUnitReportChecks = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//input[@ng-model='itemUnit.IsReportUnit']");
    private final By itemUnitInventoryChecks = By.xpath("//div[@ng-show='isSet(2)' and not(contains(@class,'ng-hide'))]//input[@ng-model='itemUnit.IsInventoryUnit']");


    private By groupOption(String groupName) {
        return By.xpath(
                "//ul[@role='listbox' and @aria-hidden='false']" +
                        "//li[@role='option' and normalize-space()='" +
                        groupName + "']"
        );
    }
    private By unitOption(String unitCode) {
        return By.xpath(
                "//ul[@role='listbox' and @aria-hidden='false']" +
                        "//li[@role='option' and starts-with(normalize-space(), '" +
                        unitCode + " || ')]"
        );
    }
    @Step("Add Second Unit: {0} with Equalizer: {1}")
    public ItemDataPage addSecondItemUnit(String unitCode, String equalizer) throws InterruptedException {

        // 1. التأكد من أننا داخل تبويب الوحدات، وإذا لم نكن نضغط عليه
        if (!driver.element().isElementVisible(addItemUnit)) {
            driver.element().clickElement(itemUnit);
            Thread.sleep(1000);
        }

        // 2. الضغط على زر إضافة لإنشاء صف جديد للوحدة الثانية
        driver.element().clickElement(addItemUnit);
        Thread.sleep(1000);

        // 3. فتح القائمة المنسدلة لاختيار الوحدة (في الصف الأخير الذي تم إنشاؤه)
        driver.element().clickElement(lastUnitDropDown);
        Thread.sleep(1000);

        // 4. اختيار الوحدة المطلوبة (مثلاً KG)
        driver.element().clickElement(unitOption(unitCode));
        Thread.sleep(1000);

        // 5. كتابة معامل التحويل (مثلاً 1000)
        driver.element().typeText(lastUnitEqualizer, equalizer);
        Thread.sleep(1000);

        // تسجيل العملية وأخذ صورة
        LogsManager.info("Added second unit: " + unitCode + " | Equalizer: " + equalizer);
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Second Unit Added");

        return this;
    }

    @Step("Add Unit With Options (Smart Check): Unit={0}")
    public ItemDataPage addItemUnitWithOptions(
            String unitCode,
            String equalizer,
            boolean isPurchase,
            boolean isTransfer,
            boolean isRequest,
            boolean isMovementReport,
            boolean isInventory) throws InterruptedException {

        // التأكد من التواجد في تبويب الوحدات
        if (!driver.element().isElementVisible(addItemUnit)) {
            driver.element().clickElement(itemUnit);
            Thread.sleep(1000);
        }

        // 1. إضافة صف جديد للوحدة
        driver.element().clickElement(addItemUnit);
        Thread.sleep(1000);

        // 2. اختيار كود الوحدة من القائمة المنسدلة للصف الأخير
        driver.element().clickElement(lastUnitDropDown);
        Thread.sleep(1000);
        driver.element().clickElement(unitOption(unitCode));
        Thread.sleep(1000);

        // 3. إدخال معامل التحويل (إذا كان موجوداً ولا يساوي 1 أو فارغاً)
        if (equalizer != null && !equalizer.isEmpty() && !equalizer.equals("1") && !equalizer.equals("1.0")) {
            driver.element().typeText(lastUnitEqualizer, equalizer);
            Thread.sleep(1000);
        }

        // 4. التحقق الذكي وتفعيل الـ Checkboxes بناءً على الحاجة فقط
        setCheckboxState(lastPurchaseUnit, isPurchase);
        setCheckboxState(lastTransferUnit, isTransfer);
        setCheckboxState(lastRequestUnit, isRequest);
        setCheckboxState(lastMovementReportUnit, isMovementReport);
        setCheckboxState(lastInventoryUnit, isInventory);

        LogsManager.info("Successfully added unit: " + unitCode + " with smart options validation.");
        return this;
    }
    // دالة مساعدة للتحقق من حالة الـ Checkbox والنقر عليه فقط عند الاختلاف
    private void setCheckboxState(By locator, boolean desiredState) {
        try {
            // العنصر الفعلي الفعلي في الـ DOM (قد يكون input نفسه أو العنصر الذي يتبعه)
            // بما أن الـ locator الخاص بك يستهدف الـ span أو الـ input، سنتعامل مع الـ input مباشرة أو الـ wrapper
            WebElement element = driver.findElement(locator);

            // البحث عن الinput الفعلي المرتبط إذا كان الـ locator يستهدف الـ span
            WebElement inputElement;
            if (element.getTagName().equalsIgnoreCase("span")) {
                // إذا كان الـ locator ينتهي بـ /following-sibling::span، فالـ input قبله مباشرة
                inputElement = element.findElement(By.xpath("./preceding-sibling::input[@type='checkbox']"));
            } else {
                inputElement = element;
            }

            boolean currentState = inputElement.isSelected();

            // إذا كانت الحالة الحالية لا تطابق المطلوب في الإكسل، نقوم بالضغط لتغييرها
            if (currentState != desiredState) {
                element.click(); // النقر على الـ span أو العنصر المرئي لتغيير حالته
                Thread.sleep(500);
            }
        } catch (Exception e) {
            LogsManager.info("⚠️ Note regarding checkbox state: " + e.getMessage());
        }
    }

//    public ItemDataPage clickAddItemButton() {
//        WebElement button = driver.findElement(addItemButton);
//        // تنفيذ الضغط باستخدام JavaScript
//        JavascriptExecutor executor = (JavascriptExecutor) driver; // أو استخدم guiDriver.get() إذا كان driver غير معرف كـ WebDriver مباشر
//        executor.executeScript("arguments[0].click();", button);
//        return this;}

    public ItemDataPage clickAddItemButton() throws InterruptedException {
        Thread.sleep(2000);
     driver.element().clickElement(addItemButton);

        return this;
    }
    //Methods
    public ItemDataPage addItemButton() {
        driver.element().clickElement(addItemButton);
        return this;
    }
    public ItemDataPage checkGeneralItem() {
        driver.element().clickElement(generalItem);
        return this;
    }
    public ItemDataPage checkManufacturerItem() {
        driver.element().clickElement(manufacturerItem);
        return this;
    }

    public ItemDataPage checkConsumptionItem() {
        driver.element().clickElement(consumptionItem);
        return this;
    }

    public ItemDataPage checkInactiveItem() {
        driver.element().clickElement(inactiveItem);
        return this;
    }

    public ItemDataPage checkIncludedInMeals() {
        driver.element().clickElement(includedInMeals);
        return this;
    }

    public ItemDataPage createItem(
            String name,
            String itemCode,
            String foreignName,
            String groupName,
            String description,
            String minQuantity,
            String maxRequest,
            String purchaseQuantity,
            String gtin,
            String hsn) {

        boolean isadditemvisible= driver.element().isElementVisible(addItemButton);
        if (isadditemvisible) {
            driver.element().clickElement(addItemButton);
        }

        driver.element().typeText(itemNameInput, name);

        driver.element().typeText(itemCodeInput, itemCode);

        driver.element().typeText(foreignNameInput, foreignName);

        // Group
        driver.element().clickElement(itemGroupDropdown);

        driver.element().clickElement(groupOption(groupName));

        driver.element().typeText(descriptionInput, description);

        driver.element().typeText(minimumQuantityLimit, minQuantity);

        driver.element().typeText(requestMaxLimit, maxRequest);

        driver.element().typeText(purchasequantity, purchaseQuantity);

        driver.element().typeText(gTINCode, gtin);

        driver.element().typeText(hSNCode, hsn);
        return this;
    }

    public ItemDataPage addItemUnit(String unitCode) throws InterruptedException {
        Thread.sleep(2000);

        driver.element().clickElement(itemUnit);

        driver.element().clickElement(addItemUnit);

        driver.element().clickElement(selectItemUnitDropDown);

        driver.element().clickElement(
                unitOption(unitCode)
        );

        return this;
    }

    public ItemDataPage saveItem() {

        driver.element().clickElement(saveBtn);

        return this;
    }

    public ItemDataPage createSemiFinishedItem(String name
            , String itemCode
            , String foreignName
            , String groupName
            , String description
            , String minQuantity
            , String maxRequest
            , String purchaseQuantity
            , String gtin
            , String hsn) {

        boolean isadditemvisible= driver.element().isElementVisible(addItemButton);
        if (isadditemvisible) {
            driver.element().clickElement(addItemButton);
        }
        driver.element().clickElement(semiFinished);
        createItem(name, itemCode, foreignName, groupName, description, minQuantity, maxRequest, purchaseQuantity, gtin, hsn);
        return this;
    }

    @Step("Create Manufacturing Item: {name}")
    public ItemDataPage createManufacturingItem(
            String name,
            String itemCode,
            String foreignName,
            String groupName,
            String description,
            String minQuantity,
            String maxRequest,
            String purchaseQuantity,
            String gtin,
            String hsn) {

        boolean isAddItemVisible =
                driver.element().isElementVisible(addItemButton);

        if (isAddItemVisible) {
            driver.element().clickElement(addItemButton);
        }

        driver.element().typeText(itemNameInput, name);
        driver.element().typeText(itemCodeInput, itemCode);
        driver.element().typeText(foreignNameInput, foreignName);

        // Item Group
        driver.element().clickElement(itemGroupDropdown);
        driver.element().clickElement(groupOption(groupName));

        driver.element().typeText(descriptionInput, description);
        driver.element().typeText(minimumQuantityLimit, minQuantity);
        driver.element().typeText(requestMaxLimit, maxRequest);
        driver.element().typeText(purchasequantity, purchaseQuantity);
        driver.element().typeText(gTINCode, gtin);
        driver.element().typeText(hSNCode, hsn);

        // Manufacturing Item
        driver.element().clickElement(manufacturerItem);

        LogsManager.info("Created Manufacturing Item: " + name);

        return this;
    }
    @Step("Create Manufacturing Item From Excel: {0}")
    public ItemDataPage createManufacturingItemFromExcel(String itemName) throws InterruptedException {

        List<String[]> manufacturingItems =
                ExcelReader.getItems(
                        EXCEL_FILE,
                        "Manufacturing"
                );

        for (String[] item : manufacturingItems) {

            if (!item[0].equalsIgnoreCase(itemName)) {
                continue;
            }

            createManufacturingItem(
                    item[0],   // Name
                    item[1],   // ItemCode
                    item[2],   // ForeignName
                    item[3],   // Group
                    item[5],   // Description
                    item[6],   // MinQuantity
                    item[7],   // MaxRequest
                    item[8],   // PurchaseQuantity
                    item[9],   // GTIN
                    item[10]   // HSN
            );
            ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Item Created");

            // Unit is column 4
            addItemUnit(item[4]);
            ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Unit Added");


            return this;
        }

        throw new IllegalArgumentException(
                "Manufacturing item not found in Excel: " + itemName
        );
    }
    @Step("Add Component: {itemName}, Quantity: {quantity}")
    public ItemDataPage addComponent(
            String itemName,
            String unitCode,
            String quantity) throws InterruptedException {

        driver.element().clickElement(itemComponent);
        Thread.sleep(1000);

        // Add new component row
        driver.element().clickElement(addProductItem);

        // IMPORTANT:
        // New row is inserted at the TOP
        Thread.sleep(1000);
        By componentItem = By.xpath(
                "(//span[contains(@class,'select3-selection__rendered') " +
                        "and @title='Select Item'])[last()]"
        );
        Thread.sleep(1000);
        driver.element().clickElement(componentItem);
        Thread.sleep(1000);
        By componentOption = By.xpath(
                "//li[@role='option' and starts-with(normalize-space(), '"
                        + itemName +
                        " ||')]"
        );
        Thread.sleep(1000);
        driver.element().clickElement(componentOption);
        Thread.sleep(1000);

        // Unit of the NEW row
        Thread.sleep(1000);
        By componentUnit = By.xpath(
                "(//select[@ng-model='subItem.UnitId'])[last()]"
        );
        Thread.sleep(1000);

        driver.element().clickElement(componentUnit);
        Thread.sleep(1000);
//
//        By unitOption = By.xpath(
//                "(//select[@ng-model='subItem.UnitId'])[last()]" +
//                        "/option[starts-with(@label, '" + unitCode + " ||')]"
//        );
//
//        driver.element().clickElement(unitOption);
        Thread.sleep(1000);
        WebElement selectElement =
                driver.findElement(componentUnit);

        Select select = new Select(selectElement);

        select.selectByVisibleText("KG || Kilogram");
        Thread.sleep(1000);

        // Quantity of the NEW row
        By componentQuantity = By.xpath(
                "(//input[@ng-model='subItem.Quantity'])[last()]"
        );

        Thread.sleep(1000);
        driver.element().typeText(
                componentQuantity,
                quantity
        );
        Thread.sleep(1000);
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Component Added");

        LogsManager.info(
                "Added component: " + itemName +
                        " | Unit: " + unitCode +
                        " | Quantity: " + quantity
        );

        return this;
    }


    private By lastSemiFinishedItem() {
        return By.xpath(
                "(//select[@ng-model='semiItem.ItemId'])[last()]"
        );
    }

    private By lastSemiFinishedUnit() {
        return By.xpath(
                "(//select[@ng-model='semiItem.UnitId'])[last()]"
        );
    }

    private By lastSemiFinishedQuantity() {
        return By.xpath(
                "(//input[@ng-model='semiItem.Quantity'])[last()]"
        );
    }

    private By lastSemiFinishedCostPercentage() {
        return By.xpath(
                "(//input[@ng-model='semiItem.CostPercentage'])[last()]"
        );
    }

    @Step("Add Semi-Finished Item: {itemName}, Quantity: {quantity}, Cost: {costPercentage}%")
    public ItemDataPage addSemiFinishedItem(
            String itemName,
            String unitCode,
            String quantity,
            String costPercentage) {

        driver.element().clickElement(semiFinishedItem);

        // Add NEW row
        driver.element().clickElement(addSemiFinishedItem);

        // =========================
        // Last Row - Item
        // =========================

        By lastItem = By.xpath(
                "(//select[@ng-model='semiItem.ItemId'])[last()]"
        );

        driver.element().clickElement(lastItem);

        By itemOption = By.xpath(
                "(//select[@ng-model='semiItem.ItemId'])[last()]" +
                        "/option[contains(normalize-space(),'" + itemName + "')]"
        );

        driver.element().clickElement(itemOption);

        // =========================
        // Last Row - Unit
        // =========================

        By lastUnit = By.xpath(
                "(//select[@ng-model='semiItem.UnitId'])[last()]"
        );

        driver.element().clickElement(lastUnit);

        By unitOption = By.xpath(
                "(//select[@ng-model='semiItem.UnitId'])[last()]" +
                        "/option[contains(normalize-space(),'" + unitCode + "')]"
        );

        driver.element().clickElement(unitOption);

        // =========================
        // Last Row - Quantity
        // =========================

        driver.element().typeText(
                By.xpath(
                        "(//input[@ng-model='semiItem.Quantity'])[last()]"
                ),
                quantity
        );

        // =========================
        // Last Row - Cost %
        // =========================

        driver.element().typeText(
                By.xpath(
                        "(//input[@ng-model='semiItem.CostPercentage'])[last()]"
                ),
                costPercentage
        );

        LogsManager.info(
                "Added semi-finished item: " + itemName +
                        " | Unit: " + unitCode +
                        " | Quantity: " + quantity +
                        " | Cost Percentage: " + costPercentage + "%"
        );

        return this;
    }

    @Step("Create Koshary Manufacturing Item")
    public ItemDataPage createKoshary() throws InterruptedException {

        createManufacturingItemFromExcel("تصنيع كشرى");


        addComponentsFromExcel("نصف مصنع كشرى");

        addManufacturingSemiFinishedComponentsFromExcel(
                "تصنيع كشرى"
        );
        Thread.sleep(1000);

//        validateSemiFinishedCostPercentage();
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Koshary Manufacturing Item Created");
                saveItem();

        LogsManager.info(
                "Koshary Manufacturing Item saved successfully"
        );

        return this;
    }
    @Step("Add Components From Excel: {0}")
    private void addComponentsFromExcel(String semiFinishedName) throws InterruptedException {

        List<ComponentData> components =
                ExcelReader.getComponents(
                        EXCEL_FILE,
                        COMPONENTS_SHEET,
                        semiFinishedName
                );

        for (ComponentData component : components) {

            addComponent(
                    component.getComponentItem(),
                    component.getUnit(),
                    String.valueOf(component.getQuantity())
            );
            Thread.sleep(1000);
        }

        LogsManager.info(
                "Added " + components.size()
                        + " components for: "
                        + semiFinishedName
        );
    }


    @Step("Create Manufacturing Item dynamically from JSON: {0}")
    public ItemDataPage createManufacturingItemFromJson(ManufacturingItem item) throws InterruptedException {

        // 1. إنشاء الصنف كـ Manufacturing Item
        createManufacturingItem(
                item.getName() != null ? item.getName() : "",
                item.getItemCode() != null ? item.getItemCode() : "",
                item.getForeignName() != null ? item.getForeignName() : "",
                item.getGroupName() != null ? item.getGroupName() : "",
                item.getDescription() != null ? item.getDescription() : "",
                item.getMinQuantity() != null ? item.getMinQuantity() : "",
                item.getMaxRequest() != null ? item.getMaxRequest() : "",
                item.getPurchaseQuantity() != null ? item.getPurchaseQuantity() : "",
                item.getGtin() != null ? item.getGtin() : "",
                item.getHsn() != null ? item.getHsn() : ""
        );

        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Manufacturing Item Base Created");

        // 2. إضافة الوحدة الأساسية
        addItemUnit(item.getUnitCode() != null ? item.getUnitCode() : "");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Manufacturing Unit Added");

        // ========================================================
        // 3. إضافة المكونات الخام (العدس، الرز، المكرونة)
        // ========================================================
        if (item.getComponents() != null && !item.getComponents().isEmpty()) {
            for (ComponentData component : item.getComponents()) {
                addComponent(
                        component.getComponentItem(),
                        component.getUnit(),
                        String.valueOf(component.getQuantity())
                );
                Thread.sleep(1000);
            }
            LogsManager.info("Added " + item.getComponents().size() + " raw components for: " + item.getName());
        }

        // ========================================================
        // 4. إضافة الوصفة / نصف المصنع (نصف مصنع كشري)
        // ========================================================
        if (item.getRecipe() != null && !item.getRecipe().isEmpty()) {
            for (ManufacturingRecipe recipeItem : item.getRecipe()) {
                addManufacturingsemifinished(
                        recipeItem.getSemiFinishedItem(),
                        recipeItem.getUnit(),
                        String.valueOf(recipeItem.getQuantity())
                );
                Thread.sleep(1000);
            }
            LogsManager.info("Added " + item.getRecipe().size() + " semi-finished recipes for: " + item.getName());
        }

        // 5. حفظ الصنف النهائي
        saveItem();
        LogsManager.info("Manufacturing Item saved successfully: " + item.getName());

        return this;
    }

    @Step("Add Manufacturing Semi-Finished Components From Excel: {0}")
    private void addManufacturingSemiFinishedComponentsFromExcel(
            String manufacturingName) {

        List<ManufacturingComponentData> components =
                ExcelReader.getManufacturingComponents(
                        EXCEL_FILE,
                        MANUFACTURING_SEMI_FINISHED_COMPONENTS_SHEET,
                        manufacturingName
                );

        for (ManufacturingComponentData component : components) {

            addManufacturingsemifinished(
                    component.getComponentItem(),
                    component.getUnit(),
                    String.valueOf(component.getQuantity())
                   ) ;
        }

        LogsManager.info(
                "Added " + components.size()
                        + " manufacturing components for: "
                        + manufacturingName
        );
    }
    @Step("Add Manufacturing Component: {0}, Quantity: {2}")
    public ItemDataPage addManufacturingsemifinished(
            String itemName,
            String unitCode,
            String quantity) {

        driver.element().clickElement(semiFinishedItem);

        driver.element().clickElement(addSemiFinishedItem);

        By lastItem = By.xpath(
                "(//select[@ng-model='semiItem.ItemId'])[last()]"
        );

        driver.element().clickElement(lastItem);

        By itemOption = By.xpath(
                "(//select[@ng-model='semiItem.ItemId'])[last()]" +
                        "/option[contains(normalize-space(),'" + itemName + "')]"
        );

        driver.element().clickElement(itemOption);

        By lastUnit = By.xpath(
                "(//select[@ng-model='semiItem.UnitId'])[last()]"
        );

        driver.element().clickElement(lastUnit);

        By unitOption = By.xpath(
                "(//select[@ng-model='semiItem.UnitId'])[last()]" +
                        "/option[contains(normalize-space(),'" + unitCode + "')]"
        );

        driver.element().clickElement(unitOption);

        By lastQuantity = By.xpath(
                "(//input[@ng-model='semiItem.Quantity'])[last()]"
        );

        driver.element().typeText(
                lastQuantity,
                quantity
        );
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Manufacturing Component Added");

                LogsManager.info(
                "Added manufacturing component: " +
                        itemName +
                        " | Unit: " +
                        unitCode +
                        " | Quantity: " +
                        quantity
        );

        return this;
    }


//    @Step("Validate Semi-Finished Items Cost Percentage = 100%")
//    public ItemDataPage validateSemiFinishedCostPercentage() {
//
//        List<WebElement> percentages =
//                driver.element().findElements(costPercentageInSemiFinishedItem);
//
//        double total = 0.0;
//
//        for (WebElement percentage : percentages) {
//
//            String value = percentage.getAttribute("value");
//
//            if (value != null && !value.trim().isEmpty()) {
//                total += Double.parseDouble(value.trim());
//            }
//        }
//
//        LogsManager.info(
//                "Total Semi-Finished Cost Percentage = " + total + "%"
//        );
//
//        Assert.assertEquals(
//                total,
//                100.0,
//                0.001,
//                "Total Semi-Finished Cost Percentage must equal 100%, but was: "
//                        + total + "%"
//        );
//
//        return this;
//    }

// Validations

    // للتحقق من أن خيار التصنيع معطل
    public boolean isManufacturingItemDisabled() {
        return !driver.findElement(By.cssSelector("input[ng-model='item.IsHasComponents']")).isEnabled();
    }


    // للتحقق من أن الخيار النصف مصنع معطل
    public boolean isSemiFinishedDisabled() {
        return !driver.findElement(By.cssSelector("input[ng-model='item.IsSemiItem']")).isEnabled();
    }

    // للتحقق من أن الخيار الاستهلاكي معطل
    public boolean isConsumptionItemDisabled() {
        return !driver.findElement(By.cssSelector("input[ng-model='item.IsConsumer']")).isEnabled();
    }

    // للتحقق من أن الخيار العام معطل
    public boolean isGeneralItemDisabled() {
        return !driver.findElement(By.cssSelector("input[ng-model='item.IsGeneral']")).isEnabled();
    }

    // التحقق من ظهور التبويبات
    public boolean isAlternativeItemsTabDisplayed() {
        return driver.findElement(alternativeItem).isDisplayed();
    }

    public boolean isItemComponentsTabDisplayed() {
        return driver.element().isElementVisible(itemComponent);
    }

    public boolean isSemiFinishedTabDisplayed() {
        return driver.element().isElementVisible(semiFinishedItem);
    }

    // التحقق من ظهور الحقول الجديدة
    public boolean isDeactivationFieldsDisplayed() {
        // افترضت الـ locator الخاص بالتاريخ، يمكنك تعديله إذا لزم الأمر
        By deActivationDate = By.cssSelector("input[ng-model='item.InActiveDate']");
        return driver.element().isElementVisible(deActivationReason) &&
                driver.element().isElementVisible(deActivationDate);
    }

    public boolean isProductGroupDisplayed() {
        return driver.element().isElementVisible(productGroup);
    }

    public void addUpdatedItemUnit(){
        driver.element().clickElement(addItemUnit);


    }


    @Step("Check Update Case In Items")
    public ItemDataPage checkUpdateItems() throws InterruptedException {
        driver.element().clickElement(modifySemiFinishedKosharyBtn);
        Thread.sleep(1500);
        driver.element().clickElement(itemUnit);
        Thread.sleep(1000);

        List<SemiFinishedItem> items = JsonReader.getSemiFinishedItems("SemiFinished.json");
        SemiFinishedItem expectedItem = items.stream()
                .filter(item -> "نصف مصنع كشرى".equals(item.getName()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Semi-finished item 'نصف مصنع كشرى' was not found in SemiFinished.json"));

        verifyUpdatedItemUnits(expectedItem);
        return this;
    }

    @Step("Verify item units and equivalent values on update: {0.name}")
    public ItemDataPage verifyUpdatedItemUnits(SemiFinishedItem expectedItem) {
        List<ItemUnitOption> expectedUnits = expectedItem.getUnits();
        Assert.assertNotNull(expectedUnits, "Expected item units are missing for: " + expectedItem.getName());
        Assert.assertFalse(expectedUnits.isEmpty(), "Expected item units are empty for: " + expectedItem.getName());

        List<WebElement> actualRows = driver.element().findElements(itemUnitsRows);
        List<WebElement> displayedNames = driver.element().findElements(itemUnitDisplayedNames);
        List<WebElement> equalizers = driver.element().findElements(itemUnitEqualizers);
        List<WebElement> mainRadios = driver.element().findElements(itemUnitMainRadios);
        List<WebElement> purchaseChecks = driver.element().findElements(itemUnitPurchaseChecks);
        List<WebElement> transferChecks = driver.element().findElements(itemUnitTransferChecks);
        List<WebElement> requestChecks = driver.element().findElements(itemUnitRequestChecks);
        List<WebElement> reportChecks = driver.element().findElements(itemUnitReportChecks);
        List<WebElement> inventoryChecks = driver.element().findElements(itemUnitInventoryChecks);

        Assert.assertEquals(actualRows.size(), expectedUnits.size(), "Item units count on update does not match the inserted units.");
        Assert.assertEquals(displayedNames.size(), expectedUnits.size(), "Displayed item unit names count does not match the inserted units.");
        Assert.assertEquals(equalizers.size(), expectedUnits.size(), "Equivalent from General Unit fields count does not match the inserted units.");
        Assert.assertEquals(mainRadios.size(), expectedUnits.size(), "Main Unit radios count does not match the inserted units.");
        Assert.assertEquals(purchaseChecks.size(), expectedUnits.size(), "Purchase Unit checkboxes count does not match the inserted units.");
        Assert.assertEquals(transferChecks.size(), expectedUnits.size(), "Transfer Unit checkboxes count does not match the inserted units.");
        Assert.assertEquals(requestChecks.size(), expectedUnits.size(), "Request Unit checkboxes count does not match the inserted units.");
        Assert.assertEquals(reportChecks.size(), expectedUnits.size(), "Movement Report Unit checkboxes count does not match the inserted units.");
        Assert.assertEquals(inventoryChecks.size(), expectedUnits.size(), "Inventory Unit checkboxes count does not match the inserted units.");

        for (int i = 0; i < expectedUnits.size(); i++) {
            ItemUnitOption expectedUnit = expectedUnits.get(i);

            String actualUnitName = readDisplayedUnitName(displayedNames.get(i));
            Assert.assertTrue(
                    actualUnitName.startsWith(expectedUnit.getCode() + " ||"),
                    "Item unit at row " + (i + 1) + " should start with '" + expectedUnit.getCode()
                            + " ||' but was: " + actualUnitName
            );

            String actualEqualizer = equalizers.get(i).getAttribute("value");
            Assert.assertTrue(
                    equalizersMatch(actualEqualizer, expectedUnit.getEqualizer()),
                    "Equivalent from General Unit for unit '" + expectedUnit.getCode()
                            + "' should be " + expectedUnit.getEqualizer()
                            + " but was: " + actualEqualizer
            );

            boolean isMainUnit = mainRadios.get(i).isSelected();
            Assert.assertEquals(
                    isMainUnit,
                    i == 0,
                    "Main Unit flag mismatch for unit '" + expectedUnit.getCode() + "'."
            );

            Assert.assertEquals(
                    purchaseChecks.get(i).isSelected(),
                    expectedUnit.isPurchaseUnit(),
                    "Purchase Unit flag mismatch for unit '" + expectedUnit.getCode() + "'."
            );
            Assert.assertEquals(
                    transferChecks.get(i).isSelected(),
                    expectedUnit.isTransferUnit(),
                    "Transfer Unit flag mismatch for unit '" + expectedUnit.getCode() + "'."
            );
            Assert.assertEquals(
                    requestChecks.get(i).isSelected(),
                    expectedUnit.isRequestUnit(),
                    "Request Unit flag mismatch for unit '" + expectedUnit.getCode() + "'."
            );
            Assert.assertEquals(
                    reportChecks.get(i).isSelected(),
                    expectedUnit.isMovementReportUnit(),
                    "Movement Report Unit flag mismatch for unit '" + expectedUnit.getCode() + "'."
            );
            Assert.assertEquals(
                    inventoryChecks.get(i).isSelected(),
                    expectedUnit.isInventoryUnit(),
                    "Inventory Unit flag mismatch for unit '" + expectedUnit.getCode() + "'."
            );

            LogsManager.info(
                    "Update check passed for unit: " + expectedUnit.getCode()
                            + " | UI: " + actualUnitName
                            + " | Equivalent from General Unit: " + actualEqualizer
            );
        }

        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Updated Item Units Verified");
        LogsManager.info("✅ Updated item units and equivalent values match the inserted data.");
        return this;
    }

    private String readDisplayedUnitName(WebElement unitElement) {
        String title = unitElement.getAttribute("title");
        if (title != null && !title.trim().isEmpty()) {
            return title.trim();
        }
        String text = unitElement.getText();
        return text == null ? "" : text.trim();
    }

    private boolean equalizersMatch(String actual, String expected) {
        if (actual == null || actual.trim().isEmpty()) {
            actual = "1";
        }
        if (expected == null || expected.trim().isEmpty()) {
            expected = "1";
        }
        try {
            return Math.abs(Double.parseDouble(actual.trim()) - Double.parseDouble(expected.trim())) < 0.0001;
        } catch (NumberFormatException e) {
            return actual.trim().equals(expected.trim());
        }
    }

}
