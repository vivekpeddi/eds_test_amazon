package eds.test.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import eds.test.amazon.utils.ConfigManager;
import eds.test.amazon.utils.WaitUtil;

public class SignInPage {

	private WebDriver driver;
	WaitUtil wt = new WaitUtil();
	
	@FindBy(id="ap_email_login") 
	private WebElement mobileNumberOrEmail;
	
	@FindBy(xpath="//input[@type='submit']") 
	private WebElement continueButton;
	
	@FindBy(css="input[type='password']") 
	private WebElement password;
	
	@FindBy(id="signInSubmit") 
	private WebElement signInButton;
	
	public SignInPage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void enterEmailId () {
		wt.waitTillVisibilityOfElement(driver, mobileNumberOrEmail);
		mobileNumberOrEmail.sendKeys(ConfigManager.get("emailId"));
	}
	
	public void clickOnContinue() {
		wt.waitTillElementToBeClickable(driver, mobileNumberOrEmail);
		continueButton.click();
	}
	
	public void enterPassword () {
		wt.waitTillVisibilityOfElement(driver, password);
		password.sendKeys(ConfigManager.get("password"));
	}
	
	public void clickOnSignIn() {
		wt.waitTillElementToBeClickable(driver, signInButton);
		signInButton.click();
	}
	
	
}
