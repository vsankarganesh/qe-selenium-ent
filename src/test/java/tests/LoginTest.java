package tests;

import org.testng.Assert;

import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.InventoryPage;
import pages.LoginPage;
import testdata.LoginDataProvider;

public class LoginTest extends BaseTest {

    @Test
    public void verifyTitle() {
        String baseUrl = ConfigReader.getInstance().getProperty("base.url");

        getDriver().get(baseUrl);

        Assert.assertEquals(getDriver().getTitle(), "Swag Labs");
    }

    @Test
    public void verifyUrl() {
        String baseUrl = ConfigReader.getInstance().getProperty("base.url");
        getDriver().get(baseUrl);
        Assert.assertEquals(getDriver().getCurrentUrl(),
                "https://www.saucedemo.com/");
    }

    @Test(
        dataProvider = "validUsers", 
        dataProviderClass = LoginDataProvider.class
    )
    public void verifySuccessfulLogin(String username, String password) {

        getDriver().get(ConfigReader.getInstance().getProperty("base.url"));

        LoginPage loginPage = new LoginPage(getDriver());

        InventoryPage inventoryPage = loginPage.login(username, password);

        Assert.assertEquals(inventoryPage.getPageHeading(), "Products");
    }

}