package TestNG;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class day2 {
	
@Test(groups={"Smoke"})
public void WebLoginCar()
{
	System.out.println("WebLoginCar");

}

@BeforeMethod
public void BeforeEvery()
{
	System.out.println("I will execute before every method in class day2.java");

}

@AfterMethod
public void AfterEvery()
{
	System.out.println("I will execute after every method in class day2.java");

}

@Test(dependsOnMethods={"WebLoginCar"})
public void MobileLoginCar()
{
	System.out.println("MobileLoginCar");

}

@Test
public void APILoginCar()
{
	System.out.println("APILoginCar");
	Assert.assertTrue(false);

}

}
