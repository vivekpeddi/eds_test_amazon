package eds.test.amazon.utils;

import java.util.Properties;

public class ConfigManager {
	
	private static Properties prop;

    public static void setProperties(Properties properties) {
        prop = properties;
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}
