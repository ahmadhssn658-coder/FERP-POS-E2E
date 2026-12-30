package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.utils.DatabaseHelper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class ReportsModule {
    private static final int REPORT_TIMEOUT_SECONDS = 60;
    private final GUIDriver driver;
    public ReportsModule(GUIDriver driver) {
        this.driver=driver;
    }

    //Locator
    private final By warehouseReports =By.xpath("//span[contains(@class, 'subMenu-span2') and normalize-space()='Warehouses Reports']");
    private final By itemQuatityReports =By.xpath("//span[contains(@class, 'subMenu-span3') and contains(normalize-space(), 'Items Quantities Report')]");
    private final By show = By.xpath("//button[@ng-click='getData()']");



    private final By reportRows = By.xpath("//div[contains(@class, 'stiJsViewerPage')]//table/tbody/tr");

    //Actions


    @Step("Go To Items Quantity Reports ")
    public ReportsModule goToItemQuatityReports(){

        driver.element().clickElement(warehouseReports);
        driver.element().clickElement(itemQuatityReports);
        return this ;

    }

    @Step("Show item Quantity Report")
    public ReportsModule showItemQuatityReport() throws InterruptedException {
        int tabsBefore = driver.get().getWindowHandles().size();
        driver.element().clickElement(show);
        new WebDriverWait(driver.get(), Duration.ofSeconds(REPORT_TIMEOUT_SECONDS))
                .withMessage("Report tab did not open")
                .until(d -> d.getWindowHandles().size() > tabsBefore);
        driver.browser().switchToNewTab();
        return this ;
    }

    // Waits until rows exist and their count is the same in two consecutive checks (rendering finished)
    private void waitForReportRows() {
        int[] previousCount = {0};
        try {
            new WebDriverWait(driver.get(), Duration.ofSeconds(REPORT_TIMEOUT_SECONDS), Duration.ofSeconds(1))
                    .until(d -> {
                        int count = d.findElements(reportRows).size();
                        boolean stable = count > 0 && count == previousCount[0];
                        previousCount[0] = count;
                        return stable;
                    });
        } catch (TimeoutException e) {
            Assert.fail("Stock report did not finish loading within " + REPORT_TIMEOUT_SECONDS
                    + " seconds. Rows found: " + previousCount[0]);
        }
    }

    @Step("Verify warehouse report quantities and costs against the database")
    public ReportsModule verifyWarehouseReportCostsAndQuantities() {
        try {
            verifyReportRows();
        } finally {
            // Close the report tab even on failure, so the next test starts from the FERP tab
            driver.browser().closeCurrentTabAndReturn();
        }
        return this;
    }

    private void verifyReportRows() {
        waitForReportRows();
        int verifiedRows = 0;

        // 1. جلب البيانات المتوقعة من قاعدة البيانات
        Map<String, DataObject.ItemCostData> expectedDataDB = DatabaseHelper.getExpectedItemCostsFromDB();

        // 2. جلب جميع الصفوف في جدول التقرير
        List<WebElement> allRows = driver.element().findElements(reportRows);

        String currentStockName = "";

        // 3. المرور على جميع الصفوف تباعاً
        for (WebElement row : allRows) {
            List<WebElement> cells = row.findElements(By.xpath("./td"));
            if (cells.isEmpty()) continue;

            String firstCellText = cells.get(0).getText().trim();

            // --- أ: التحقق مما إذا كان الصف هو "عنوان مستودع" ---
            String colSpan = cells.get(0).getAttribute("colspan");
            if (colSpan != null && colSpan.equals("9")) {
                if (!firstCellText.isEmpty() && !firstCellText.contains("Total")) {
                    currentStockName = firstCellText;
                }
                continue;
            }

            // --- ب: تخطي صف العناوين (Header Row) الذي يبدأ برمز # ---
            if (firstCellText.equals("#")) {
                continue;
            }

            // --- ج: قراءة بيانات الأصناف (التي تبدأ برقم) ---
            if (firstCellText.matches("\\d+")) {
                String itemName = "";
                String availableQtyStr = "";
                String costAvgStr = "";

                if (cells.size() >= 7) {
                    itemName = cells.get(2).getText().trim();
                    availableQtyStr = cells.get(4).getText().trim().replace(",", "");
                    costAvgStr = cells.get(5).getText().trim().replace(",", "");
                } else if (cells.size() == 6) {
                    itemName = cells.get(1).getText().trim();
                    availableQtyStr = cells.get(3).getText().trim().replace(",", "");
                    costAvgStr = cells.get(4).getText().trim().replace(",", "");
                }

                if (itemName.isEmpty()) {
                    continue;
                }

                try {
                    double actualAvailableQty = Double.parseDouble(availableQtyStr);
                    double actualCostAvg = Double.parseDouble(costAvgStr);
                    String key = currentStockName + "_" + itemName;

                    Assert.assertTrue(expectedDataDB.containsKey(key),
                            "Item [" + itemName + "] in stock [" + currentStockName + "] not found in DB!");

                    DataObject.ItemCostData expectedData = expectedDataDB.get(key);
                    double expectedQty = expectedData.availableQuantity;
                    double expectedCost = expectedData.costAverage;
                    double expectedConversionFactor = expectedData.conversionFactor;

                    // تطبيق معامل التحويل
                    if (expectedConversionFactor > 1) {
                        expectedQty = expectedQty / expectedConversionFactor;
                        expectedCost = expectedCost * expectedConversionFactor;
                    }

                    // تقريب كل من الكمية والتكلفة إلى رقمين عشريين لمطابقة تقريب التقرير (Stimulsoft)
                    double roundedExpectedQty = BigDecimal.valueOf(expectedQty)
                            .setScale(2, RoundingMode.HALF_UP)
                            .doubleValue();

                    double roundedExpectedCost = BigDecimal.valueOf(expectedCost)
                            .setScale(2, RoundingMode.HALF_UP)
                            .doubleValue();

                    // إجراء المقارنة بعد تقريب الطرفين
                    Assert.assertEquals(actualCostAvg, roundedExpectedCost, "Mismatch in Cost Average for: " + key);
                    Assert.assertEquals(actualAvailableQty, roundedExpectedQty, "Mismatch in Available Quantity for: " + key);

                    // إضافة النتيجة إلى تقرير Allure
                    Allure.step("✅ Verified successfully: " + key +
                            " | Qty: " + actualAvailableQty +
                            " | Cost: " + actualCostAvg);
                    verifiedRows++;

                } catch (NumberFormatException e) {
                    Assert.fail("Invalid number in stock report for item [" + itemName + "]: quantity='"
                            + availableQtyStr + "', cost='" + costAvgStr + "'");
                }
            }
        }

        Assert.assertTrue(verifiedRows > 0, "Stock report has no item rows, so nothing was verified!");
    }
}
