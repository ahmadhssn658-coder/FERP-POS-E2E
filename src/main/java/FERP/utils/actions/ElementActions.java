package FERP.utils.actions;

import FERP.media.ScreenShotsManager;
import FERP.utils.WaitsManager;
import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ElementActions {
    private final WebDriver driver;
    private final WaitsManager waitsManager;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitsManager = new WaitsManager(driver);
    }

    public ElementActions triggerAngularEvents(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            JavascriptExecutor js = (JavascriptExecutor) driver; // تأكد من استخدام الـ driver الصحيح لديك

            // إطلاق الأحداث المطلوبة لإجبار Angular على التحديث
            js.executeScript(
                    "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));" +
                            "arguments[0].dispatchEvent(new Event('blur', { bubbles: true }));",
                    element
            );
            System.out.println("Angular events triggered successfully on: " + locator.toString());
        } catch (Exception e) {
            System.out.println("Failed to trigger Angular events on: " + locator.toString());
            e.printStackTrace();
        }
        return this;
    }
    public ElementActions keyPress(By locator, Keys key) {
        try {
            // استخدام دالة العثور على العنصر الخاصة بك (استبدل findElement إذا كان لديك دالة مخصصة للانتظار)
            WebElement element = driver.findElement(locator);

            // إرسال الضغطة
            element.sendKeys(key);

            System.out.println("Successfully pressed key: " + key.name() + " on element: " + locator.toString());
        } catch (Exception e) {
            System.out.println("Failed to press key on element: " + locator.toString());
            e.printStackTrace();
            throw e; // لإيقاف الاختبار في حال الفشل
        }
        return this;
    }

    public ElementActions clickElement(By locator) {
        try {
            waitsManager.fluentWait().until(d -> {
                destroyObstacles();
                WebElement element = d.findElement(locator);
                scrollToElement(element);
                element.click();
                LogsManager.info("Clicked element: " + locator);
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to normal click element: " + locator + " - " + e.getMessage());
            try {
                LogsManager.info("🔄 Attempting Fallback JS Click for: " + locator);
                clickElementByJS(locator);
            } catch (Exception jsException) {
                takeScreenshot("clickElement-" + sanitizeLocatorName(locator));
                throw e;
            }
        }
        return this;
    }

    public ElementActions clickElementByJS(By locator) {
        try {
            WebElement element = waitsManager.fluentWait().until(d -> d.findElement(locator));
            scrollToElement(element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click()", element);
            LogsManager.info("JS Clicked element: " + locator);
        } catch (Exception e) {
            LogsManager.error("Failed to JS click element: " + locator + " - " + e.getMessage());
            takeScreenshot("clickElementByJS-" + sanitizeLocatorName(locator));
            throw e;
        }
        return this;
    }

    public ElementActions typeText(By locator, String text) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(element);
                element.clear();
                element.sendKeys(text);
                LogsManager.info("Typed text '" + text + "' in element: " + locator);
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to type text in element: " + locator + " - " + e.getMessage());
            takeScreenshot("typeText-" + sanitizeLocatorName(locator));
            throw e;
        }
        return this;
    }

    public ElementActions uploadFile(By locator, String filePath) {
        try {
            // تحويل المسار إلى مسار كامل بطريقه ذكية تقبل المسار النسبي أو الكامل
            File file = new File(filePath);
            String absolutePath = file.isAbsolute()
                    ? file.getAbsolutePath()
                    : Paths.get(System.getProperty("user.dir"), filePath).toAbsolutePath().toString();

            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                // لا نقوم بعمل scroll أو clear لعنصر input type="file"
                element.sendKeys(absolutePath);
                LogsManager.info("Uploaded file: " + absolutePath);
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to upload file: " + locator + " - " + e.getMessage());
            takeScreenshot("uploadFile-" + sanitizeLocatorName(locator));
            throw e;
        }
        return this;
    }

    public WebElement findElement(By locator) {
        try {
            return waitsManager.fluentWait().until(d -> d.findElement(locator));
        } catch (Exception e) {
            LogsManager.error("Failed to find element: " + locator + " - " + e.getMessage());
            takeScreenshot("findElement-" + sanitizeLocatorName(locator));
            throw e;
        }
    }

    public List<WebElement> findElements(By locator) {
        try {
            List<WebElement> elements = driver.findElements(locator);
            LogsManager.info("Found " + elements.size() + " elements: " + locator);
            return elements;
        } catch (Exception e) {
            LogsManager.error("Failed to find elements: " + locator + " - " + e.getMessage());
            takeScreenshot("findElements-" + sanitizeLocatorName(locator));
            throw e;
        }
    }

    public boolean isElementSelected(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.isSelected();
        } catch (Exception e) {
            LogsManager.error("Failed to check selection state for: " + locator);
            return false;
        }
    }

    public String getAttribute(By locator, String attributeName) {
        try {
            WebElement element = waitsManager.fluentWait().until(d -> d.findElement(locator));
            return element.getAttribute(attributeName);
        } catch (Exception e) {
            LogsManager.error("Failed to get attribute '" + attributeName + "' from: " + locator);
            throw new RuntimeException("Failed to get attribute", e);
        }
    }

    public String getElementText(By locator) {
        try {
            return waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(element);
                String text = element.getText();
                return text == null ? "" : text;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to get text from element: " + locator + " - " + e.getMessage());
            takeScreenshot("getText-" + sanitizeLocatorName(locator));
            return "";
        }
    }

    public List<String> getElementsText(By locator) {
        try {
            return waitsManager.fluentWait().until(d -> {
                List<WebElement> elements = d.findElements(locator);
                List<String> texts = new ArrayList<>();
                for (WebElement element : elements) {
                    scrollToElement(element); // تم الإصلاح: يعمل Scroll للعنصر الحالي في الـ Loop
                    String text = element.getText();
                    if (text != null && !text.isEmpty()) {
                        texts.add(text);
                    }
                }
                return texts;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to get texts from elements: " + locator);
            return Collections.emptyList();
        }
    }

    public ElementActions hoverOverElement(By locator) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(element);
                new Actions(d).moveToElement(element).perform();
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to hover over element: " + locator);
            takeScreenshot("hover-" + sanitizeLocatorName(locator));
            throw e;
        }
        return this;
    }

    public ElementActions selectFromDropdownByVisibleText(By locator, String visibleText) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(element);
                new Select(element).selectByVisibleText(visibleText);
                LogsManager.info("Selected '" + visibleText + "' from dropdown: " + locator);
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to select dropdown by text: " + visibleText);
            takeScreenshot("selectDropdown-" + sanitizeLocatorName(locator));
            throw e;
        }
        return this;
    }

    // تمرير WebElement مباشرة أسرع ويمنع البحث المزدوج
    public void scrollToElement(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior:'auto',block:'center',inline:'center'})",
                    element
            );
        } catch (Exception ignored) {
        }
    }

    public void scrollToElement(By locator) {
        try {
            scrollToElement(driver.findElement(locator));
        } catch (Exception ignored) {
        }
    }

    // تنظيف اسم الـ Locator من الرموز الممنوعة في نظام الملفات قبل حفظ الصورة
    private String sanitizeLocatorName(By locator) {
        return locator.toString().replaceAll("[^a-zA-Z0-9_-]", "_");
    }

    private void takeScreenshot(String name) {
        try {
            if (driver != null) {
                ScreenShotsManager.takeFullPageScreenshot(driver, name);
            }
        } catch (Exception ex) {
            LogsManager.error("Failed to capture screenshot: " + ex.getMessage());
        }
    }

    public boolean isElementVisible(By locator) {
        try {
            return waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(element);
                return element.isDisplayed();
            });
        } catch (Exception e) {
            return false;
        }
    }

    public int getElementsCount(By locator) {
        try {
            return driver.findElements(locator).size();
        } catch (Exception e) {
            LogsManager.error("Failed to count elements for: " + locator);
            return 0;
        }
    }

    public void destroyObstacles() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("var toasts = document.querySelectorAll('.ngx-toastr, .toast'); toasts.forEach(function(toast) { toast.remove(); });");
        } catch (Exception ignored) {
        }
    }

    public String getToastMessageAndDestroyIt() {
        By toastLocator = By.cssSelector(".toast-message");
        try {
            hoverOverElement(toastLocator);
            String toastText = waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(toastLocator);
                String text = element.getText();
                return (text != null && !text.isEmpty()) ? text : null;
            });
            destroyObstacles();
            return toastText;
        } catch (Exception e) {
            LogsManager.error("Failed to capture toast message: " + e.getMessage());
            takeScreenshot("ToastCaptureFailure");
            return "";
        }
    }

    public ElementActions clickElementRaw(By locator) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(element);
                element.click();
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to raw click element: " + locator);
            takeScreenshot("rawClickElement-" + sanitizeLocatorName(locator));
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click()", driver.findElement(locator));
            } catch (Exception jsException) {
                throw e;
            }
        }
        return this;
    }


    private static final ThreadLocal<String> ferpTabHandle = new ThreadLocal<>();
    private static final ThreadLocal<String> posTabHandle = new ThreadLocal<>();

    @Step("Open POS in a new browser tab")
    public void openPosInNewTab() {
        // 1. حفظ معرّف تبويب FERP الحالي
        ferpTabHandle.set(driver.getWindowHandle());

        // 2. فتح تبويب جديد والانتقال إليه تلقائياً
        driver.switchTo().newWindow(WindowType.TAB);
        posTabHandle.set(driver.getWindowHandle());

        // 3. قراءة رابط الـ POS من enviroment.properties
        String posUrl = PropertyReader.getPropertyOrDefault("basePOSUrl", "http://localhost:42001");
        driver.get(posUrl);

        LogsManager.info("✅ Opened POS in new tab: " + posUrl);
    }

    @Step("Switch to FERP tab")
    public void switchToFerpTab() {
        String handle = ferpTabHandle.get();
        if (handle == null) {
            throw new IllegalStateException("❌ FERP tab handle is not saved yet.");
        }
        driver.switchTo().window(handle);
        LogsManager.info("🔄 Switched back to FERP tab.");
    }

    @Step("Switch to POS tab")
    public void switchToPosTab() {
        String handle = posTabHandle.get();
        if (handle == null) {
            throw new IllegalStateException("❌ POS tab handle is not opened yet.");
        }
        driver.switchTo().window(handle);
        LogsManager.info("🔄 Switched to POS tab.");
    }

    // يفضّل استدعاؤها في tearDown بعد quitDriver لتنظيف الذاكرة بين الكلاسات
    public static void clearTabHandles() {
        ferpTabHandle.remove();
        posTabHandle.remove();
    }
}