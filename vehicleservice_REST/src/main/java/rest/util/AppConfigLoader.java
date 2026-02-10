package rest.util;

import java.util.Properties;

public class AppConfigLoader {

    private static final String APP_PROPERTIES_FILE = "../app.properties";  
    private static final Properties properties = ConfigLoader.loadProperties(APP_PROPERTIES_FILE);

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
