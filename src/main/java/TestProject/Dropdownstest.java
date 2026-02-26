package TestProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Dropdownstest  {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.manage().window().maximize();
		
		/*Dynamic dropdown automation using select class
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement drp = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@groupcontrolid='ctl00_mainContent_group_details']")));
	
		
		Select sel1 = new Select(drp);
		
		sel1.selectByIndex(9);
		
		Thread.sleep(3000);
		
		
		WebElement drp1 = driver.findElement(By.id("ctl00_mainContent_ddl_originStation1"));
		
		Select sel2 = new Select(drp1);
		
		sel2.selectByVisibleText("Chennai");
		
		Thread.sleep(3000);
		*/
		
		
		
		//Autosuggestive dropdown example
		
		 driver.findElement(By.id("autosuggest")).sendKeys("ind");
		 Thread.sleep(3000);
		List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
		for(WebElement option:options)
		{
			if(option.getText().equalsIgnoreCase("India"))
					{
				option.click();
				break;
					}
		}
		
		
		//Static dropdown example
		
		 System.out.println("Static dropdown example");
		
		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		Select sel = new Select(dropdown);
		
		sel.selectByIndex(3);
		
		System.out.println(sel.getFirstSelectedOption().getText());
		
		Thread.sleep(3000);
		
		sel.selectByValue("AED");
		
		System.out.println(sel.getFirstSelectedOption().getText());
		
		Thread.sleep(3000);
		
		sel.selectByVisibleText("INR");
		
        System.out.println(sel.getFirstSelectedOption().getText()); 
		
        
        //Checkbox and getting size of them
        
        
        System.out.println("Checkbox selection and getting count of checkboxes");
        driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
        System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
        System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
      
        
        
       


	}

}





















































