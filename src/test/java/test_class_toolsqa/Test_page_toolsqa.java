package test_class_toolsqa;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base_package_toolsqa.Base_class_toolsqa;
import page_class_toolsqa.Page_class;

public class Test_page_toolsqa extends Base_class_toolsqa {

	
	
	
	
	  @Test(priority=1)
	    public void verifyURLTest() {

		  Page_class page = new Page_class(driver);

	        String expectedUrl = "https://toolsqa.com/";
	        String actualUrl = page.getCurrentUrl();

	        Assert.assertEquals(actualUrl, expectedUrl, "URL not matched");

	        System.out.println("URL verified successfully");
	    }
	  
	 @Test(priority=2)
	 
	 public void parentwindow() {
		 

		     String parentWindow = driver.getWindowHandle();

		     driver.findElement(By.id("tabButton")).click();

		     for(String window : driver.getWindowHandles()) {
		         if(!window.equals(parentWindow)) {
		             driver.switchTo().window(window);
		         }
		     }

		     driver.switchTo().window(parentWindow);

		     System.out.println("Switched back to parent window");
		 }
		 
	
	 @Test(priority=3)
	 public void entrollyourself() {
		 
		 pageobj.entrollclick();
	 }
	}


