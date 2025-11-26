package Tests;
import java.io.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.BacktoShopping;
import Pages.CartPage;
import Pages.InventoryPage;

public class BackfromCartTest extends BaseTest  {


	   @Test
	   public void clicktoGoback () {
		  
		   InventoryPage inventoryPage = new InventoryPage(driver);
		   BacktoShopping goBack = new BacktoShopping(driver);
		   goBack.clickBack();
		   		    		   
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		   
	   }
	   
	
}
