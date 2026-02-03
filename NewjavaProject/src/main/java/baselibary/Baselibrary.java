package baselibary;

import java.awt.Desktop.Action;
import java.awt.event.ActionEvent;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import applicationutility.ApplicationUtility;
import excelUtility.Excel;
import propertyUtylity.Propertyutylity;
import waitUtulity.Waitutility;

public class Baselibrary implements Excel, Propertyutylity, Waitutility, ApplicationUtility {
	public static WebDriver driver = null;
	public void launchurl() 
	{
		String path = "C:\\Users\\Satender Singh\\eclipse-workspace\\NewjavaProject\\webDriver\\chromedriver.exe";
		System.setProperty("webdriver.chrome.driver", path);
		 driver = new ChromeDriver();
		driver.get("https://testingbaba.com/old/");
		driver.manage().window().maximize();
	}
	
	@Override
	public String getreaddata(int sheetno, int rowno, int colno) {
		String path = "C:\\Users\\Satender Singh\\eclipse-workspace\\NewjavaProject\\exam file\\file.xlsx";
		String value = ""; 	
		try {
			FileInputStream fis = new FileInputStream(path);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheetAt(sheetno);
		value = sheet.getRow(rowno).getCell(colno).getStringCellValue();
				
		}
		catch (Exception e) {
			
			System.out.println("Issue in get read data: " + e);
		}
		
		return value;
	}
	@Override
	public String getReadData(String key) {
	    String path = "C:\\Users\\Satender Singh\\eclipse-workspace\\NewjavaProject\\exam file\\config.properties";
	    String value = "";
	    try {
	        FileInputStream fis = new FileInputStream(path);
	        Properties prop = new Properties();
	        prop.load(fis);
	        value = prop.getProperty(key);
	    } catch (Exception e) {
	        System.out.println("Issue in get read data: " + e);
	    }
	    return value;
	}

	@Override
	public void WaitForClick(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		
	}

	@Override
	public void WaitForVisiability(WebElement ele, String text)
	{
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOf(ele));
			
	}

	@Override
	public void WaitForAlret() {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.alertIsPresent());
	}

	@Override
	public void WaitForVisiability(WebElement ele) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void doubleClickonElement(WebElement ele) {
		Actions act = new Actions(driver);	
		act.doubleClick(ele).perform();
	}

	@Override
	public void rightClickonElement(WebElement ele) {
		Actions act = new Actions(driver);
		act.contextClick(ele).perform();
	}

	@Override
	public void normalClickonElement(WebElement ele) {
		Actions act = new Actions(driver);
		act.click(ele).perform();
		
	}

	@Override
	public void navigateToNextTabe(int index) {
		Set<String> set=driver.getWindowHandles();
		ArrayList<String> List = new ArrayList<>(set);
		driver.switchTo().window(List.get(index));
	}

}

