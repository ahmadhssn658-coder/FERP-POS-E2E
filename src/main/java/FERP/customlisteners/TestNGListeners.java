package FERP.customlisteners;

import FERP.FileUtils;
import FERP.driver.WebDriverProvider;
import FERP.media.ScreenRecordManager;
import FERP.media.ScreenShotsManager;
import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import FERP.utils.report.AllureAttachmentManger;
import FERP.utils.report.AllureConstants;
import FERP.utils.report.AllureEnviromentManger;
import FERP.utils.report.AllureReportGenerator;
import FERP.validations.Validation;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Label;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;
import java.nio.file.Path;

import static io.qameta.allure.Allure.getLifecycle;

public class TestNGListeners implements IExecutionListener, IInvokedMethodListener {

    @Override
    public void onExecutionStart() {
        // 🎯 تم إزالة LogManager.shutdown() لكي لا تتوقف الـ Logs!
        cleantestdirs();
        createtestdirs();
        PropertyReader.loadProperties();
        LogsManager.info("======== Starting FERP Test Execution ========");
        AllureEnviromentManger.setEnvironmentVariables();
    }

    @Override
    public void onExecutionFinish() {
        AllureReportGenerator.generateReports(false);
        AllureReportGenerator.copyHistory();
        AllureReportGenerator.generateReports(true);

        String reportFileName = AllureReportGenerator.renameReport();

        try {
            // ✅ تمرير اسم الملف فقط كما برمجنا الدالة سابقاً
            AllureReportGenerator.openReport(reportFileName);
            LogsManager.info("🔥 Final Allure HTML report opened successfully.");
        } catch (Exception e) {
            LogsManager.error("❌ Could not open final HTML report: " + e.getMessage());
        }

        LogsManager.info("======== FERP Test Execution Finished ========");
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            WebDriver driver = null;

            // 1. إيقاف التسجيل
            ScreenRecordManager.stopRecording(testResult.getMethod().getMethodName());

            // 2. التحقق من Soft Assertions وتعديل حالة التست فوراً إذا فشلت
            try {
                Validation.assertAll(testResult);
            } catch (AssertionError e) {
                testResult.setStatus(ITestResult.FAILURE);
                testResult.setThrowable(e);
            }

            // 3. جلب الـ Driver بأمان
            if (testResult.getInstance() instanceof WebDriverProvider provider) {
                driver = provider.getDriver();
            }

            // 4. التقاط الشاشة بناءً على الحالة الحقيقية الدقيقة
            // 4. التقاط الشاشة وإرفاقها في Allure بأمان
            switch (testResult.getStatus()) {
                case ITestResult.FAILURE -> {
                    LogsManager.error("❌ Test Failed: " + testResult.getName());
                    if (driver != null) {
                        ScreenShotsManager.takeFullPageScreenshot(driver, "failed-" + testResult.getName());
                        // أضف السطر التالي فقط إذا لم تكن takeFullPageScreenshot ترفق الصورة لـ Allure داخلياً:
                        Allure.addAttachment("Failure Screenshot - " + testResult.getName(),
                                new java.io.ByteArrayInputStream(((org.openqa.selenium.TakesScreenshot) driver)
                                        .getScreenshotAs(org.openqa.selenium.OutputType.BYTES)));
                    }
                    AllureAttachmentManger.attachRecords(testResult.getName());
                }
                case ITestResult.SKIP -> {
                    LogsManager.warn("⚠️ Test Skipped: " + testResult.getName());
                    if (driver != null) {
                        ScreenShotsManager.takeFullPageScreenshot(driver, "skipped-" + testResult.getName());
                    }
                    AllureAttachmentManger.attachRecords(testResult.getName());
                    markFlakyIfRetried(testResult);
                }
                case ITestResult.SUCCESS -> {
                    markFlakyIfRetried(testResult);
                    LogsManager.info("✅ Test Passed: " + testResult.getName());
                }
            }

            // 5. إرفاق الـ Logs دائماً بالتقرير
            AllureAttachmentManger.attachLogs();
        }
    }

    // --- Helper Methods ---

    private void cleantestdirs() {
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenShotsManager.SCREENSHOTS_PATH));
        FileUtils.cleanDirectory(new File(ScreenRecordManager.RECORDINGS_PATH));
        FileUtils.deleteLogFile(LogsManager.LOGS_PATH + File.separator + "logs.log");
    }

    private void createtestdirs() {
        FileUtils.createDirectory(ScreenShotsManager.SCREENSHOTS_PATH);
        FileUtils.createDirectory(ScreenRecordManager.RECORDINGS_PATH);
    }

    private void markFlakyIfRetried(ITestResult result) {
        Object wasRetried = result.getAttribute("wasRetried");
        Object retryCount = result.getAttribute("retryCount");

        if (wasRetried != null && (boolean) wasRetried) {
            getLifecycle().updateTestCase(tc -> {
                tc.getLabels().add(new Label().setName("flaky").setValue("true"));
                tc.getLabels().add(new Label().setName("retryCount").setValue(String.valueOf(retryCount)));
            });

            Allure.addAttachment("Retry Info", "Test passed after retry (Count: " + retryCount + "). Marked as Flaky.");
        }
    }
}