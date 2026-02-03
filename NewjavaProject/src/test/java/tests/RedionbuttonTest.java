package tests;





	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	import baselibary.Baselibrary;
import pages.CheckBoxPage;
import pages.RedioButtonBox;


	public class RedionbuttonTest extends Baselibrary {

		RedioButtonBox ob;
		@BeforeTest
		public void launch() 	
		{
			launchurl();
			ob = new RedioButtonBox();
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
		public void rediobutton() throws InterruptedException
		{
			ob.rediobutton();
		}
		
		@Test(priority=5)
		public void clickonyesbutton() 
		{
			ob.clickonyesbutton();
		}
			
				
	}





