package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {
	private static final String PROPERTIES_PATH = "." + File.separator + "resources" + File.separator + "supplier.properties";
    private static Properties properties;
    
    static {
        loadProperties();
    }
    
    private static void loadProperties() {
        try (InputStream input = new FileInputStream(PROPERTIES_PATH)) {
            properties = new Properties();

            properties.load(input);
        } catch (IOException e) {
            System.out.println("Sorry, unable to load supplier.properties");
        }
    }
    
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}