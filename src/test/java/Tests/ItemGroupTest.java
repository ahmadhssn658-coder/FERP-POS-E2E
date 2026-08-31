package Tests;

import FERP.pages.HomePage;
import FERP.pages.ItemGroupPage;
import FERP.pages.LoginPage;
import FERP.pages.SettingPage;
import FERP.utils.DatabaseHelper;
import FERP.utils.dataReader.ExcelReader;
import FERP.utils.logs.LogsManager;
import org.testng.annotations.Test;

import java.util.List;

public class ItemGroupTest extends BaseTest {

    @Test
    public void addItemGroupsTest() throws Exception {

        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();

        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemGroupPage();

        ItemGroupPage groupPage =
                new ItemGroupPage(guiDriver);

        List<String[]> groups = ExcelReader.getGroups(
                "FERP_E2E_Data.xlsx",
                "Groups"
        );

        for (String[] group : groups) {

            String name = group[0];
            String foreignName = group[1];

            groupPage
                    .addItemGroup(name, foreignName)
                    .getSuccessfullyMessage();
        }
    }
}

