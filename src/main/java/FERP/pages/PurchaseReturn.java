package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.validations.SuccessToast;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PurchaseReturn {
    private final GUIDriver driver;
    public PurchaseReturn(GUIDriver driver) {
        this.driver=driver;
    }

    //Locator

    private final By invoiceNumberDD=By.xpath("//span[starts-with(@id, 'select3-purchaseInvoicelst') and contains(@class, 'select3-selection__rendered')]");
    private final By invoiceNumberChoice=By.xpath("//li[contains(@class, 'select3-results__option') and starts-with(normalize-space(), '1 ,[Ahmed]')]");
    private final By saveBTN=By.xpath("//input[@type='submit' and @value='Save']");
    // 1. تعريف العناصر (Locators) في أعلى كلاس PurchaseReturn:
    private final By tableRows = By.xpath("//table[@id='sample_2']/tbody/tr");
    // حقل كمية الشراء (Purchase Quantity)
    private final By purchaseQtyInput = By.xpath(".//input[@name='ReturnQuanitity' and @ng-model='returnPurchaseInvoiceDetail.ReturnQuantity']");
    // حقل الكمية المتاحة (Available Quantity)
    private final By availableQtyInput = By.xpath(".//input[@ng-model='returnPurchaseInvoiceDetail.AvailableQuantity']");
    // حقل كمية المرتجع القابل للتعديل (Return Quantity)
    private final By returnQtyInput = By.xpath(".//input[@name='quantity' and @ng-model='returnPurchaseInvoiceDetail.Quantity']");
    public static By getQuantityInput(int rowIndex) {
        return By.xpath("(//input[@ng-model='returnPurchaseInvoiceDetail.Quantity'])[" + rowIndex + "]");
    }

    // Actions

    @Step("Create Purchase Return ")
    public PurchaseReturn createPurchaseReturn() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().clickElement(invoiceNumberDD)
                .clickElement(invoiceNumberChoice);
        Thread.sleep(2000);

        List<WebElement> rows = driver.element().findElements(tableRows);

        for (WebElement row : rows) {
            WebElement purchInput = row.findElement(purchaseQtyInput);
            WebElement availInput = row.findElement(availableQtyInput);
            WebElement retInput = row.findElement(returnQtyInput);

            String purchQtyStr = purchInput.getAttribute("value");
            String availQtyStr = availInput.getAttribute("value");

            if (purchQtyStr != null && !purchQtyStr.trim().isEmpty() &&
                    availQtyStr != null && !availQtyStr.trim().isEmpty()) {

                double purchaseQty = Double.parseDouble(purchQtyStr.trim());
                double availableQty = Double.parseDouble(availQtyStr.trim());

                // 1. الوضع الافتراضي: أخذ نصف كمية الشراء (1/2)
                double targetReturnQty = purchaseQty / 2.0;

                // 2. التحقق: إذا كان النصف أكبر من الكمية المتاحة، نأخذ ربع كمية الشراء (1/4)
                if (targetReturnQty > availableQty) {
                    targetReturnQty = purchaseQty / 4.0;
                }

                // تنسيق الرقم للتخلص من (.0) إذا كان رقماً صحيحاً
                String finalReturnQtyStr = (targetReturnQty % 1 == 0)
                        ? String.valueOf((int) targetReturnQty)
                        : String.valueOf(targetReturnQty);

                // 3. مسح الحقل وكتابة القيمة الجديدة ثم الضغط على TAB لتحديث حسابات الجدول
                retInput.clear();
                retInput.sendKeys(finalReturnQtyStr, org.openqa.selenium.Keys.TAB);
            }
        }

        Thread.sleep(1000);
        driver.element().clickElement(saveBTN);
        SuccessToast.verify(driver, "Purchase Return");
        return this;
    }
}
