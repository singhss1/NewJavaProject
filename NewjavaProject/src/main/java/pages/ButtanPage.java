package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibary.Baselibrary;

public class ButtanPage extends Baselibrary {

	public ButtanPage() 
	{
PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//button[text()='×']")
	private WebElement close;
	@FindBy(xpath="//a[@href=\"newdemo.html\"]")
	private WebElement practic;
	@FindBy (xpath="//button[@data-target=\"#elements\"]")
	private WebElement element;
	@FindBy (xpath="//a[@href=\"#tab_5\"]")
	private WebElement button;
	@FindBy (xpath= "//button[@ondblclick=\"doubletext()\"]")
	private WebElement doubleclick;
	@FindBy (xpath= "//button[@id=\"noContextMenu\"]")
	private WebElement rightclick;
	@FindBy (xpath= "//button[@onclick=\"clicktext()\"]")
	private WebElement normalclick;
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
	
	public void clickonbutton() 
	{
		button.click();
	}
	public void doubleclick() 
	{
		doubleClickonElement(doubleclick);
	}
	public void rightclick() 
	{
	 rightClickonElement(rightclick);
	}
	public void normalclick() 
	{
		normalClickonElement(normalclick);
	}
	}
