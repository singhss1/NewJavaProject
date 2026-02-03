package tests;



	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	import baselibary.Baselibrary;
import pages.CheckBoxPage;


	public class CheckBoxTest extends Baselibrary {

		CheckBoxPage ob;
		@BeforeTest
		public void launch() 
		{
			launchurl();
			ob = new CheckBoxPage();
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
			ob.clickoncheckbox();
		}
		
		@Test(priority=5)
		public void clickonmobile() 
		{
			ob.clickonmobile();
		}
			@Test(priority=6)
			public void clickonlaptop() 
			{
				ob.clickonlaptop();
				
				
		}
			@Test(priority=7)
			public void clickondesktop() 
			{
				ob.clickondesktop();
		
		}
		
	}


