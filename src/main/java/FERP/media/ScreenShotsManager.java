package FERP.media;

import FERP.utils.TimeManager;
import FERP.utils.logs.LogsManager;
import FERP.utils.report.AllureAttachmentManger;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenShotsManager {
    public static final String SCREENSHOTS_PATH = "test-output/screenshots/";

    // Take full page screenshot
    public static void takeFullPageScreenshot(WebDriver driver, String screenshotName) {
        if (driver == null) {
            LogsManager.warn("Driver is null. Cannot take full page screenshot.");
            return;
        }

        try {
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            // تنظيف الاسم من أي رموز قد تمنع حفظ الملف
            String safeName = screenshotName.replaceAll("[\\\\/:*?\"<>|]", "_");
            File screenshotFile = new File(SCREENSHOTS_PATH + safeName + "-" + TimeManager.gettimestamp() + ".png");

            FileUtils.copyFile(screenshotSrc, screenshotFile);
            AllureAttachmentManger.attachScreenshot(safeName, screenshotFile.getAbsolutePath());

            LogsManager.info("✅ Full Page Screenshot Captured Successfully: " + safeName);
        } catch (Exception e) {
            LogsManager.error("❌ Failed to Capture Full Page Screenshot: " + e.getMessage());
        }
    }

    // Take screenshot of a specific element
    public static void takeElementScreenshot(WebDriver driver, By elementSelector) {
        if (driver == null) {
            LogsManager.warn("Driver is null. Cannot take element screenshot.");
            return;
        }

        try {
            String ariaName = driver.findElement(elementSelector).getAccessibleName();

            // 🎯 الحماية: تنظيف اسم العنصر من المسافات والرموز الممنوعة في نظام التشغيل
            String safeAriaName = (ariaName == null || ariaName.isBlank()) ? "Element" : ariaName.replaceAll("[\\\\/:*?\"<>|\\s]", "_");

            File screenshotSrc = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);
            File screenshotFile = new File(SCREENSHOTS_PATH + safeAriaName + "-" + TimeManager.gettimestamp() + ".png");

            FileUtils.copyFile(screenshotSrc, screenshotFile);

            // 🎯 إصلاح: إرفاق الصورة بتقرير Allure (كانت مفقودة في الكود القديم)
            AllureAttachmentManger.attachScreenshot(safeAriaName, screenshotFile.getAbsolutePath());

            LogsManager.info("✅ Element Screenshot Captured Successfully: " + safeAriaName);
        } catch (Exception e) {
            LogsManager.error("❌ Failed to Capture Element Screenshot: " + e.getMessage());
        }
    }
}