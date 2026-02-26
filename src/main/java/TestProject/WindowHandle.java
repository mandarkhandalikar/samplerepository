package TestProject;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/#");
		
		driver.findElement(By.xpath("//button[@id='visitUsTwo']")).click();
		
		String ParentWindow = driver.getWindowHandle();
		System.out.println(ParentWindow);
		
		Thread.sleep(5000);
		
		Set<String> allWindows = driver.getWindowHandles(); // Parent and child windows stored in set
		
		 Iterator<String> iterator = allWindows.iterator();
		 
	       

	        // Here we will check if child window has other child windows and will fetch the heading of the child window
	        while (iterator.hasNext()) {
	            String ChildWindow = iterator.next();
	                if (!ParentWindow.equalsIgnoreCase(ChildWindow)) {
	                driver.switchTo().window(ChildWindow);
	                System.out.println("Title of child window is "+driver.getTitle());
	            }
	        }
	        
	
	        driver.switchTo().window(ParentWindow);
	        
	        System.out.println("Title of Parent window is "+driver.getTitle()); 
	
	
	
	}

}
