package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties;

    // This block of code is a static initializer block that runs when the class is loaded.
    static {
        try {
            // Create a FileInputStream to read the configuration file located at "src/test/resources/Config.properties".
            FileInputStream fileInputStream = new FileInputStream("src/test/resources/Config.properties");
            properties = new Properties();
            // Load the contents of the configuration file into the Properties object.
            // This loads all the properties (key-value pairs) from the file into memory
            properties.load(fileInputStream);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load configuration file!");
        }
    }

    /**
     * This method retrieves the value of a property from the loaded configuration file.
     * It takes the key as an argument and returns the corresponding value.
     *
     * @param key: The key whose value is to be fetched from the properties.
     * @return The value associated with the provided key.
     */
    public static String getProperties(String key) {
        return properties.getProperty(key);
    }
}
