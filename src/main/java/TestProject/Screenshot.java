package TestProject;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		// Navigate to a website
		driver.get("https://google.com");
		// Take a screenshot and store it in a file
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		// Specify the location to save the screenshot
		File destinationFile = new File("C:\\Users\\screenshot.png");
		// Copy the screenshot to the specified location
		FileUtils.copyFile(screenshot, destinationFile);
		// Close the browser
		driver.quit();
	}

}
