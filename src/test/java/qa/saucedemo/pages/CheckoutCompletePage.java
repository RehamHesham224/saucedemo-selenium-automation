package qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page Object for "Checkout: Complete!" (/checkout-complete.html). */
public class CheckoutCompletePage extends BasePage {

    private final By header = By.cssSelector("[data-test='complete-header']");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
        waitForUrl("/checkout-complete.html");
    }

    public String getHeader() {
        return textOf(header);
    }
}
