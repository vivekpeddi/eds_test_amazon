package eds.test.amazon.hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import eds.test.amazon.base.DriverFactory;
import eds.test.amazon.utils.ConfigManager;
import eds.test.amazon.utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	@Before(order = 0)
	public void loadConfig() {
		ConfigReader reader = new ConfigReader();
		ConfigManager.setProperties(reader.loadConfig());
		System.out.println("✔ Config Loaded Successfully");
	}

	@Before(order = 1)
	public void launchBrowserOnce() {
		DriverFactory.initDriver();
	}

//	@After(order = 0)
//	public void tearDown () {
//		DriverFactory.quitDriver();
//	}
	
	@After(order = 1)
	public void takeScreenshot (Scenario scenario) {
		if(scenario.isFailed()) {
			String screenshotName = scenario.getName().replaceAll(" ", "_");
			byte[] sourcePath = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
			scenario.attach(sourcePath, "image/png", screenshotName);
		}
	}
}