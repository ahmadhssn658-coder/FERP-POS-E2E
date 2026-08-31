package FERP.customlisteners;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;

    // 🎯 قراءة عدد مرات الإعادة من ملف properties مع وجود قيمة افتراضية (1)
    private static final int MAX_RETRY = Integer.parseInt(
            PropertyReader.getProperty("maxRetryCount") != null ? PropertyReader.getProperty("maxRetryCount") : "1"
    );

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRY) {
            retryCount++;

            result.setAttribute("wasRetried", true);
            result.setAttribute("retryCount", retryCount);

            LogsManager.warn("🔁 Retrying test: [" + result.getName() + "] | Attempt (" + retryCount + "/" + MAX_RETRY + ")");

            return true;
        }

        return false;
    }
}