package qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page Object for "Checkout: Your Information" (/checkout-step-one.html). */
public class CheckoutInfoPage extends BasePage {

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
        waitForUrl("/checkout-step-one.html");
    }

    public CheckoutOverviewPage continueWith(String firstName, String lastName, String postalCode) {
        fill(firstName, lastName, postalCode);
        return new CheckoutOverviewPage(driver);
    }

    public CheckoutInfoPage continueExpectingError(String firstName, String lastName, String postalCode) {
        fill(firstName, lastName, postalCode);
        return this;
    }

    public String getErrorMessage() {
        return textOf(errorMessage);
    }

    private void fill(String firstName, String lastName, String postalCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
        click(continueButton);
    }
}
