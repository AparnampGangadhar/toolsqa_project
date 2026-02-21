package base_package_toolsqa;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import page_class_toolsqa.Form_detailes_page;
import page_class_toolsqa.Page_class;

public class Base_class_toolsqa {
	
	public WebDriver driver;
	
	public Page_class pageobj;
	
	public Form_detailes_page formobj;
	
	
	
	@BeforeClass
	public void setup() throws Exception {
		
		driver= new ChromeDriver();
		driver.get("https://toolsqa.com/");
		driver.manage().window().maximize();
	

    
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // Print total links
        System.out.println("Total links on page = " + links.size());

        for (WebElement link : links) {

            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                System.out.println("URL is empty or null");
                continue;
            }

            URL linkURL = new URL(url);

            HttpURLConnection conn = (HttpURLConnection) linkURL.openConnection();
            conn.connect();

            int responseCode = conn.getResponseCode();

            if (responseCode >= 400) {
            	
                System.out.println(url + " ---> Broken link");
                
            } else {
                System.out.println(url + " ---> Valid link");
            }
        }

		
	}
	
	
	
@BeforeMethod
public void objmethod() {
	
	pageobj= new Page_class(driver);
	
	formobj= new Form_detailes_page(driver);
	
}
}
