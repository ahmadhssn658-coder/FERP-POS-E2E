package FERP.pages;

import FERP.driver.GUIDriver;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class postingDocumentsToAccountsLinkPage {
    private final GUIDriver driver;

    public postingDocumentsToAccountsLinkPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators
    private final By unpostedOperationsCount = By.xpath("//div[contains(@class, 'operations') and contains(normalize-space(.), 'Unposted Operations')]//span");
    private final By transferBtn = By.xpath("//div[contains(@class, 'operations-section')]//button[.//span[contains(@class, 'btn-operation') and normalize-space()='Transfer']]");
    private final By warehouseReceiptBtn = By.xpath("//div[contains(@class, 'operations-section')]//button[.//span[contains(@class, 'btn-operation') and normalize-space()='Warehouse Receipt']]");
    private final By warehouseOpeningBalanceBtn = By.xpath("//div[contains(@class, 'operations-section')]//button[.//span[contains(@class, 'btn-operation') and normalize-space()='Warehouse Opening Balance']]");
    private final By purchaseReturnsBtn = By.xpath("//div[contains(@class, 'operations-section')]//button[.//span[contains(@class, 'btn-operation') and normalize-space()='Purchase Returns']]");
    private final By viewEntryBtn = By.xpath("//a[@ng-click='openViewEntryModal(item)']");
    private final By totalDebit = By.xpath("(//td[@colspan='3' and contains(@style, 'height:29px')])[last()]");
    private final By totalCredit = By.xpath("(//td[@colspan='5' and contains(@style, 'height:29px')])[last()]");
    private final By debitAmountForPurchaseReturn = By.xpath("(//td[@colspan='3' and contains(@style, 'width:142px') and normalize-space()!=''])[last()]");
    private final By creditAmountForPurchaseReturn = By.xpath("(//td[@colspan='5' and contains(@style, 'width:143px') and normalize-space()!=''])[last()]");
    private final By closeModalBtn = By.xpath("//input[@type='button' and @ng-click='cancel()' and contains(@class, 'btn-warning')]");
    private final By postCheckBox = By.xpath("//input[@ng-model='item.Checked']/following-sibling::span");
    private final By successToast = By.xpath("//div[contains(@class, 'toast-success')]//div[@class='toast-message']");
    private final By postBTN = By.xpath("//span[contains(@class, 'caption-subject')]//input[@type='submit' and contains(@class, 'btn-success') and contains(@ng-if, 'PostOrUnpost == 1')]");

    // Actions
    @Step("Posting Documents To Accounts and Check the entry")
    public postingDocumentsToAccountsLinkPage postingDocumentsToAccountsLinkPage() throws InterruptedException {
        driver.element().clickElement(unpostedOperationsCount);
        Thread.sleep(2000); // Wait for available unposted operation tabs to render

        int postedTypes = 0;

        // 1. Transfer
        if (isElementPresent(transferBtn)) {
            processDocumentPosting(transferBtn, "Transfer", this::verifyEntryIsBalanced);
            postedTypes++;
        } else {
            LogsManager.info("ℹ️ Transfer tab is not present. Skipping Transfer posting.");
        }

        // 2. Warehouse Receipt
        if (isElementPresent(warehouseReceiptBtn)) {
            processDocumentPosting(warehouseReceiptBtn, "Warehouse Receipt", this::verifyEntryIsBalanced);
            postedTypes++;
        } else {
            LogsManager.info("ℹ️ Warehouse Receipt tab is not present. Skipping Warehouse Receipt posting.");
        }

        // 3. Purchase Returns
        if (isElementPresent(purchaseReturnsBtn)) {
            processDocumentPosting(purchaseReturnsBtn, "Purchase Returns", this::verifyEntryIsBalancedForPurchaseReturn);
            postedTypes++;
        } else {
            LogsManager.info("ℹ️ Purchase Returns tab is not present. Skipping Purchase Returns posting.");
        }

        Assert.assertTrue(postedTypes > 0, "No unposted document tabs were found, so nothing was posted or verified!");
        return this;
    }

    private boolean isElementPresent(By locator) {
        try {
            List<WebElement> elements = driver.get().findElements(locator);
            return !elements.isEmpty() && elements.get(0).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Verify entry and post document: {1}")
    private void processDocumentPosting(By documentTabBtn, String documentName, ThrowingRunnable entryVerifier) throws InterruptedException {
        driver.element().clickElement(documentTabBtn);
        Thread.sleep(2000);

        driver.element().clickElement(viewEntryBtn);
        Thread.sleep(3000);

        entryVerifier.run();
        Thread.sleep(2000);

        driver.element().clickElement(closeModalBtn);
        Thread.sleep(2000);

        driver.element().clickElement(postCheckBox);
        driver.element().clickElement(postBTN);
        verifyPostSuccessToast(documentName);
        Thread.sleep(3000);
    }

    @FunctionalInterface
    private interface ThrowingRunnable {
        void run() throws InterruptedException;
    }

    @Step("Verify Success Toast Message After Posting: {0}")
    public postingDocumentsToAccountsLinkPage verifyPostSuccessToast(String operationName) {
        String actualMessage = driver.element().getElementText(successToast).trim();
        LogsManager.info("✅ [" + operationName + "] Toast Message: " + actualMessage);
        Allure.step(operationName + " Post Toast: " + actualMessage);

        Assert.assertEquals(
                actualMessage,
                "Operation successfully performed",
                "❌ فشل ترحيل (" + operationName + ") أو لم تظهر رسالة النجاح!"
        );
        return this;
    }

    @Step("Verify Journal Entry is Balanced (Debit == Credit)")
    public postingDocumentsToAccountsLinkPage verifyEntryIsBalanced() {
        String debitText = driver.element().getElementText(totalDebit).replace(",", "").trim();
        String creditText = driver.element().getElementText(totalCredit).replace(",", "").trim();

        double debit = Double.parseDouble(debitText);
        double credit = Double.parseDouble(creditText);

        LogsManager.info(String.format("📊 Entry Check -> Debit: %.2f | Credit: %.2f", debit, credit));
        Allure.step(String.format("Debit: %.2f | Credit: %.2f", debit, credit));

        Assert.assertTrue(debit > 0, "❌ Total Debit should be greater than 0!");
        Assert.assertEquals(debit, credit, 0.01,
                String.format("❌ Journal Entry is NOT balanced! Debit: %.2f != Credit: %.2f", debit, credit));

        return this;
    }

    @Step("Verify Journal Entry is Balanced (Debit == Credit) For Purchase Return")
    public postingDocumentsToAccountsLinkPage verifyEntryIsBalancedForPurchaseReturn() {
        String debitText = driver.element().getElementText(debitAmountForPurchaseReturn).replace(",", "").trim();
        String creditText = driver.element().getElementText(creditAmountForPurchaseReturn).replace(",", "").trim();

        double debit = Double.parseDouble(debitText);
        double credit = Double.parseDouble(creditText);

        LogsManager.info(String.format("📊 Entry Check -> Debit: %.2f | Credit: %.2f", debit, credit));
        Allure.step(String.format("Debit: %.2f | Credit: %.2f", debit, credit));

        Assert.assertTrue(debit > 0, "❌ Total Debit should be greater than 0!");
        Assert.assertEquals(debit, credit, 0.01,
                String.format("❌ Journal Entry is NOT balanced! Debit: %.2f != Credit: %.2f", debit, credit));

        return this;
    }
}