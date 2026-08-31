package Tests;

import FERP.pages.*;
import FERP.utils.DatabaseHelper;
import FERP.utils.dataReader.ExcelReader;
import FERP.utils.logs.LogsManager;
import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class E2E extends  BaseTest {


//    private void addItem(ItemDataPage itemDataPage, String[] item) throws Exception {
//
//        String name = item[0];
//        String itemCode = item[1];
//        String foreignName = item[2];
//        String groupName = item[3];
//        String unitCode = item[4];
//        String description = item[5];
//        String minQuantity = item[6];
//        String maxRequest = item[7];
//        String purchaseQuantity = item[8];
//        String gtin = item[9];
//        String hsn = item[10];
//
//        itemDataPage
//                .createItem(
//                        name,
//                        itemCode,
//                        foreignName,
//                        groupName,
//                        description,
//                        minQuantity,
//                        maxRequest,
//                        purchaseQuantity,
//                        gtin,
//                        hsn
//                )
//                .addItemUnit(unitCode);
//        LogsManager.info("Added item: " + name);
//        itemDataPage
//                .saveItem();
//    }
//    @Test(priority = 1)
//    public void addItemGroupsTest() throws Exception {
//
//        HomePage homePage = new HomePage(guiDriver);
//        homePage.navigateToSettingPage();
//
//        SettingPage settingPage = new SettingPage(guiDriver);
//        settingPage.goToItemGroupPage();
//
//        ItemGroupPage groupPage =
//                new ItemGroupPage(guiDriver);
//
//        List<String[]> groups = ExcelReader.getGroups(
//                "FERP_E2E_Data.xlsx",
//                "Groups"
//        );
//
//        for (String[] group : groups) {
//
//            String name = group[0];
//            String foreignName = group[1];
//
//            groupPage
//                    .addItemGroup(name, foreignName)
//                    .getSuccessfullyMessage();
//        }
//    }
//
//
//
//    @Test(priority = 2)
//    public void testAddWeightedUnit() throws Exception {
//        SettingPage settingPage = new SettingPage(guiDriver);
//        HomePage homePage=new HomePage(guiDriver);
//        homePage.navigateToSettingPage();
//        settingPage.goToItemUnitPage();
//        itemUnitPage itemUnitPage = new itemUnitPage(guiDriver);
//        List<String[]> units = ExcelReader.getUnits(
//                "FERP_E2E_Data.xlsx",
//                "Units"
//        );
//
//        for (String[] unit : units) {
//
//            String name = unit[0];
//            String foreignName = unit[1];
//            String code = unit[2];
//
//            itemUnitPage.addWeightedUnit(
//                    name,
//                    code,
//                    foreignName
//            );
//
//
//        }
//    }
//
//    @Test(priority = 3)
//    public void addItemDataTest() throws Exception {
//
//        HomePage homePage = new HomePage(guiDriver);
//        homePage.navigateToSettingPage();
//
//        SettingPage settingPage = new SettingPage(guiDriver);
//        settingPage.goToItemDataPage();
//
//        List<String[]> items = ExcelReader.getItems(
//                "FERP_E2E_Data.xlsx",
//                "Items"
//        );
//
//        ItemDataPage itemDataPage = new ItemDataPage(guiDriver);
//
//        for (String[] item : items) {
//
//            String itemName = item[0];
//
//            Allure.step("Add Item: " + itemName, () -> {
//
//                Allure.step("Item Name: " + item[0]);
//                Allure.step("Item Code: " + item[1]);
//                Allure.step("Foreign Name: " + item[2]);
//                Allure.step("Group Name: " + item[3]);
//                Allure.step("Unit Code: " + item[4]);
//
//                addItem(itemDataPage, item);
//            });
//
//            LogsManager.info("Added item: " + itemName);
//        }
//    }
//
//
//    @Test(priority = 4)
//    public void addSemiFinishedItemsTest() throws Exception {
//        HomePage homePage = new HomePage(guiDriver);
//        homePage.navigateToSettingPage();
//
//        SettingPage settingPage = new SettingPage(guiDriver);
//        settingPage.goToItemDataPage();
//
//        ItemDataPage itemDataPage = new ItemDataPage(guiDriver);
//
//        // قراءة البيانات (سنقوم بتنظيم قراءتها قريباً)
//        List<String[]> semiFinishedItems = ExcelReader.getSemiFinished(
//                "FERP_E2E_Data.xlsx", "SemiFinished"
//        );
//
//        for (String[] item : semiFinishedItems) {
//            // إنشاء الصنف الأساسي
//            itemDataPage.createSemiFinishedItem(
//                    item[0], item[1], item[2], item[3], item[5],
//                    item[6], item[7], item[8], item[9], item[10]
//            );
//
//            // 1. إضافة الوحدة الأولى مع خياراتها (المخزنة في المصفوفة)
//            itemDataPage.addItemUnitWithOptions(
//                    item[4], "1",
//                    Boolean.parseBoolean(item[13]),
//                    Boolean.parseBoolean(item[14]),
//                    Boolean.parseBoolean(item[15]),
//                    Boolean.parseBoolean(item[16]),
//                    Boolean.parseBoolean(item[17])
//            );
//
//            // 2. إضافة الوحدة الثانية إذا كانت موجودة
//            String secondUnit = item[11];
//            String equalizer = item[12];
//            if (!secondUnit.isEmpty() && !equalizer.isEmpty()) {
//                itemDataPage.addItemUnitWithOptions(
//                        secondUnit, equalizer,
//                        Boolean.parseBoolean(item[18]),
//                        Boolean.parseBoolean(item[19]),
//                        Boolean.parseBoolean(item[20]),
//                        Boolean.parseBoolean(item[21]),
//                        Boolean.parseBoolean(item[22])
//                );
//            }
//
//            itemDataPage.saveItem();
//        }
//    }
//    @Test(priority = 5)
//    public void validateSemiFinishedItemsInDatabase() throws Exception {
//
//        List<String[]> expectedItems =
//                ExcelReader.getSemiFinished(
//                        "FERP_E2E_Data.xlsx",
//                        "SemiFinished"
//                );
//
//        List<String> actualItemNames =
//                DatabaseHelper.getItemNames();
//
//        for (String[] item : expectedItems) {
//
//            String excelItemName = item[0];
//
//            String databaseItemName = actualItemNames.stream()
//                    .filter(name ->
//                            name.trim().equalsIgnoreCase(excelItemName.trim())
//                    )
//                    .findFirst()
//                    .orElse(null);
//
//            Allure.step(
//                    "Excel Item: " + excelItemName +
//                            " | Database Item: " +
//                            (databaseItemName != null ? databaseItemName : "NOT FOUND")
//            );
//
//            Assert.assertNotNull(
//                    databaseItemName,
//                    "Item not found in database: " + excelItemName
//            );
//
//            Assert.assertEquals(
//                    databaseItemName.trim().toLowerCase(),
//                    excelItemName.trim().toLowerCase(),
//                    "Item name mismatch: " + excelItemName
//            );
//        }
//    }
//    @Test(priority = 6)
//    public void createKosharyManufacturingItemTest() throws Exception {
//
//        HomePage homePage = new HomePage(guiDriver);
//        homePage.navigateToSettingPage();
//
//        SettingPage settingPage = new SettingPage(guiDriver);
//        settingPage.goToItemDataPage();
//
//        ItemDataPage itemDataPage =
//                new ItemDataPage(guiDriver);
//
//        itemDataPage.createKoshary();
//    }
    @Test(priority = 1)
    public void addWarehouseTypesTest() throws Exception {
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();

        SettingPage settingPage = new SettingPage(guiDriver);
       settingPage.goToWarehouseTypePage();

        WarehouseTypePage typePage = new WarehouseTypePage(guiDriver);


        List<String[]> warehouseTypes = ExcelReader.getWarehouseTypes("FERP_E2E_Warehouse.xlsx", "WarehouseTypes");

        for (String[] type : warehouseTypes) {
            typePage.addWarehouseType(type[0], type[1], type[2])
                    .verifySuccessfullyMessage()
                    .cancel();
        }
    }
    @Test(priority = 2) // عدل الأولوية حسب ترتيبك
    public void addEmployeeGroupsTest() throws Exception {
        // افترض أنك قمت بإنشاء دالة للانتقال لصفحة مجموعات الموظفين من الإعدادات
        SettingPage settingPage = new SettingPage(guiDriver);
         settingPage.goToAdminstrativePageEmpGroup(); // قم باستدعاء دالة الانتقال هنا
        EmployeeGroup empGroupPage = new EmployeeGroup(guiDriver);

        List<String[]> empGroups = ExcelReader.getEmpGroups("FERP_E2E_Emp.xlsx", "EmpGroup");

        for (String[] group : empGroups) {
            String name = group[0];
            String foreignName = group[1];

            empGroupPage.addEmpGroup(name, foreignName)
                    .verifySuccessfullyMessage()
                    .cancelAddEmpGroup();

        }

        LogsManager.info("✅ All Employee Groups from Excel were added successfully.");
    }
    }

