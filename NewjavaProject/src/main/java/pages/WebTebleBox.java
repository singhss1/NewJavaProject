package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibary.Baselibrary;

public class WebTebleBox extends Baselibrary {

	public WebTebleBox () 
	{
PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//button[text()='×']")
	private WebElement close;
	@FindBy(xpath="//a[@href=\"newdemo.html\"]")
	private WebElement practic;
	@FindBy (xpath="//button[@data-target=\"#elements\"]")
	private WebElement element;
	@FindBy (xpath="//a[text()='web tables']")
	private WebElement webtables;
	@FindBy (xpath = "//input[@id=\"fullname1\"]")
	private WebElement name;
	@FindBy (xpath="//input[@name=\"email\"]")
	private WebElement email;
	@FindBy (xpath= "//button[@type=\"submit\"]")
	private WebElement save;
	@FindBy (xpath= "//iframe[@src=\"Webtable.html\"]")
	private WebElement iframe;
	private String frame;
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
	
	public void clickonwebtable() 
	{
		webtables.click();
	}
	public void filldaitals()
	{
		driver.switchTo().frame(frame);
		 
		for(int i=1; i<4;i++)
	
		{
			name.sendKeys(getreaddata(0,i,0));
			email.sendKeys(getreaddata(0,i,1));
			save.click();
			
		}
	}
	
	
}

