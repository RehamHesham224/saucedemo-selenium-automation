package qa.saucedemo.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import qa.saucedemo.base.BaseTest;
import qa.saucedemo.pages.CheckoutCompletePage;
import qa.saucedemo.pages.CheckoutInfoPage;
import qa.saucedemo.pages.CheckoutOverviewPage;

import java.math.BigDecimal;

import static org.testng.Assert.assertEquals;
import static qa.saucedemo.utils.TestData.BACKPACK;
import static qa.saucedemo.utils.TestData.BIKE_LIGHT;
import static qa.saucedemo.utils.TestData.BOLT_TSHIRT;

public class CheckoutTests extends BaseTest {

    @Test(description = "TC-13: End-to-end purchase: login, add to cart, checkout, confirm order")
    public void completePurchaseEndToEnd() {
        CheckoutCompletePage complete = loginAsStandardUser()
                .addToCart(BACKPACK)
                .openCart()
                .checkout()
                .continueWith("Reham", "Hesham", "35511")
                .finish();

        assertEquals(complete.getHeader(), "Thank you for your order!");
    }

    @DataProvider(name = "missingCustomerInfo")
    public Object[][] missingCustomerInfo() {
        return new Object[][]{
                {"", "Hesham", "35511", "Error: First Name is required"},
                {"Reham", "", "35511", "Error: Last Name is required"},
                {"Reham", "Hesham", "", "Error: Postal Code is required"},
        };
    }

    @Test(dataProvider = "missingCustomerInfo", description = "TC-14..16: Checkout blocks missing customer details")
    public void checkoutRequiresCustomerInfo(String first, String last, String zip, String expectedError) {
        CheckoutInfoPage info = loginAsStandardUser()
                .addToCart(BACKPACK)
                .openCart()
                .checkout()
                .continueExpectingError(first, last, zip);

        assertEquals(info.getErrorMessage(), expectedError);
    }

    @Test(description = "TC-17: Order math is correct: item total = sum of prices, total = item total + tax")
    public void orderTotalsAreCalculatedCorrectly() {
        CheckoutOverviewPage overview = loginAsStandardUser()
                .addToCart(BACKPACK)
                .addToCart(BIKE_LIGHT)
                .addToCart(BOLT_TSHIRT)
                .openCart()
                .checkout()
                .continueWith("Reham", "Hesham", "35511");

        BigDecimal sumOfPrices = overview.getItemPrices().stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        assertEquals(overview.getItemTotal(), sumOfPrices, "Item total should equal the sum of item prices");
        assertEquals(overview.getTotal(), overview.getItemTotal().add(overview.getTax()), "Total should equal item total + tax");
    }
}
