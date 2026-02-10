package rest.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {
    
    public static Properties loadProperties(String filename) {
        Properties properties = new Properties();
        try (InputStream input = ConfigLoader.class.getClassLoader().getResourceAsStream(filename)) {
            if (input != null) {
                properties.load(input);
            } else {
                System.out.println("Unable to find file in classpath: " + filename);
            }
        } catch (IOException e) {
            System.out.println("Sorry, unable to load app.properties");
        }
        return properties;
    }
    
}
