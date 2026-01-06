package eds.test.amazon.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	private static Properties prop;

	public Properties loadConfig() {
		Properties prop = new Properties();

		try {
			FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");
			prop.load(fis);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return prop;
	}

}

