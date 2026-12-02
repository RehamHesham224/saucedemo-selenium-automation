package qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

/**
 * Shared helpers for every page.
 * Each helper WAITS for the element first (explicit wait), which is what makes tests stable.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        field.clear();
        field.sendKeys(text);
    }

    protected String textOf(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
    }

    /**
     * Reads the text of every matching element.
     * If the page re-draws while we read (e.g. right after sorting), Selenium throws
     * StaleElementReferenceException; we simply wait and read again.
     */
    protected List<String> textsOf(By locator) {
        return wait.until(d -> {
            try {
                List<String> texts = d.findElements(locator).stream().map(e -> e.getText().trim()).toList();
                return texts.isEmpty() ? null : texts; // null = "not ready yet, keep waiting"
            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    /** Called by each page's constructor so a page object only exists once its page has really loaded. */
    protected void waitForUrl(String urlPart) {
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /** Turns "$29.99" or "Total: $32.39" into 29.99 / 32.39. BigDecimal avoids rounding errors with money. */
    protected static BigDecimal money(String text) {
        return new BigDecimal(text.substring(text.indexOf('$') + 1).trim());
    }
}
