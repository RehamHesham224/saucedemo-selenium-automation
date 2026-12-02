package qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.math.BigDecimal;
import java.util.List;

/** Page Object for the products list (/inventory.html). */
public class InventoryPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By productNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By productPrices = By.cssSelector("[data-test='inventory-item-price']");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
        waitForUrl("/inventory.html");
    }

    public String getTitle() {
        return textOf(pageTitle);
    }

    /**
     * XPath that starts from the product NAME, climbs up to that product's card,
     * then finds the card's button. Works for any product, so one method covers all of them.
     */
    private By buttonForProduct(String productName) {
        return By.xpath("//div[@data-test='inventory-item-name' and normalize-space()='" + productName + "']"
                + "/ancestor::div[@data-test='inventory-item']//button");
    }

    public InventoryPage addToCart(String productName) {
        click(buttonForProduct(productName));
        return this;
    }

    public InventoryPage removeFromCart(String productName) {
        click(buttonForProduct(productName));
        return this;
    }

    public String getButtonText(String productName) {
        return textOf(buttonForProduct(productName));
    }

    /** The red badge on the cart icon. It disappears completely when the cart is empty. */
    public int getCartCount() {
        return isPresent(cartBadge) ? Integer.parseInt(textOf(cartBadge)) : 0;
    }

    /** Values on the site: "az", "za", "lohi", "hilo". */
    public InventoryPage sortBy(String optionValue) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)))
                .selectByValue(optionValue);
        return this;
    }

    public List<String> getProductNames() {
        return textsOf(productNames);
    }

    public List<BigDecimal> getProductPrices() {
        return textsOf(productPrices).stream().map(BasePage::money).toList();
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(menuButton); 
        click(logoutLink); // click() waits until the slide-out menu has finished opening
        return new LoginPage(driver);
    }
}
