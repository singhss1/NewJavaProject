package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibary.Baselibrary;

public class Loginpage extends Baselibrary {
	
	public Loginpage()
	{
		PageFactory.initElements(driver, this);
	}	
	@FindBy(xpath="//button[text()='×']")
	private WebElement close;
	
	public void clickonclose() 
	{
		close.click();
	}

	public void gettitle()
	{
	String title =driver.getTitle();	
	System.out.println(title);
	}
}
		