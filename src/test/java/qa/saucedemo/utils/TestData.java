package qa.saucedemo.utils;

/**
 * Test data in one place. If the site changes a value, you fix it here only.
 * These are the public demo accounts printed on the saucedemo.com login page.
 */
public final class TestData {

    private TestData() {
    }

    public static final String BASE_URL = "https://www.saucedemo.com/";

    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PASSWORD = "secret_sauce";

    public static final String BACKPACK = "Sauce Labs Backpack";
    public static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    public static final String BOLT_TSHIRT = "Sauce Labs Bolt T-Shirt";
}
