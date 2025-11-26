package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseTest;
import Pages.CartPage;
import Pages.InventoryPage;

public class CartTest extends BaseTest {
    
    @Test(description = "Add 'Sauce Labs Bolt T-Shirt' to cart and verify")
    public void testAddToCartBoltTShirt() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.clickAddToCartFleeceJkt();
        inventoryPage.clickShoppingCart();
        
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Fleece Jacket"), "The 'Sauce Labs Fleece Jacket' was not found in the cart.");
    
        try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
				e.printStackTrace();
		}
    
    }
}
