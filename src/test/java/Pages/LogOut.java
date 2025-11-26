package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogOut {

	  private WebDriver driver;
	  public By menuBtn = 	By.id("react-burger-menu-btn");
	  public By logoutBtn = By.id("logout_sidebar_link");
	  
	   public LogOut(WebDriver driver) {
	        this.driver = driver;
	    }
	    public void menuOpen() {
	        // Click the burger menu icon to open the menu
	    	        driver.findElement(menuBtn).click();
		    }
	    public void logoutClick() {
	        // Click Logout link
	    	        driver.findElement(logoutBtn).click();
		    }
}
