package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibary.Baselibrary;
import pages.Loginpage;

public class LoginTest extends Baselibrary{
	Loginpage ob;
	@BeforeTest
	public void lounchUrl() 
	{
		launchurl();
		 ob = new Loginpage();
	}
	@Test
public void clickonclock() 
{
	
	ob.clickonclose(); 
	}
	
	@Test
	public void gettitle() 
	{
		ob.gettitle();
	}
}
 