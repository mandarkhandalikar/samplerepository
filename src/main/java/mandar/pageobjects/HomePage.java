package mandar.pageobjects;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage {
	
	
	WebDriver driver;
	
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[text()='Log out']")
	WebElement logoutbtn;
	
	public void logout() {
		
		Assert.assertTrue(logoutbtn.isDisplayed(), "logout button is not displayed");
		
		logoutbtn.click();
		
	}
	

}
