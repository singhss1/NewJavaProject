package applicationutility;

import org.openqa.selenium.WebElement;

public interface ApplicationUtility {

	public void doubleClickonElement(WebElement ele);
	public void rightClickonElement(WebElement ele);
	public void normalClickonElement(WebElement ele);
	public void navigateToNextTabe(int index);
}
