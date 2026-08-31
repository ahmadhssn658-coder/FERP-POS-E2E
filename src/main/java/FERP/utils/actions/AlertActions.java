package FERP.utils.actions;

import FERP.utils.WaitsManager;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WaitsManager waitsManager;

    public AlertActions(WebDriver driver) {
        this.waitsManager = new WaitsManager(driver);
    }

    public void acceptAlert() {
        waitsManager.fluentWait().until(d -> {
            try {
                d.switchTo().alert().accept();
                LogsManager.info("✅ Alert accepted successfully.");
                return true;
            } catch (Exception e) {
                LogsManager.error("❌ Failed to accept alert: " + e.getMessage());
                return false;
            }
        });
    }

    public void dismissAlert() {
        waitsManager.fluentWait().until(d -> {
            try {
                d.switchTo().alert().dismiss();
                LogsManager.info("✅ Alert dismissed successfully.");
                return true;
            } catch (Exception e) {
                LogsManager.error("❌ Failed to dismiss alert: " + e.getMessage());
                return false;
            }
        });
    }

    public String getAlertText() {
        return waitsManager.fluentWait().until(d -> {
            try {
                String text = d.switchTo().alert().getText();
                return (text != null && !text.isEmpty()) ? text : null;
            } catch (Exception e) {
                LogsManager.error("❌ Failed to get text from alert: " + e.getMessage());
                return null;
            }
        });
    }

    public void typeInAlert(String text) {
        waitsManager.fluentWait().until(d -> {
            try {
                d.switchTo().alert().sendKeys(text);
                LogsManager.info("✅ Typed text in alert: " + text);
                return true;
            } catch (Exception e) {
                LogsManager.error("❌ Failed to type in alert: " + e.getMessage());
                return false;
            }
        });
    }
}