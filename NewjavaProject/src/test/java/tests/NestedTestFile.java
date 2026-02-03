package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibary.Baselibrary;
import pages.NestedFram;

public class NestedTestFile extends Baselibrary{
	NestedFram ob;
	@BeforeTest
	public void launch() 
	{
		launchurl();
		ob = new NestedFram();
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
	public void clickonnestedframe() throws InterruptedException 
	{
		ob.clickonnestedframe();
	}
	@Test(priority=5)
	public void clickonclickhere() 
	{
		ob.clickonclickhere();
	}
	
}
