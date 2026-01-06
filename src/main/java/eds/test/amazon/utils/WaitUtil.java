package eds.test.amazon.utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {

	public boolean waitTillElementToBeClickable (WebDriver driver, WebElement element) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			return true;
		} catch (Exception e) {
			System.out.println("Elemnet is not available " + e.getMessage());
			return false;
		}
	}

	public boolean waitTillVisibilityOfElement (WebDriver driver, WebElement element) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(element));
			System.out.println("Element is visible");
			return true;
		} catch (Exception e) {
			System.out.println("Element is visible " + e.getMessage());
			return false;
		}
	}
}
