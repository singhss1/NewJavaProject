package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibary.Baselibrary;
import pages.LinkPage;
import pages.NestedFram;

public class LinksTest extends Baselibrary{
	LinkPage ob;
	@BeforeTest
	public void launch() 
	{
		launchurl();
		ob = new LinkPage();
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
	public void clickonelement()
	{
		ob.clickonelement();
	}
	
	@Test(priority=4)
	public void clickonlinks() throws InterruptedException
	{
		ob.clickonlinks();
	}
	@Test(priority=5)
	public void clickondemopage()
	{
		ob.clickondemopage();
	}
	@Test(priority=6)
	public void clickonnewclose() throws InterruptedException
	{
		ob.clickonnewclose();
	}
	
}
