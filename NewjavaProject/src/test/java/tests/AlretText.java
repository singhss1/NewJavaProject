package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibary.Baselibrary;
import pages.Alertpage;

public class AlretText extends Baselibrary {
	Alertpage ob;
	@BeforeTest
	public void launch() 
	{
		launchurl();
		ob = new Alertpage();
	}
	@Test (priority=1)
	public void clickonclose() throws InterruptedException
	{
		ob.clickonclose();
	}
	
	@Test (priority=2)
	public void clickonpratic()
	{
		ob.clickonpractic();
	}
	
	@Test(priority=3)
	public void clickonalertframe()
	{
		ob.clickonalertframe();
	}
	
	@Test(priority=4)
	public void clickonalert() throws InterruptedException
	{
		ob.clickonalert();
	}
	@Test(priority=5)
	public void clickonwaitalert() throws InterruptedException
	{
		ob.clickonwaitalert();
	}
	@Test(priority=6)
	public void myconfirma() 
	{
		ob.myconfirma();
	}
	@Test(priority=7)
	public void mypromt() 
	{
		ob.mypromt();
	}
	
	
	
}
