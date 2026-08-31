package FERP.utils.actions;

import FERP.media.ScreenShotsManager;
import FERP.utils.WaitsManager;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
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

    public ElementActions clickElement(By locator) {
        try {
            waitsManager.fluentWait().until(d -> {
                destroyObstacles();
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                destroyObstacles();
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
                takeScreenshot("clickElement-" + locator.toString());
                throw e;
            }
        }
        return this;
    }

    public ElementActions clickElementByJS(By locator) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click()", driver.findElement(locator));
            LogsManager.info("JS Clicked element: " + locator);
        } catch (Exception e) {
            LogsManager.error("Failed to JS click element: " + locator + " - " + e.getMessage());
            takeScreenshot("clickElementByJS-" + locator.toString());
            throw e;
        }
        return this;
    }

    public ElementActions typeText(By locator, String text) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                element.clear();
                element.sendKeys(text);
                LogsManager.info("Typed text in element: " + locator);
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to type text in element: " + locator + " - " + e.getMessage());
            takeScreenshot("typeText-" + locator.toString());
            throw e;
        }
        return this;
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
            WebElement element = driver.findElement(locator);
            return element.getAttribute(attributeName);
        } catch (Exception e) {
            LogsManager.error("Failed to get attribute '" + attributeName + "' from: " + locator);
            throw new RuntimeException("Failed to get attribute", e);
        }
    }

    public ElementActions uploadFile(By locator, String filePath) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                String absolutePath = System.getProperty("user.dir") + File.separator + filePath;
                element.sendKeys(absolutePath);
                LogsManager.info("Uploaded file: " + absolutePath);
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to upload file: " + locator + " - " + e.getMessage());
            takeScreenshot("uploadFile-" + locator.toString());
            throw e;
        }
        return this;
    }

    public String getElementText(By locator) {
        try {
            return waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                String text = element.getText();
                return text == null ? "" : text;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to get text from element: " + locator + " - " + e.getMessage());
            takeScreenshot("getText-" + locator.toString());
            return "";
        }
    }

    public List<String> getElementsText(By locator) {
        try {
            return waitsManager.fluentWait().until(d -> {
                List<WebElement> elements = d.findElements(locator);
                List<String> texts = new ArrayList<>();
                for (WebElement element : elements) {
                    scrollToElement(locator);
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

    public List<WebElement> findElements(By locator) {
        try {
            List<WebElement> elements = driver.findElements(locator);

            LogsManager.info(
                    "Found " + elements.size() +
                            " elements: " + locator
            );

            return elements;

        } catch (Exception e) {
            LogsManager.error(
                    "Failed to find elements: " +
                            locator + " - " + e.getMessage()
            );

            takeScreenshot("findElements-" + locator.toString());
            throw e;
        }
    }

    public ElementActions hoverOverElement(By locator) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                new Actions(d).moveToElement(element).perform();
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to hover over element: " + locator);
            takeScreenshot("hover-" + locator.toString());
            throw e;
        }
        return this;
    }

    public ElementActions selectFromDropdownByVisibleText(By locator, String visibleText) {
        try {
            waitsManager.fluentWait().until(d -> {
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                new Select(element).selectByVisibleText(visibleText);
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to select dropdown by text: " + visibleText);
            takeScreenshot("selectDropdown-" + locator.toString());
            throw e;
        }
        return this;
    }

    public void scrollToElement(By locator) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'auto',block:'center',inline:'center'})",
                driver.findElement(locator)
        );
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
                scrollToElement(locator);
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
            js.executeScript("var toasts = document.querySelectorAll('.ngx-toastr'); toasts.forEach(function(toast) { toast.remove(); });");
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
                scrollToElement(locator);
                element.click();
                return true;
            });
        } catch (Exception e) {
            LogsManager.error("Failed to raw click element: " + locator);
            takeScreenshot("rawClickElement-" + locator.toString());
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click()", driver.findElement(locator));
            } catch (Exception jsException) {
                throw e;
            }
        }
        return this;
    }
}