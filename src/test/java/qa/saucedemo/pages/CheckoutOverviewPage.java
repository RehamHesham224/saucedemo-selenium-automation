package qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;
import java.util.List;

/** Page Object for "Checkout: Overview" (/checkout-step-two.html). */
public class CheckoutOverviewPage extends BasePage {

    private final By itemPrices = By.cssSelector("[data-test='inventory-item-price']");
    private final By itemTotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
        waitForUrl("/checkout-step-two.html");
    }

    public List<BigDecimal> getItemPrices() {
        return textsOf(itemPrices).stream().map(BasePage::money).toList();
    }

    public BigDecimal getItemTotal() {
        return money(textOf(itemTotalLabel));
    }

    public BigDecimal getTax() {
        return money(textOf(taxLabel));
    }

    public BigDecimal getTotal() {
        return money(textOf(totalLabel));
    }

    public CheckoutCompletePage finish() {
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }
}
