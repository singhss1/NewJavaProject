package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibary.Baselibrary;
import pages.ButtanPage;

public class ButtonTestFile extends Baselibrary {
	ButtanPage ob;
	@BeforeTest
	public void launch() 
	{
		launchurl();
		ob = new ButtanPage();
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
	@Test (priority=3)
	public void clickonelement() throws InterruptedException 
	{
		ob.clickonelement();
		Thread.sleep(2000);
	}
	@Test(priority=4)
	public void clickonbutton()
	{
	
		ob.clickonbutton();
	}
	
	@Test(priority=5)
	public void doubleclick() 
	{
		ob.doubleclick();
	}
		@Test(priority=6)
		public void rightclick() 
		{
			ob.rightclick();
			
			
	}
		@Test(priority=7)
		public void normalclick() 
		{
			ob.normalclick();
	
	}
	
}
