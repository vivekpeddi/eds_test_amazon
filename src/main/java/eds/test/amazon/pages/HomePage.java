package eds.test.amazon.pages;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import eds.test.amazon.utils.ConfigManager;
import eds.test.amazon.utils.WaitUtil;

public class HomePage {

	private WebDriver driver;
	WaitUtil wt = new WaitUtil();


	@FindBy(css="input[type='text']")
	private WebElement searchTextBox;

	@FindBy(css="input[type='submit']")
	private WebElement searchIcon;

	@FindBy(xpath="//div[@class='a-section']//span[@class='a-price-whole']")
	private List<WebElement> prices;

	@FindBy(xpath="//div[@class='a-section']//h2//span")
	private List<WebElement> products;

	public HomePage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void enterIntoSerchText() {
		wt.waitTillElementToBeClickable(driver, searchTextBox);
		searchTextBox.sendKeys(ConfigManager.get("searchItem"));
	}

	public void clickOnSearch() {
		searchIcon.click();
	}

	public void findLowestAndHighetsValueProduct () {
		Map<Integer, String> priceProductMap = new HashMap<>();

		for (int i = 0; i < prices.size(); i++) {
			int price = Integer.parseInt(prices.get(i).getText().replace(",", ""));
			priceProductMap.put(price, products.get(i).getText());
		}
		
		int min = Collections.min(priceProductMap.keySet());
		int max = Collections.max(priceProductMap.keySet());
		
		System.out.println("Lowest Price: " + min);
		System.out.println("Product Name: " + priceProductMap.get(min));

		System.out.println("Highest Price: " + max);
		System.out.println("Product Name: " + priceProductMap.get(max));
	}
	
	public void clickOnMinValue() {
		
		
	}
}
