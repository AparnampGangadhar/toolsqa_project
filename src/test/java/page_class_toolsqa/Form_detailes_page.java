package page_class_toolsqa;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Form_detailes_page {
	
	WebDriver driver;
	
@FindBy(xpath="//*[@id=\"first-name\"]") WebElement firstname;
@FindBy(xpath="//*[@id=\"last-name\"]") WebElement Lastname;
@FindBy(xpath="//*[@id=\"email\"]") WebElement Email;
@FindBy(xpath="//*[@id=\"mobile\"]") WebElement Mobilenumber;
@FindBy(xpath="//*[@id=\"country\"]") WebElement country;
@FindBy(xpath="")WebElement dropdown;
@FindBy(xpath="//*[@id=\"city\"]") WebElement city;
@FindBy(xpath="//*[@id=\"message\"]") WebElement Message;
@FindBy(xpath="//*[@id=\"enroll-form\"]/button") WebElement sendbutton;

public Form_detailes_page(WebDriver driver) {
	
	this.driver=driver;
PageFactory.initElements(driver,this);



}
	
public void fillform() {
	
	firstname.sendKeys("Aparna");
	System.out.println("Firstname entered");
	
	Lastname.sendKeys("MP");
	System.out.println("Lastname Entered");
	
	Email.sendKeys("aparnagangahar10@gmail.com");
	System.out.println("email id entered sucessfully");
	
	Mobilenumber.sendKeys("9988675670");
	System.out.println("Mobile number entered sucessfully");

	
	country.click();
	Select ob=new Select(dropdown);
	ob.selectByIndex(4);
	System.out.println("City selected");
	
	city.sendKeys("Europe");
	System.out.println("City Entered");
	
	Message.sendKeys("Entroll My detailes");
	System.out.println("detailes entered");
	
	sendbutton.click();
	System.out.println("Send Button Clicked");
	
	

}

public void screenshort() throws IOException {
	
	File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("C:\\Users\\aparn\\OneDrive\\Desktop\\Salenium works\\ScreenShot"));

}

}
