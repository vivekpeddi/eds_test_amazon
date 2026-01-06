package eds.test.amazon.stepdefinitions;

import eds.test.amazon.base.DriverFactory;
import eds.test.amazon.pages.BasePage;
import eds.test.amazon.pages.HomePage;
import eds.test.amazon.pages.SignInPage;
import io.cucumber.java.en.Then;

public class SearchMobileSteps {
	
	BasePage basePageObj = new BasePage(DriverFactory.getDriver());
	SignInPage signInPageObj = new SignInPage(DriverFactory.getDriver());
	HomePage homePageObj = new HomePage (DriverFactory.getDriver());

	@Then("user enters search mobile name and click on search")
	public void user_enters_search_mobile_name_and_click_on_search() {
	    homePageObj.enterIntoSerchText();
	    homePageObj.clickOnSearch();
	}
	
	@Then("find Lowest and Highest price product")
	public void find_lowest_and_highest_price_product() {
		homePageObj.findLowestAndHighetsValueProduct();
	}
	
	@Then("click on lowest value product and print details")
	public void click_on_lowest_value_product_and_print_details() {
	    
	}

	@Then("click on highest value product and print details")
	public void click_on_highest_value_product_and_print_details() {
	    
	}
	
}
