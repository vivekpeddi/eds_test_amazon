package eds.test.amazon.stepdefinitions;


import eds.test.amazon.base.DriverFactory;
import eds.test.amazon.pages.SignInPage;
import eds.test.amazon.pages.BasePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginSteps {
	
	BasePage basePageObj = new BasePage(DriverFactory.getDriver());
	SignInPage signInPageObj = new SignInPage(DriverFactory.getDriver());
	
	@Given("user navigates to amazon {string}")
	public void user_navigates_to_amazon(String string) {
		basePageObj.openAmazonUrl();
	}
	
	@Given("user clicks on sign in option")
	public void user_clicks_on_sign_in_option() {
		basePageObj.clickOnSignIn();
	}

	@Given("user enters email id and click on continue")
	public void user_enters_email_id_and_click_on_continue() {
		signInPageObj.enterEmailId();
		signInPageObj.clickOnContinue();
	}

	@Given("user enters password and click on sign in")
	public void user_enters_password_and_click_on_sign_in() {
		signInPageObj.enterPassword();
		signInPageObj.clickOnSignIn();
	}

	@Then("user successfully logged into Amazon")
	public void user_successfully_logged_into_amazon() {
		
	}
}
