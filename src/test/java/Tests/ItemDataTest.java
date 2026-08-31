package Tests;

import FERP.pages.HomePage;
import FERP.pages.ItemDataPage;
import FERP.pages.LoginPage;
import FERP.pages.SettingPage;
import FERP.utils.DatabaseHelper;
import FERP.utils.dataReader.ExcelReader;
import FERP.utils.logs.LogsManager;
import org.testng.annotations.Test;

import java.util.List;

public class ItemDataTest extends BaseTest{

    @Test
    public void addItemDataTest() throws Exception {
        LogsManager.info("Start addItemDataTest");
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemDataPage = new ItemDataPage(guiDriver);
        List<String[]> items = ExcelReader.getItems(
                "FERP_E2E_Data.xlsx",
                "Items"
        );

        for (String[] item : items) {

            String name = item[0];
            String itemCode = item[1];
            String foreignName = item[2];
            String groupName = item[3];
            String unitName = item[4];
            String description = item[5];
            String minQuantity = item[6];
            String maxRequest = item[7];
            String purchaseQuantity = item[8];
            String gtin = item[9];
            String hsn = item[10];

            itemDataPage.createItem(
                    name,
                    itemCode,
                    foreignName,
                    groupName,
                    description,
                    minQuantity,
                    maxRequest,
                    purchaseQuantity,
                    gtin,
                    hsn
            ).addItemUnit(unitName)
                    .saveItem();

        }
    }

    }

