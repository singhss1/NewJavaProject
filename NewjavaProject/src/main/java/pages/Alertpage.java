package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibary.Baselibrary;

public class Alertpage extends Baselibrary {
	public Alertpage() 
	{
PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//button[text()='×']")
	private WebElement close;
	@FindBy(xpath="//a[@href=\"newdemo.html\"]")
	private WebElement practic;
	@FindBy (xpath = "//button[@data-target=\"#alerts\"]")
	private WebElement alertframe;
	@FindBy (xpath= "//a[@href=\"#tab_12\"]")
	private WebElement alert;
	@FindBy (xpath= "//button[@onclick=\"myalert()\"]")
	private WebElement myalert;
	@FindBy (xpath="//button[@onclick=\"aftersec5()\"]")
	private WebElement waitalert;
	@FindBy (xpath="//button[@onclick=\"myconfirm()\"]")
	private WebElement myconfirm;
	@FindBy (xpath="//button[@onclick=\"myprompt()\"]")
	private WebElement mypromt;
	public void clickonclose() throws InterruptedException{	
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
public void clickonalert() 
{
	alert.click();
	
}

public void clickonmyalert() 
{
	myalert.click();
	driver.switchTo().alert().accept();
	
}
public void clickonwaitalert() 
{
	waitalert.click();
	WaitForAlret();
	driver.switchTo().alert().accept();
}
public void myconfirma() 
{
	
	myconfirm.click();
	driver.switchTo().alert().accept();

}
public void mypromt() 
{
	mypromt.click();
	driver.switchTo().alert().getText();
	driver.switchTo().alert().accept();
	
}
}















