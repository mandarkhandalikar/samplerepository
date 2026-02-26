package TestNG;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day3 {
	
@Test
public void WebLoginHome()
{
	System.out.println("WebLoginCarHome");

}

@BeforeSuite
public void BeforeSuite()
{
	System.out.println("BeforeSuite will execute first");
}

@Test
public void MobileLoginHome()
{
	System.out.println("MobileLoginHome");

}

@Parameters({"URL"})
@Test
public void APILoginHome(String urlname1)
{
	System.out.println("APILoginHome");
	System.out.println(urlname1);

}

@AfterSuite
public void AfterSuite()
{
	System.out.println("AfterSuite will execute last");
}

}
