package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibary.Baselibrary;
import pages.WebTebleBox;

public class NewWebTable extends Baselibrary {

	WebTebleBox ob;
	@BeforeTest
	public void launch() 
	{
		launchurl();
		ob = new WebTebleBox();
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
public void clickonwebtable()
	{
		ob.clickonwebtable();
	}
	
	@Test(priority=5)
	public void clickonfilldetails() 
	{
		ob.filldaitals();
	}
		
	
	



}
