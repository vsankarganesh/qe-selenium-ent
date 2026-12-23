package tests;

import base.BaseTest;
import config.ConfigReader;
import pages.LoginPage;
import pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    private InventoryPage login() {

        getDriver().get(
            ConfigReader.getInstance().getProperty("base.url")
        );

        LoginPage loginPage = new LoginPage(getDriver());

        return loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void verifyProductCount() {

        InventoryPage inventoryPage = login();

        Assert.assertEquals(inventoryPage.getProductCount(), 6);
    }

    @Test
    public void verifyAddToCart() {

        InventoryPage inventoryPage = login();

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(inventoryPage.getCartCount(), 1);
    }

    @Test
    public void verifyRemoveFromCart() {

        InventoryPage inventoryPage = login();

        inventoryPage.addBackpackToCart();
        inventoryPage.removeBackpackFromCart();

        Assert.assertTrue(inventoryPage.isCartEmpty());
    }
}