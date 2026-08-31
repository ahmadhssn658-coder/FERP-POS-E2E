package FERP.utils.report;

import FERP.media.ScreenRecordManager;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static FERP.utils.dataReader.PropertyReader.getProperty;

public class AllureAttachmentManger {

    public static void attachScreenshot(String name, String path) {
        try {
            Path screenshot = Path.of(path);
            if (Files.exists(screenshot)) {
                Allure.addAttachment(name, Files.newInputStream(screenshot));
            } else {
                LogsManager.error("Screenshot not found: " + path);
            }
        } catch (Exception e) {
            LogsManager.error("Error attaching screenshot: " + e.getMessage());
        }
    }

    public static void attachLogs() {
        try {
            File logFile = new File(LogsManager.LOGS_PATH + "logs.log");
            if (logFile.exists()) {
                // 🎯 قراءة الملف مباشرة دون الحاجة لعمل shutdown للـ LogManager
                String logContent = Files.readString(logFile.toPath());
                if (!logContent.isBlank()) {
                    Allure.attachment("logs.log", logContent);
                }
            }
        } catch (Exception e) {
            LogsManager.error("Error attaching logs: " + e.getMessage());
        }
    }

    public static void attachRecords(String testMethodName) {
        String recordTests = getProperty("recordTests");
        if (recordTests != null && recordTests.equalsIgnoreCase("true")) {
            try {
                File record = new File(ScreenRecordManager.RECORDINGS_PATH + testMethodName + ".mp4");
                if (record.exists()) {
                    Allure.addAttachment(testMethodName, "video/mp4", Files.newInputStream(record.toPath()), ".mp4");
                }
            } catch (Exception e) {
                LogsManager.error("Error attaching records: " + e.getMessage());
            }
        }
    }

    @Step("Attach printed invoice from Snagit")
    public static void attachSnagitCapture(File file) {
        if (file != null && file.exists()) {
            try (InputStream is = new FileInputStream(file)) {
                Allure.addAttachment(
                        "Printed Invoice",
                        "image/png",
                        is,
                        ".png"
                );
            } catch (Exception e) {
                LogsManager.error("Failed to attach Snagit file: " + e.getMessage());
            }
        }
    }
}