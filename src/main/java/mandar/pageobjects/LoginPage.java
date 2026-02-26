package mandar.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {
	
	WebDriver driver; //local class variable
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
    	PageFactory.initElements(driver, this);
	}
	
	//WebElement username = driver.findElement(By.id("inputUsername"));
	
	//pagefactory
	
	
	
	@FindBy(id = "username")
    WebElement username;
		
	@FindBy(name="password")
	 WebElement password;
	
	
	@FindBy(xpath="//button[@id='submit']")
	 WebElement submit;
		
	
	//Action methods
		
	public void LoginApplication(String username1, String password1)
	{
		
		username.sendKeys(username1);
		password.sendKeys(password1);
		submit.click();
		
	}

	public void goTo()
	{
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	

}
