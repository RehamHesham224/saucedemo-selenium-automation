package qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/** Page Object for the cart (/cart.html). */
public class CartPage extends BasePage {

    private final By itemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
        // Without this wait, the test could read item names from the PREVIOUS page while it is unloading
        waitForUrl("/cart.html");
    }

    public List<String> getItemNames() {
        return textsOf(itemNames);
    }

    public CheckoutInfoPage checkout() {
        click(checkoutButton);
        return new CheckoutInfoPage(driver);
    }
}
