package qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import qa.saucedemo.utils.TestData;

/** Page Object for https://www.saucedemo.com/ (the login screen). */
public class LoginPage extends BasePage {

    // Locators: HOW to find each element. Kept private so tests never touch them directly.
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(TestData.BASE_URL);
        return this;
    }

    /** Successful login lands on the products page, so we return that page object. */
    public InventoryPage loginAs(String username, String password) {
        submit(username, password);
        return new InventoryPage(driver);
    }

    /** Failed login stays on this page, so we return "this". */
    public LoginPage loginExpectingError(String username, String password) {
        submit(username, password);
        return this;
    }

    public String getErrorMessage() {
        return textOf(errorMessage);
    }

    /**
     * Waits up to 10 s for the login button. Checking only once would race the page:
     * right after clicking Logout, the login page may not have loaded yet.
     */
    public boolean isDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void submit(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }
}
