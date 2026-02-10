package rest.util;

import java.util.Properties;

public class MailConfigLoader {

    private static final String MAIL_PROPERTIES_FILE = "../mail.properties";  
    private static final Properties properties = ConfigLoader.loadProperties(MAIL_PROPERTIES_FILE);

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public static Properties getAllProperties() {
        return properties;
    }
}
