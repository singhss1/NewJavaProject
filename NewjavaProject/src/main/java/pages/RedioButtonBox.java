package pages;


	import java.util.ArrayList;
	import java.util.List;

	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	

	import baselibary.Baselibrary;
	

	public class RedioButtonBox extends Baselibrary{
		public RedioButtonBox() 
		{
	PageFactory.initElements(driver, this);
		}

		@FindBy(xpath="//button[text()='×']")
		private WebElement close;
		@FindBy(xpath="//a[@href=\"newdemo.html\"]")
		private WebElement practic;
		@FindBy (xpath="//button[@data-target=\"#elements\"]")
		private WebElement element;
		@FindBy(xpath="//a[text()='radio buttons']")
		private WebElement rediobutton;
		@FindBy (xpath = "//label[@class=\"form-check-label\"]")
		private WebElement yesbutton;
		
		public void clickonclose() throws InterruptedException 
		{
			Thread.sleep(2000);
			close.click();
		}
		public void clickonpractic()
		{
			practic.click();
		}
		
		public void clickonelement()
		{
			element.click();
		}
		public void rediobutton() 
		{
			rediobutton.click();
		}
		
		public void clickonyesbutton() 
		{
			yesbutton.click();
		}
		
	
}