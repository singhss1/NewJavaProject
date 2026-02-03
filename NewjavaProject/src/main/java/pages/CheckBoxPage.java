package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibary.Baselibrary;

public class CheckBoxPage extends Baselibrary {

	
		public CheckBoxPage() 
		{
	PageFactory.initElements(driver, this);
		}

		@FindBy(xpath="//button[text()='×']")
		private WebElement close;
		@FindBy(xpath="//a[@href=\"newdemo.html\"]")
		private WebElement practic;
		@FindBy (xpath="//button[@data-target=\"#elements\"]")
		private WebElement element;
		@FindBy (xpath="//a[text()='check box']")
		private WebElement checkbox;
		@FindBy (xpath="//input[@id=\"myCheck\"]")
		private WebElement mobilecheckbox;
		@FindBy (xpath = "//iframe[@src=\"Checkbox.html\"]")
		private WebElement freame;
		@FindBy (xpath= "//label[text()='Laptop:']")
		private WebElement laptop;
		@FindBy (xpath="//input[@id=\"mydesktop\"]")
		private WebElement desktop;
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
		public void clickoncheckbox() 
		{
			checkbox.click();
		}
		
		
	public void clickonmobile() 
	{
		driver.switchTo().frame(freame);
	mobilecheckbox.click();
	}
	public void clickonlaptop() 
	{
		laptop.click();
	}

	public void clickondesktop() 
	{
		desktop.click();
	}
}
