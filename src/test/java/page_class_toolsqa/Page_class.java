package page_class_toolsqa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page_class {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/div[1]/div/div[2]/div[4]/div[1]/a")WebElement entroll;



	
	public Page_class(WebDriver driver) {
		this.driver=driver;
	PageFactory.initElements(driver,this);
	
	
	
}

public void title() {
		
		String exp_tittle= "Tool QA";	
		
		String actual_tittle=driver.getTitle();
		
		if(exp_tittle.equals(actual_tittle))
			
		{		
			System.out.println("Title Matching");  
		}
	
		else {
		
			System.out.println(" Title not Matched");
		}
	}
	

	
public String getCurrentUrl() {
	  return driver.getCurrentUrl();

}

public void entrollclick() {
	entroll.click();
	
}
}
	
