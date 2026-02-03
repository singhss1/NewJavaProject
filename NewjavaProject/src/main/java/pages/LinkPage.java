package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibary.Baselibrary;

public class LinkPage extends Baselibrary{

	public LinkPage() 
	{
PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//button[text()='×']")
	private WebElement close;
	@FindBy(xpath="//a[@href=\"newdemo.html\"]")
	private WebElement practic;
	@FindBy (xpath= "//button[@data-target=\"#elements\"]")
	private WebElement clickonelement;
	@FindBy (xpath= "//a[@href=\"#tab_6\"]")
	private WebElement links;
	@FindBy (xpath= "//a[text()='Demo Page']")
	private WebElement demopage;

	
	public void clickonclose() throws InterruptedException{	
		Thread.sleep(2000);
		close.click();
	}
	public void clickonpractic()
	{
		practic.click();
	}
	
	public void clickonelement()
	{
		clickonelement.click();
	}
	public void clickonlinks() throws InterruptedException 
	{
		Thread.sleep(2000);
		links.click();
		
	}
	public void clickondemopage() 
	
	{
		demopage.click();
	}
	public void clickonnewclose() throws InterruptedException{
		navigateToNextTabe(1);
		Thread.sleep(2000);
		close.click();
		navigateToNextTabe(1);
		}
}
