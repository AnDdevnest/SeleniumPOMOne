package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isItemInCart(String itemName) {
        // Find the item in the cart by its name
        return driver.findElements(By.xpath("//div[@class='inventory_item_name' and text()='" + itemName + "']")).size() > 0;
    }
}
