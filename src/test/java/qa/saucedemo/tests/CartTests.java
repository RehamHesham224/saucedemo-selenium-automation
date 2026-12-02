package qa.saucedemo.tests;

import org.testng.annotations.Test;
import qa.saucedemo.base.BaseTest;
import qa.saucedemo.pages.CartPage;
import qa.saucedemo.pages.InventoryPage;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static qa.saucedemo.utils.TestData.BACKPACK;
import static qa.saucedemo.utils.TestData.BIKE_LIGHT;

public class CartTests extends BaseTest {

    @Test(description = "TC-10: Adding items updates the cart badge and the button text")
    public void addingItemsUpdatesCartBadge() {
        InventoryPage inventory = loginAsStandardUser();
        assertEquals(inventory.getCartCount(), 0, "Cart should start empty");

        inventory.addToCart(BACKPACK).addToCart(BIKE_LIGHT);

        assertEquals(inventory.getCartCount(), 2);
        assertEquals(inventory.getButtonText(BACKPACK), "Remove");
    }

    @Test(description = "TC-11: Removing an item decreases the cart badge")
    public void removingItemUpdatesCartBadge() {
        InventoryPage inventory = loginAsStandardUser()
                .addToCart(BACKPACK)
                .addToCart(BIKE_LIGHT)
                .removeFromCart(BACKPACK);

        assertEquals(inventory.getCartCount(), 1);
        assertEquals(inventory.getButtonText(BACKPACK), "Add to cart");
    }

    @Test(description = "TC-12: The cart page lists exactly the items that were added")
    public void cartListsAddedItems() {
        CartPage cart = loginAsStandardUser()
                .addToCart(BACKPACK)
                .addToCart(BIKE_LIGHT)
                .openCart();

        assertEquals(cart.getItemNames(), List.of(BACKPACK, BIKE_LIGHT));
    }
}
