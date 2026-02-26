package TestProject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class actionsDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	
		
		WebDriver driver = new ChromeDriver();
		
		
		for (int i = 0; i < 10; i++) {
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		Actions a = new Actions(driver);
		
		Thread.sleep(3000);
		
		//move to specific element
		a.moveToElement(driver.findElement(By.xpath("//span[text()='Check-In']"))).build().perform();
		
		//move to element and enter text in capital
		a.moveToElement(driver.findElement(By.id("autosuggest"))).click().keyDown(Keys.SHIFT).sendKeys("india").build().perform();
		
		//driver.close();
		
		driver.get("https://www.google.com");
		
		a.moveToElement(driver.findElement(By.id("APjFqb"))).click().keyDown(Keys.SHIFT).sendKeys("India").doubleClick().build().perform();
		
		Thread.sleep(5000);
	//	a.moveToElement(driver.findElement(By.xpath("a[text()='Store']"))).contextClick().build().perform();
		i++;
		}
		
		
	}

}
