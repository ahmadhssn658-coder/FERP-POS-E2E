package Tests;

import FERP.pages.HomePage;
import FERP.pages.ItemDataPage;
import FERP.driver.GUIDriver;
import FERP.pages.LoginPage;
import FERP.pages.SettingPage;
import FERP.utils.DatabaseHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ItemBusinessLogicTests extends BaseTest {


    @Test
    public void testGeneralItemLogic() throws Exception {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterUsernameAndPassword()
                .clickLoginButton();
        DatabaseHelper.enableModules();
        getDriver().navigate().refresh();
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemPage = new ItemDataPage(guiDriver);
        itemPage.clickAddItemButton();

        // الخطوة: اختيار الصنف العام
        itemPage.checkGeneralItem(); // افترض أنك أنشأت دالة للضغط على خيار General Item

        // التحقق: الخيارات الأخرى معطلة
        Assert.assertTrue(itemPage.isManufacturingItemDisabled(), "خيار التصنيع لم يتم تعطيله");
        Assert.assertTrue(itemPage.isSemiFinishedDisabled(), "خيار النصف مصنع لم يتم تعطيله");
        Assert.assertTrue(itemPage.isConsumptionItemDisabled(), "الخيار الاستهلاكي لم يتم تعطيله");

        // التحقق: ظهور تبويب البدائل
        Assert.assertTrue(itemPage.isAlternativeItemsTabDisplayed(), "تبويب Alternative Items لم يظهر");
    }

    @Test
    public void testManufacturingItemLogic() throws Exception {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterUsernameAndPassword()
                .clickLoginButton();
        DatabaseHelper.enableModules();
        getDriver().navigate().refresh();
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemPage = new ItemDataPage(guiDriver);
        itemPage.clickAddItemButton();

        // الخطوة: اختيار صنف تصنيع
        itemPage.checkManufacturerItem();

        // التحقق: الخيارات الأخرى معطلة
        Assert.assertTrue(itemPage.isGeneralItemDisabled(), "خيار الصنف العام لم يتم تعطيله");
        Assert.assertTrue(itemPage.isSemiFinishedDisabled(), "خيار النصف مصنع لم يتم تعطيله");
        Assert.assertTrue(itemPage.isConsumptionItemDisabled(), "الخيار الاستهلاكي لم يتم تعطيله");

        // التحقق: ظهور التبويبات الجديدة
        Assert.assertTrue(itemPage.isItemComponentsTabDisplayed(), "تبويب Item Components لم يظهر");
        Assert.assertTrue(itemPage.isSemiFinishedTabDisplayed(), "تبويب Semi-finished Items لم يظهر");
    }

    @Test
    public void testConsumptionItemLogic() throws Exception {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterUsernameAndPassword()
                .clickLoginButton();
        DatabaseHelper.enableModules();
        getDriver().navigate().refresh();
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemPage = new ItemDataPage(guiDriver);
        itemPage.clickAddItemButton();

        itemPage.checkConsumptionItem(); // افترض أنك أنشأت هذه الدالة للضغط

        Assert.assertTrue(itemPage.isGeneralItemDisabled(), "خيار الصنف العام لم يتم تعطيله");
        Assert.assertTrue(itemPage.isManufacturingItemDisabled(), "خيار التصنيع لم يتم تعطيله");
    }

    @Test
    public void testInactiveItemLogic() throws Exception {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterUsernameAndPassword()
                .clickLoginButton();
        DatabaseHelper.enableModules();
        getDriver().navigate().refresh();
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemPage = new ItemDataPage(guiDriver);
        itemPage.clickAddItemButton();

        itemPage.checkInactiveItem(); // دالة الضغط على Inactive

        Assert.assertTrue(itemPage.isDeactivationFieldsDisplayed(), "حقول سبب وتاريخ الإيقاف لم تظهر");
    }

    @Test
    public void testIncludedInMealsLogic() throws Exception {
        new LoginPage(guiDriver)
                .navigateToLoginPage()
                .enterUsernameAndPassword()
                .clickLoginButton();
        DatabaseHelper.enableModules();
        getDriver().navigate().refresh();
        HomePage homePage = new HomePage(guiDriver);
        homePage.navigateToSettingPage();
        SettingPage settingPage = new SettingPage(guiDriver);
        settingPage.goToItemDataPage();
        ItemDataPage itemPage = new ItemDataPage(guiDriver);
        itemPage.clickAddItemButton();
        itemPage.checkIncludedInMeals(); // دالة الضغط على Included In Meals

        Assert.assertTrue(itemPage.isProductGroupDisplayed(), "حقل مجموعة المنتجات لم يظهر");
    }
}