package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import baselibary.Baselibrary;
import junit.framework.Assert;

public class TextBoxPage extends Baselibrary{
	public TextBoxPage() 
	{
PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//button[text()='×']")
	private WebElement close;
	@FindBy(xpath="//a[@href=\"newdemo.html\"]")
	private WebElement practic;
	@FindBy (xpath="//button[@data-target=\"#elements\"]")
	private WebElement element;
	@FindBy(xpath="//a[text()='text box']")
	private WebElement textbox;
	@FindBy(xpath="//input[@id=\"fullname1\"]")
	private WebElement fullname;
	@FindBy (xpath="//input[@id=\"fullemail1\"]")
	private WebElement email;
	@FindBy (xpath="//textarea[@id=\"fulladdresh1\"]")
	private WebElement caddresh;
	@FindBy (xpath="//textarea[@id=\"paddresh1\"]")
	private WebElement paddresh;
	@FindBy (xpath="//input[@value=\"Submit\"]")
	private WebElement submit;
	@FindBy (xpath="//div[@class=\"col-md-6 mt-5\"]/label")
	private List<WebElement> list;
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
	
	public void clickontextbox()
	{
		textbox.click();
	}	
	public void filldatils()
	{
		fullname.sendKeys(getreaddata(0,1,0));
		email.sendKeys(getreaddata(0,1,1));
		caddresh.sendKeys(getreaddata(0,1,2));
		paddresh.sendKeys(getreaddata(0,1,3));
		submit.click();
	}
	public void validate() 
	{
		SoftAssert ob = new SoftAssert();
		ArrayList<String> expected = new ArrayList<>();
		ArrayList<String> atcual = new ArrayList<>();
		for (int i=0;i<4;i++)
		{
			expected.add(getreaddata(0,1,i));
			
		}
	//expected.add("java");
		for (int i=1;i<list.size();i=i+2)
		{
			atcual.add(list.get(i).getText());
		}
			for (int i= 0;i<4;i++)
			{
				Assert.assertEquals(expected.get(i), atcual.get(i));
			}
			System.out.println("validation completed");
			ob.assertAll();
		}
	}





























