package qa.saucedemo.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import qa.saucedemo.base.BaseTest;
import qa.saucedemo.pages.InventoryPage;
import qa.saucedemo.pages.LoginPage;
import qa.saucedemo.utils.TestData;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTests extends BaseTest {

    @Test(description = "TC-01: A valid user logs in and lands on the Products page")
    public void validUserCanLogIn() {
        InventoryPage inventory = loginAsStandardUser();

        assertEquals(inventory.getTitle(), "Products");
        assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"), "URL after login: " + driver.getCurrentUrl());
    }

    /**
     * Data-driven test: ONE test method, run once per row below.
     * Each row = username, password, the exact error the site should show.
     */
    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return new Object[][]{
                {TestData.LOCKED_OUT_USER, TestData.PASSWORD, "Epic sadface: Sorry, this user has been locked out."},
                {TestData.STANDARD_USER, "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
                {"", TestData.PASSWORD, "Epic sadface: Username is required"},
                {TestData.STANDARD_USER, "", "Epic sadface: Password is required"},
        };
    }

    @Test(dataProvider = "invalidLogins", description = "TC-02..05: Invalid logins are rejected with the right message")
    public void invalidLoginShowsError(String username, String password, String expectedError) {
        LoginPage login = new LoginPage(driver).open().loginExpectingError(username, password);

        assertEquals(login.getErrorMessage(), expectedError);
        assertTrue(login.isDisplayed(), "User should stay on the login page");
    }

    @Test(description = "TC-06: A logged-in user can log out and returns to the login page")
    public void userCanLogOut() {
        LoginPage login = loginAsStandardUser().logout();

        assertTrue(login.isDisplayed(), "Login button should be visible after logout");
        assertEquals(driver.getCurrentUrl(), TestData.BASE_URL);
    }
}
