package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BacktoShopping {

    private final WebDriver driver;
    private final By goback =  By.id("continue-shopping");
    
    
    public BacktoShopping(WebDriver driver) {
        this.driver = driver;
    }
	
    
    public void clickBack() {
    	driver.findElement(goback).click();
    	System.out.println("clickBack -BacktoShopping");
    }
    
}
