package excelUtility;

import org.openqa.selenium.WebElement;

public interface Excel {

	public String getreaddata(int sheetno, int rowno, int colno);

	void WaitForVisiability(WebElement ele, String text);	
	
}
