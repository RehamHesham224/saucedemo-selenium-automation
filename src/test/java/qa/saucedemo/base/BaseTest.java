package qa.saucedemo.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import qa.saucedemo.pages.InventoryPage;
import qa.saucedemo.pages.LoginPage;
import qa.saucedemo.utils.ScreenshotUtil;
import qa.saucedemo.utils.TestData;

import java.time.Duration;
import java.util.Map;

/**
 * Every test class extends BaseTest.
 * It opens a fresh Chrome before EACH test and closes it after, so tests never affect each other.
 */
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Run without a visible window when started with: mvnw test -Dheadless=true
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1366,900", "--incognito");

        // Stop Chrome's password pop-ups from covering the page during tests
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false));

        // Selenium Manager downloads the matching chromedriver automatically
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver == null) {
            return;
        }
        // Take the screenshot BEFORE closing the browser, otherwise there is nothing to capture
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
        }
        driver.quit();
    }

    /** Shortcut used by most tests: open the site and log in as the standard user. */
    protected InventoryPage loginAsStandardUser() {
        return new LoginPage(driver)
                .open()
                .loginAs(TestData.STANDARD_USER, TestData.PASSWORD);
    }
}
