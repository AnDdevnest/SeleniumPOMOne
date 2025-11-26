package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseTest;
import Pages.InventoryPage;

public class LoginTest extends BaseTest {

    @Test(description = "Verify successful login and redirection to inventory page")
    public void testSuccessfulLogin() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isLoaded(), "User was not successfully logged in and redirected to inventory page.");
    }
}
