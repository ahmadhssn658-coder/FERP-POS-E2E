package Tests;

import FERP.RetryAnalyzer;
import FERP.pages.HomePage;
import FERP.pages.postingDocumentsToAccountsLinkPage;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("FERP End-to-End Business Cycle")
public class T05_AccountingAndPostingTests extends BaseTest {

    @Test(priority = 1, retryAnalyzer = RetryAnalyzer.class)
    @Feature("Accounting & Journal Entries")
    @Story("Unposted Operations & Entry Balance Validation")
    @Description("Verify opening Posting Documents To Accounts and validating that Debit equals Credit for Transfer, Warehouse Receipt, and Purchase Returns.")
    public void verifyUnpostedOperationsJournalEntries() throws InterruptedException {
        HomePage homePage = new HomePage(guiDriver);
        homePage.goToPostingDocumentsToAccounts();

        postingDocumentsToAccountsLinkPage postingPage = new postingDocumentsToAccountsLinkPage(guiDriver);
        postingPage.postingDocumentsToAccountsLinkPage();
    }
}