package FERP.utils.actions;

import FERP.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BrowserActions {
    private final WebDriver driver;

    public BrowserActions(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateTo(String url) {
        driver.navigate().to(url);
        LogsManager.info("Navigated to URL: ", url);
    }
    public BrowserActions closeCurrentTabAndReturn() {
        // جلب جميع التبويبات المفتوحة حالياً
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

        // التأكد من وجود أكثر من تبويب قبل الإغلاق
        if (tabs.size() > 1) {
            driver.close(); // إغلاق التبويب الحالي (الخاص بالتقرير)
            driver.switchTo().window(tabs.get(0)); // العودة للتبويب الأول (الخاص بالنظام)
        }
        return this;
    }

    public BrowserActions switchToNewTab() {
        // الكلمة "driver" هنا تعتمد على اسم متغير الـ WebDriver داخل هذا الكلاس
        // إذا كان اسمه مختلفاً (مثل webDriver)، قم بتغييره في الأسطر التالية
        String currentWindow = driver.getWindowHandle();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(currentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        return this;
    }
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public String getcurrentUrl() {
        String currentUrl = driver.getCurrentUrl();
        LogsManager.info("Current URL: ", currentUrl);
        return currentUrl;

    }

    public void closeBrowser() {
        driver.close();
    }

    //open a new window
    public void openNewWindow() {
        driver.switchTo().newWindow(org.openqa.selenium.WindowType.WINDOW);
    }

    public void closeextensionTabs() {
        String originalHandle = driver.getWindowHandle();
        Set<String> allHandles = driver.getWindowHandles();

        for (String handle : allHandles) {
            if (!handle.equals(originalHandle)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }

        driver.switchTo().window(originalHandle);
    }
}
