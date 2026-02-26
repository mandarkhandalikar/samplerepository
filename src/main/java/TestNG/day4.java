package TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class day4 {

	

	@Test
	public void WebLoginEducation()
	{
		System.out.println("WebLoginEducation");

	}
	
	@BeforeClass
	public void bfclass()
	{
		System.out.println("I will execute beforeclass first");
	}
	
	@AfterClass
	public void afclass()
	{
		System.out.println("I will execute afterclass last");
	}
	
	@Test(enabled=true)
	public void MobileLoginEducation()
	{
		System.out.println("MobileLoginEducation");

	}
	
	@Test
	public void APILoginEducation()
	{
		System.out.println("APILoginEducation");

	}
	
	
}
