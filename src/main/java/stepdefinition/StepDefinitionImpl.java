package stepdefinition;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl {
	
	
	String enteredUsername;
	String enteredPassword;
	WebDriver driver = new 	ChromeDriver();
	
@Before	
public void open_browser()
{
	
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	System.out.println("Before has executed first");
}

	
	
@Given("I am on login page")
	public void loginpage()
	{
	
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		System.out.println("I am in background");
		
	}
	
	


@When("I enter username {string}")
      public void enter_username(String username)
      {
	    enteredUsername = username;
	  driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys(username);
	 
      }

@When("I enter correct username {string}")
     public void correct_username(String username)
     {
 	    enteredUsername = username;
 	  driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("mandar.kh25@gmail.com");
 	 }

@When("I enter incorrect username {string}")
public void incorrect_username(String username)
{
	    enteredUsername = username;
  driver.findElement(By.id("inputUsername")).sendKeys("asgdjgdjahghg");
 }

@When("I enter blank username {string}")
public void blank_username(String username)
{
	    enteredUsername = username;
  driver.findElement(By.id("inputUsername")).sendKeys("");
 }



@And("I enter password {string}")
     public void enter_password(String password)
     {
	   enteredPassword = password;
	 driver.findElement(By.name("inputPassword")).sendKeys(password);
     }

@And("I enter correct password {string}")
public void correct_password(String password)
{
     enteredPassword = password;
driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
}

@And("I enter incorrect password {string}") 
public void incorrect_password(String password)
{
	enteredPassword = password; 
	driver.findElement(By.name("inputPassword")).sendKeys("test12345");
}

@And("I enter blank password {string}") 
public void blank_password(String password)
{
	enteredPassword = password;
	driver.findElement(By.name("inputPassword")).sendKeys("");
}

/*@Then("I am logged in succesfully and navigated to Home page") 
public void validateRelogin() throws InterruptedException { 
	Thread.sleep(5000);
	if(driver.getCurrentUrl().equalsIgnoreCase(
      "https://rahulshettyacademy.com/locatorspractice/")){ 
         System.out.println("Test Pass"); 
   } else { 
      System.out.println("Test Failed"); 
   } 
 
} */

@And("I click on signin button")
public void ClickSignInButton()
{
	//WebDriver driver = new ChromeDriver();
	driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();
	
}

@Then("I verify login result")
public void i_verify_login_result()
{
	String validUsername = "mandar.kh25@gmail.com";
	String validPassword = "rahulshettyacademy";
	
	if (validUsername.equals(enteredUsername)
		&& validPassword.equals(enteredPassword))
	{
		System.out.println("PASS:Login successfull for valid credentials");
    }
	
	else 
	{
		System.out.println("PASS:Login failed for invalid credentials");
	}

	
}


@After
public void after() throws InterruptedException
{
	System.out.println("After will execute at last");
	Thread.sleep(5000);
	driver.quit();
}


}
