package eds.test.amazon.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:features/SearchMobile.feature",
		glue = {"eds.test.amazon.stepdefinitions", 
				"eds.test.amazon.hooks"},
		plugin = {
				"pretty",
				"summary", 
				"html:target/html_report/cucumber-reports.html",
				"json:target/json_report/cucumber.json",
		        "junit:target/junit_report/cucumber.xml",
		        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
		monochrome = true
//		tags = "@E2E"
//		dryRun = true
		)

public class TestNGRunner_SearchMobile extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider (parallel = false) 
	public Object[][] scenarios() {
		return super.scenarios();
	}
}
