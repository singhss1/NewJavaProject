package tests;


import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibary.Baselibrary;
import pages.TextBoxPage;

public class TestBoxTest extends Baselibrary {

	TextBoxPage ob;
	@BeforeTest
	public void launch() 
	{
		launchurl();
		ob = new TextBoxPage();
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
	public void clickontextbox() throws InterruptedException
	{
		ob.clickontextbox();
	}
	@Test(priority=5)
	public void filldatils() 
	{
		ob.filldatils();
	}
	
	@Test(priority=6)
	public void validate() 
	{
		ob.validate();
	}
	
	}
