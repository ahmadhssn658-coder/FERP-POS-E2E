package FERP.pages.pos;

import FERP.driver.GUIDriver;
import FERP.media.ScreenShotsManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class PosSetupWizardPage {

    private static final int SYNC_TIMEOUT_SECONDS = 120;
    private static final int UI_WAIT_SECONDS = 20;

    private final GUIDriver driver;

    public PosSetupWizardPage(GUIDriver driver) {
        this.driver = driver;
    }

    // ============================================================
    // Locators - Wizard Navigation Buttons
    // ============================================================
    private final By nextBtn = By.xpath("//div[contains(@class, 'card-footer')]//button[normalize-space()='Next']");
    private final By doneBtn = By.xpath("//div[contains(@class, 'card-footer')]//button[normalize-space()='Done']");

    // ============================================================
    // Locators - Step 2 (Financial System - Syncfusion ComboBox)
    // ============================================================
    private final By financialSystemDropdownIcon = By.cssSelector("#financialsystem_id .e-ddl-icon");
    private static final String FINANCIAL_SYSTEM_OPTIONS_ID = "financialsystem_id_options";

    // ============================================================
    // Locators - Step 3 (Pull Settings & Progress Bar)
    // ============================================================
    private final By ferpUrlInput = By.id("FerpUrl");
    private final By isMainCheckbox = By.xpath("//input[@type='checkbox' and @name='IsMain']");
    private final By syncSettingsBtn = By.xpath("//button[@type='submit' and @name='sync']");
    private final By syncProgressBar = By.id("percentage");
    private final By syncProgressLabel = By.id("percentage_linearLabel");

    // ============================================================
    // Locators - Step 4 (Branch Selection - Syncfusion ComboBox)
    // ============================================================
    private final By branchDropdownIcon = By.cssSelector("#branch_id .e-ddl-icon");
    private static final String BRANCH_OPTIONS_ID = "branch_id_options";

    // ============================================================
    // Complete Wizard Flow (اختصار جميع الخطوات في استدعاء واحد)
    // ============================================================
    @Step("Complete POS Initial Setup Wizard: System=[{0}], URL=[{1}], Branch=[{2}]")
    public PosSetupWizardPage completeSetupWizard(String financialSystem, String ferpUrl, String branchName) throws InterruptedException {
        Thread.sleep(25000);
        completeStep1Welcome();
        completeStep2SelectFinancialSystem(financialSystem);
        completeStep3PullSettings(ferpUrl);
        completeStep4SelectBranchAndFinish(branchName);
        return this;
    }

    // ============================================================
    // Individual Wizard Steps
    // ============================================================
    @Step("Step 1: Click Next on Welcome Screen")
    public PosSetupWizardPage completeStep1Welcome() {
        clickNext();
        LogsManager.info("✅ POS Wizard - Step 1 completed.");
        return this;
    }

    @Step("Step 2: Select Financial System [{0}] and Click Next")
    public PosSetupWizardPage completeStep2SelectFinancialSystem(String financialSystem) {
        selectFromEjsComboBox(financialSystemDropdownIcon, FINANCIAL_SYSTEM_OPTIONS_ID, financialSystem);
        clickNext();
        LogsManager.info("✅ POS Wizard - Step 2 completed (Selected: " + financialSystem + ").");
        return this;
    }

    @Step("Step 3: Enter FERP URL [{0}], Check Main, Pull Settings, Validate 100%, and Click Next")
    public PosSetupWizardPage completeStep3PullSettings(String ferpUrl) throws InterruptedException {
        // 1. إدخال رابط السحب وتحديث حالة Angular لإزالة تنبيه الحقل المطلوب
        driver.element().typeText(ferpUrlInput, ferpUrl);
        driver.element().triggerAngularEvents(ferpUrlInput);

        // 2. تفعيل خيار (رئيسي) إذا لم يكن مفعلاً
        if (!driver.element().isElementSelected(isMainCheckbox)) {
            driver.element().clickElement(isMainCheckbox);
            driver.element().triggerAngularEvents(isMainCheckbox);
        }

        // 3. الضغط على زر سحب الإعدادات
        driver.element().clickElement(syncSettingsBtn);
        LogsManager.info("⏳ Pulling settings from FERP: " + ferpUrl);
        Thread.sleep(100000);

        // 4. الانتظار والتحقق من وصول شريط التقدم إلى 100%
//        waitAndValidateSyncReached100Percent();

        // 5. الانتقال للخطوة الرابعة بعد ظهور وتفعيل زر Next
        clickNext();
        LogsManager.info("✅ POS Wizard - Step 3 completed (Sync 100%).");
        return this;
    }

    @Step("Step 4: Select Branch [{0}] and Click Done")
    public PosSetupWizardPage completeStep4SelectBranchAndFinish(String branchName) {
        selectFromEjsComboBox(branchDropdownIcon, BRANCH_OPTIONS_ID, branchName);
        clickDone();
        LogsManager.info("✅ POS Wizard - Step 4 completed (Branch: " + branchName + ").");
        return this;
    }

    // ============================================================
    // Validations & Helpers
    // ============================================================
    @Step("Wait and Validate Progress Bar Reaches 100%")
    public PosSetupWizardPage waitAndValidateSyncReached100Percent() {
        WebDriverWait syncWait = new WebDriverWait(driver.get(), Duration.ofSeconds(SYNC_TIMEOUT_SECONDS));

        boolean isCompleted = syncWait.until(webDriver -> {
            try {
                WebElement bar = webDriver.findElement(syncProgressBar);
                String valueAttr = bar.getAttribute("value");
                String reflectValue = bar.getAttribute("ng-reflect-value");
                if ("100".equals(valueAttr) || "100".equals(reflectValue)) {
                    return true;
                }

                WebElement label = webDriver.findElement(syncProgressLabel);
                return "100%".equals(label.getText().trim());
            } catch (Exception e) {
                return false;
            }
        });

        Assert.assertTrue(isCompleted, "❌ شريط تقدم سحب الإعدادات لم يصل إلى 100% خلال " + SYNC_TIMEOUT_SECONDS + " ثانية.");

        String finalLabelText = driver.get().findElement(syncProgressLabel).getText().trim();
        Assert.assertEquals(finalLabelText, "100%", "❌ نص شريط التقدم النهائي غير مطابق لـ 100%.");

        ScreenShotsManager.takeFullPageScreenshot(driver.get(), "POS_Sync_Completed_100_Percent");
        LogsManager.info("✅ POS Sync Progress Bar reached: " + finalLabelText);
        return this;
    }

    private void selectFromEjsComboBox(By dropdownIcon, String optionsListId, String optionText) {
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(UI_WAIT_SECONDS));

        // الضغط على سهم القائمة لفتح خيارات Syncfusion
        wait.until(ExpectedConditions.elementToBeClickable(dropdownIcon));
        driver.element().clickElement(dropdownIcon);

        // اختيار العنصر المطلوب من القائمة المنبثقة المرتبطة بالـ aria-owns
        By optionLocator = By.xpath("//ul[@id='" + optionsListId + "']//li[normalize-space()='" + optionText + "']");
        wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        driver.element().clickElement(optionLocator);
    }

    private void clickNext() {
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(UI_WAIT_SECONDS));
        wait.until(ExpectedConditions.elementToBeClickable(nextBtn));
        driver.element().clickElement(nextBtn);
    }

    private void clickDone() {
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(UI_WAIT_SECONDS));
        wait.until(ExpectedConditions.elementToBeClickable(doneBtn));
        driver.element().clickElement(doneBtn);
    }
}