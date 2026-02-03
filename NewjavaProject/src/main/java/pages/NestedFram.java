package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibary.Baselibrary;

public class NestedFram extends Baselibrary {

	public NestedFram() 
	{
PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//button[text()='×']")
	private WebElement close;
	@FindBy(xpath="//a[@href=\"newdemo.html\"]")
	private WebElement practic;
	@FindBy (xpath = "//button[@data-target=\"#alerts\"]")
	private WebElement alertframe;
	@FindBy (xpath="//a[@href=\"#tab_14\"]")
	private WebElement nestedframes;
	@FindBy (xpath="//a[@href=\"text1.html\"]")
	private WebElement clickhere;
	@FindBy (xpath="//iframe[@src=\"target1.html\"]")
	private WebElement frame1;
	@FindBy (xpath="//iframe[@src=\"text.html\"]")
	private WebElement frame2;
	@FindBy (xpath="//iframe[@src=\"example.html\"]")
	private WebElement frame3;
	
	
	public void clickonclose() throws InterruptedException 
	{
		Thread.sleep(2000);
		close.click();
	}
	public void clickonpractic()
	{
		practic.click();
	}
	public void clickonalertframe()
	{
		alertframe.click();
	}
	public void clickonnestedframe() throws InterruptedException 
	{	
		Thread.sleep(2000);
		nestedframes.click();
	
	}
	public void clickonclickhere()
	{
		driver.switchTo().frame(frame1);
		driver.switchTo().frame(frame2);
		driver.switchTo().frame(frame3);
		clickhere.click();
		driver.switchTo().parentFrame();
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
	}
	}
