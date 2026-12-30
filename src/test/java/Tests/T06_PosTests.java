package Tests;

import FERP.pages.pos.PosSetupWizardPage;
import org.testng.annotations.Test;

public class T06_PosTests extends PosBaseTest {

    @Test(priority = 1)
    public void testPosInitialSetupAndPullSettings() throws InterruptedException {
        new PosSetupWizardPage(guiDriver)
                .completeSetupWizard("FERP", "http://localhost:8091/", "branchTest");
    }
}