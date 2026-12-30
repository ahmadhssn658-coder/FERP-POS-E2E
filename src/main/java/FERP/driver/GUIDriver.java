package FERP.driver;

import FERP.utils.actions.AlertActions;
import FERP.utils.actions.BrowserActions;
import FERP.utils.actions.ElementActions;
import FERP.utils.actions.FrameActions;
import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import FERP.validations.Validation;
import FERP.validations.Verification;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {

    private static final String DEFAULT_BROWSER = "EDGE";
    private static final String DEFAULT_EXECUTION_TYPE = "local";

    private final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public GUIDriver() {
        LogsManager.info("Initializing GUIDriver...");

        String browserTypeRaw = firstNonBlank(
                System.getProperty("browserType"),
                PropertyReader.getPropertyOrNull("browserType"),
                DEFAULT_BROWSER
        );

        String executionTypeRaw = firstNonBlank(
                System.getProperty("executionType"),
                PropertyReader.getPropertyOrNull("executionType"),
                DEFAULT_EXECUTION_TYPE
        );

        String browserName = browserTypeRaw.trim().toUpperCase();
        String executionType = executionTypeRaw.trim();

        System.setProperty("browserType", browserName);
        System.setProperty("executionType", executionType);

        Browser browserType;
        try {
            browserType = Browser.valueOf(browserName);
        } catch (IllegalArgumentException e) {
            LogsManager.error("Unknown browser: " + browserName + ". Using EDGE as default.");
            browserType = Browser.EDGE;
        }

        LogsManager.info("Starting driver for browser: " + browserType);

        AbstractDriver abstractDriver = browserType.getDriverFactory();
        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());

        if (driver == null) {
            throw new RuntimeException("WebDriver initialization failed. driver is null.");
        }

        driverThreadLocal.set(driver);
    }

    private static String firstNonBlank(String... values) {
        for (String v : values) {
            if (v != null && !v.trim().isEmpty()) return v;
        }
        return null;
    }

    public ElementActions element() { return new ElementActions(get()); }
    public BrowserActions browser() { return new BrowserActions(get()); }
    public FrameActions frame() { return new FrameActions(get()); }
    public AlertActions alert() { return new AlertActions(get()); }
    public Validation validation() { return new Validation(get()); }
    public Verification verify() { return new Verification(get()); }

    public WebDriver get() { return driverThreadLocal.get(); }

    public void quitDriver() {
        WebDriver d = driverThreadLocal.get();
        if (d != null) {
            try { d.quit(); }
            finally { driverThreadLocal.remove(); }
        }
    }

    public WebElement findElement(By locator) {
        return get().findElement(locator);
    }



}