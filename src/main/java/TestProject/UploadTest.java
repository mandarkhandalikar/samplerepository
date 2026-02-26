package TestProject;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		
		driver.findElement(By.id("downloadButton")).click();
		
		driver.findElement(By.id("fileinput")).sendKeys("C:\\Users\\mandar.khandalikar\\Downloads\\mandar.xlsx");
		
		
		
		
		
		
		

	}

}
