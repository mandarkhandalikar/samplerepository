package TestProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingNonHtmlPopUps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		   
       driver.get("https://admin:admin@the-internet.herokuapp.com/");
        
      //  https://username:password@url
        
        
        driver.manage().window().maximize();
        
        driver.findElement(By.xpath("//a[text()='Basic Auth']")).click();
        
        
        
	}

}
