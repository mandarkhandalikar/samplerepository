package TestProject;

import java.util.Arrays;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AcceptInSecureCertificate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options = new ChromeOptions();
		
		//Code to set proxy
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("ipaddress:4444");
		options.setCapability("proxy", proxy); 
		
		
		//Block pop up windows
		//options.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));
		
		

		
		
		
		
		
		
		
		
		
		
		
		
		options.setAcceptInsecureCerts(true);
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://xpired.badssl.com/");
		System.out.println(driver.getTitle());
		

	}

}
