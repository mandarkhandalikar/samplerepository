package TestProject;

import java.time.Duration;

import javax.swing.text.Document;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JavaScriptExecutorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		
		//When click() fails, element is overlapped or not clickable
		
		
		WebElement username = driver.findElement(By.id("inputUsername"));
		
		js.executeScript("arguments[0].value='mandar.kh25@gmail.com';",username);
		
		WebElement password = driver.findElement(By.xpath("//input[@name='inputPassword']"));
		
		js.executeScript("arguments[0].value='rahulshettyacademy';", password);
		
		//WebElement button = driver.findElement(By.xpath("//button[@class='submit signInBtn']"));
		
		//js.executeScript("arguments[0].click();", button);
		
		
	     WebElement button = driver.findElement(By.xpath("//button[@id='visitUsTwo']"));
		
		js.executeScript("arguments[0].click();", button);
		
		
		//page scrolling
		
		js.executeScript("window.scrollBy(0, 500);");
		
		//Get text of an element
		
		WebElement button1 = driver.findElement(By.xpath("//button[@class='submit signInBtn']"));
		
		String text = (String) js.executeScript("return arguments[0].innerText;", button1);
		
		System.out.println(text);
		
		

	}

}
