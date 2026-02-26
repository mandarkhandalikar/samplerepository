package TestNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day1 {

/*@Parameters({"URL","PASSWORD"})	
@Test
public void WebLoginPersonal(String urlname, String password)
{
	System.out.println("WebLoginPersonal");
	System.out.println(urlname);
	System.out.println(password);

}*/

@Test
public void MobileLoginPersonal()
{
	System.out.println("MobileLoginPersonal");

}


@Test(dataProvider="getData")
public void APILoginPersonal(String uname, String password)
{
	System.out.println("APILoginPersonal");
	System.out.println(uname);
	System.out.println(password);
	
}

@DataProvider
public Object[][] getData() 
{

	Object data[][] = new Object [3][2];
	data[0][0]="uname1";
	data[0][1]="password1";
	
	data[1][0]="uname2";
	data[1][1]="password2";
	

	data[2][0]="uname3";
	data[2][1]="password3";
	
	return data;
	
	
}


}