package qa.saucedemo.tests;

import org.testng.annotations.Test;
import qa.saucedemo.base.BaseTest;
import qa.saucedemo.pages.InventoryPage;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.testng.Assert.assertEquals;

/**
 * Pattern used here: read what the page shows, sort a COPY of it ourselves,
 * and check the page was already in that order.
 */
public class ProductSortingTests extends BaseTest {

    @Test(description = "TC-07: Sort by price, low to high")
    public void sortByPriceLowToHigh() {
        InventoryPage inventory = loginAsStandardUser().sortBy("lohi");

        List<BigDecimal> shown = inventory.getProductPrices();
        List<BigDecimal> expected = shown.stream().sorted().toList();
        assertEquals(shown, expected, "Prices are not in ascending order");
    }

    @Test(description = "TC-08: Sort by price, high to low")
    public void sortByPriceHighToLow() {
        InventoryPage inventory = loginAsStandardUser().sortBy("hilo");

        List<BigDecimal> shown = inventory.getProductPrices();
        List<BigDecimal> expected = shown.stream().sorted(Comparator.reverseOrder()).toList();
        assertEquals(shown, expected, "Prices are not in descending order");
    }

    @Test(description = "TC-09: Sort by name, Z to A")
    public void sortByNameZToA() {
        InventoryPage inventory = loginAsStandardUser().sortBy("za");

        List<String> shown = inventory.getProductNames();
        List<String> expected = shown.stream().sorted(Comparator.reverseOrder()).toList();
        assertEquals(shown, expected, "Names are not in Z to A order");
    }
}
