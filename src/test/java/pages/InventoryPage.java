package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {

    // private final WebDriver driver;

    private final By pageHeading = By.className("title");

    private final By products = By.className("inventory_item");

    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");

    private final By removeBackpack = By.id("remove-sauce-labs-backpack");

    private final By cartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getPageHeading() {
        return getText(pageHeading);
    }

    public int getProductCount() {

        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(products)).size();
    }

    public void addBackpackToCart() {
        click(addBackpack);
    }

    public void removeBackpackFromCart() {
        click(removeBackpack);
    }

    public int getCartCount() {
        return Integer.parseInt(getText(cartBadge));
    }

    public boolean isCartEmpty() {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(cartBadge));
    }
}