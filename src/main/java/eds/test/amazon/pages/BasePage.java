package eds.test.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import eds.test.amazon.utils.ConfigManager;
import eds.test.amazon.utils.WaitUtil;


public class BasePage {

	private WebDriver driver;
	WaitUtil wt = new WaitUtil();

	@FindBy(xpath="//span[contains(@id,'accountList')]")
	private WebElement signIn;

	@FindBy(css="button[type='submit']")
	private WebElement continueShoppingButton;


	public BasePage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void openAmazonUrl() {
		String amazonUrl = ConfigManager.get("url");
		driver.get(amazonUrl);

		try {
			wt.waitTillElementToBeClickable(driver, continueShoppingButton);
			continueShoppingButton.click();
		} catch (Exception e) {
			wt.waitTillElementToBeClickable(driver, signIn);
		}
	}

	public void clickOnSignIn() {
		wt.waitTillElementToBeClickable(driver, signIn);
		signIn.click();
	}

}
