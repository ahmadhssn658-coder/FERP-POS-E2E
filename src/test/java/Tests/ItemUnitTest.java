package Tests;

import FERP.driver.GUIDriver;
import FERP.pages.HomePage;
import FERP.pages.LoginPage;
import FERP.pages.SettingPage;
import FERP.pages.itemUnitPage;
import FERP.utils.DatabaseHelper;
import FERP.utils.dataReader.ExcelReader;
import org.testng.annotations.Test;

import java.util.List;

public class ItemUnitTest extends BaseTest {

    @Test
    public void testAddWeightedUnits() throws Exception {

        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();

        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemUnitPage();

        itemUnitPage unitPage = new itemUnitPage(guiDriver);

        List<String[]> units = ExcelReader.getUnits("FERP_E2E_Data.xlsx", "Units");

        for (String[] unit : units) {

            String name = unit[0];
            String foreignName = unit[1];
            String code = unit[2];

            unitPage.addWeightedUnit(name, code, foreignName);

        }
    }
}

