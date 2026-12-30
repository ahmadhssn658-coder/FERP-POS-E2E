package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.pojos.RawItem;
import FERP.pojos.SemiFinishedItem;
import FERP.utils.TestDataGenerator;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.List;

public class OpenBalance {

    private final GUIDriver driver;
    public OpenBalance(GUIDriver driver) {
        this.driver=driver;
    }
    //Locator

    private final By addbtn=By.cssSelector("input[ng-click='openAddOpenStockMasterModal()']");
    private final By branch=By.xpath("(//span[@role='combobox' and contains(@class, 'select3-selection--single')])[1]");
    private final By selectedBranch =By.xpath("(//li[contains(@class, 'select3-results__option') and text()='branchTest'])[1]");
    private final By warehouse=By.xpath("(//span[contains(@class, 'select3-selection__rendered') and @role='textbox'])[2]");
    private final By warehouseSelected=By.xpath("//li[contains(@class, 'select3-results__option') and text()='مستودع رئيسي']");
    private final By saveBTN=By.cssSelector("input[ng-click='addOpenStocksMaster()']");
    private final By openingBalanceFirstWareHouse= By.xpath("(//a[contains(normalize-space(), 'Opening Balance')])[3]");
    private final By addbtnitems=By.xpath("(//a[@ng-click='addOpenStockDetail()'])[1]");
    private final By item=By.xpath("(//span[@role='combobox' and contains(@aria-labelledby, 'itemSelect')])[last()]");
    // دالة ديناميكية لاختيار أي صنف من القائمة المفتوحة بناءً على اسمه
    private By getItemOptionByName(String itemName) {
        // تم وضع الأقواس () حول التعبير وإضافة [last()] لاختيار آخر عنصر مطابق دائماً
        return By.xpath("(//li[contains(@class, 'select3-results__option') and contains(normalize-space(), '" + itemName + "')])[last()]");
    }
    private final By unit=By.xpath("(//select[@ng-model='openStock.UnitId'])[last()]");

    private By getUnitOptionByText(String unitName) {
        return By.xpath("(//select[contains(@name, 'unitSelect')]/option[contains(normalize-space(), '" + unitName + "')])[last()]");
    }

    private final By quantityInput = By.xpath("(//input[@ng-model='openStock.Quantity'])[last()]");
    private final By costInput = By.xpath("(//input[@ng-model='openStock.Cost'])[last()]");
    private final By saveOpenBalanceDetail=By.xpath("(//input[@value='Save'])[3]");
    private final By messageSuccess = By.cssSelector("#toast-container .toast.toast-success .toast-message");
    //Actions
   @Step("Add Open balance")
        public OpenBalance addOpenBalance() throws InterruptedException {
       Thread.sleep(3000);
       driver.element().clickElement(addbtn);
       driver.element().clickElement(branch);
       driver.element().clickElement(selectedBranch);
       driver.element().clickElement(warehouse);
       driver.element().clickElement(warehouseSelected);
       driver.element().clickElement(saveBTN);

       return new OpenBalance(driver);
   }

   @Step("Open Balane First Branch")
    public OpenBalance openBalanceFirstBranch() throws InterruptedException {
       Thread.sleep(2000);
       driver.element().clickElement(openingBalanceFirstWareHouse);
       return new OpenBalance(driver);
   }


    @Step("Add Items In Open balance")
    public OpenBalance addItemsInOpenBalance(List<RawItem> rawItemsList, List<SemiFinishedItem> semiFinishedList) throws InterruptedException {
        Thread.sleep(2000);

        // 1. حلقة تكرارية لإضافة المواد الخام (Raw Items)
        if (rawItemsList != null && !rawItemsList.isEmpty()) {
            for (RawItem itemData : rawItemsList) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                String dynamicCost = TestDataGenerator.getRandomCost();
                // الضغط على زر إضافة صف جديد
                driver.element().clickElement(addbtnitems);

                // فتح قائمة الأصناف واختيار الصنف
                driver.element().clickElement(item);
                driver.element().clickElement(getItemOptionByName(itemData.getName()));

                // اختيار الوحدة المرتبطة بالصنف
                driver.element().clickElement(unit);
                driver.element().clickElement(getUnitOptionByText(itemData.getUnitCode()));

                // إدخال الكمية والتكلفة
                driver.element().typeText(quantityInput, dynamicQuantity);
                driver.element().typeText(costInput, dynamicCost);
            }
        }

        // 2. حلقة تكرارية لإضافة الأصناف نصف المصنعة (Semi Finished Items)
        if (semiFinishedList != null && !semiFinishedList.isEmpty()) {
            for (SemiFinishedItem sfItemData : semiFinishedList) {
                String dynamicQuantity = TestDataGenerator.getRandomQuantity(50, 200);
                String dynamicCost = TestDataGenerator.getRandomCost();
                // الضغط على زر إضافة صف جديد
                driver.element().clickElement(addbtnitems);

                // فتح قائمة الأصناف واختيار الصنف
                driver.element().clickElement(item);
                driver.element().clickElement(getItemOptionByName(sfItemData.getName()));

                // اختيار الوحدة (هنا نختار الوحدة الثانية مثلاً KG لأنها عبارة عن قائمة في ملف الجيسون)
                // إذا كنت تريد الوحدة الأولى استخدم get(0)
                driver.element().clickElement(unit);
                String unitCode = sfItemData.getUnits().get(1).getCode(); // افتراض أن الـ POJO يحتوي على دالة getCode()
                driver.element().clickElement(getUnitOptionByText(unitCode));

                // إدخال الكمية والتكلفة
                driver.element().typeText(quantityInput, dynamicQuantity);
                driver.element().typeText(costInput, dynamicCost);
            }
        }

        // 3. حفظ الأرصدة الافتتاحية بعد الانتهاء من إضافة كل الأصناف
        driver.element().clickElement(saveOpenBalanceDetail);
        Thread.sleep(3000);

        return this; // استخدام this لتمكين الـ Fluent Design
    }


    //Validations

    @Step("Validate That Opening Balance Created ")
    public OpenBalance validateOpenBalanceCreated(){
        Assert.assertTrue(driver.element().isElementVisible(messageSuccess), "Operation successfully performed");
        LogsManager.info("✅ Employee group added successfully.");
        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "Employee Group Success");
       return new OpenBalance(driver);
    }


   }





