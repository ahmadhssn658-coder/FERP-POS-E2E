package FERP.validations;

import FERP.driver.GUIDriver;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

/**
 * Verifies the FERP success toast that appears after saving a document.
 */
public final class SuccessToast {

    private static final String EXPECTED_MESSAGE = "Operation successfully performed";
    private static final By SUCCESS_MESSAGE = By.xpath(
            "//div[@class='toast-message' and normalize-space()='" + EXPECTED_MESSAGE + "']");

    private SuccessToast() {
    }

    @Step("Verify success message after saving: {1}")
    public static void verify(GUIDriver driver, String operationName) {
        String actualMessage = driver.element().getElementText(SUCCESS_MESSAGE).trim();
        Assert.assertEquals(actualMessage, EXPECTED_MESSAGE,
                "Success message did not appear after saving: " + operationName);
        LogsManager.info("✅ " + operationName + " saved successfully.");
    }
}
