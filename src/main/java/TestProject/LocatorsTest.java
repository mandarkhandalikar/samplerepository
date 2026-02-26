package TestProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import mandar.pageobjects.HomePage;
import mandar.pageobjects.LoginPage;

public class LocatorsTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
        driver.manage().window().maximize();
        
        JavascriptExecutor js = (JavascriptExecutor)driver;

		
		js.executeScript("window.scrollBy(0, 500);");
		
		Thread.sleep(5000);

		LoginPage lp = new LoginPage(driver);
		
		HomePage hp =new HomePage(driver);
		
	  // driver.navigate().to("https://rahulshettyacademy.com/locatorspractice/");
	    
	    //driver.navigate().back();
		

	//  driver.findElement(By.id("username")).sendKeys("student");
	  // driver.findElement(By.name("password")).sendKeys("Password123");
	   //driver.findElement(By.xpath("//button[@id='submit']")).click();
	   
	   lp.goTo();
	   lp.LoginApplication("student", "Password123");
	   String ActualTitle = driver.getTitle();
	   String ExpectedTitle = "123Logged In Successfully | Practice Test Automation";
	   Assert.assertEquals(ActualTitle, ExpectedTitle,"Title does not match!");
	  Thread.sleep(5000);
	   
	  hp.logout();
	// System.out.println(driver.findElement(By.xpath("//h1[contains(text(),'Welcome to')]")).getText());
	 //System.out.println(driver.findElement(By.xpath("//p[contains(text(),'You are successfully logged in')]")).getText());
	 //driver.findElement(By.cssSelector(".logout-btn")).click();
	   
	 driver.close();
	 System.out.println("Browser has closed");
	 driver.quit(); 
	
	}

}
