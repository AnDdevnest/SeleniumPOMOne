package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage {
    private WebDriver driver;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartLink;
    
    // Using a more specific selector for the "Sauce Labs Bolt T-Shirt"
//Selecting 'add-to-cart-sauce-labs-fleece-jacket'
    private static final String FleeceJkt = "add-to-cart-sauce-labs-fleece-jacket";
    
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickAddToCartFleeceJkt() {
        driver.findElement(By.id(FleeceJkt)).click();
    }

    public void clickShoppingCart() {
        shoppingCartLink.click();
    }
    
    // Optional: add a method to check if the inventory page is loaded
    public boolean isLoaded() {
        return driver.getTitle().equals("Swag Labs");
              
    }
}
