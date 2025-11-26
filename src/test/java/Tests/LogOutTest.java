package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LogOut;

public class LogOutTest extends BaseTest {

	@Test 
	public void testLogout() {
	//	InventoryPage inventoryPage = new InventoryPage(driver);
	    LogOut logoutPage = new LogOut(driver);
	    logoutPage.menuOpen();
	    logoutPage.logoutClick();
		
	    	}
	

}
