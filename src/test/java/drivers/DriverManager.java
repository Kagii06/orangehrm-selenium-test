package drivers;

import constants.Paths;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.ConfigReader;

import java.util.HashMap;

public class DriverManager {
    private static WebDriver driver;

    // Method to configure ChromeOptions for setting the default download directory
    public static ChromeOptions setDirDownload() {
        // Create a HashMap to store preferences for Chrome
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePref = new HashMap<>();
        // Set the default download directory preference using a path constant
        chromePref.put("download.default_directory", Paths.DOWNLOAD_PATH);
        chromePref.put("download.prompt_for_download", false);
        // Apply the preferences to the ChromeOptions object using an experimental option
        options.setExperimentalOption("prefs", chromePref);
        options.addArguments("--disable-notifications");
        // Return the configured ChromeOptions object
        return options;
    }

    /***
     * This method is a factory method that returns an instance of a WebDriver
     * based on the browser specified in the configuration file.
     * @return the created WebDriver instance
     */
    public static WebDriver WebFactory() {
        // Read the browser configuration from the properties file
        String browser = ConfigReader.getProperties("browser");
        switch (browser) {
            case "chrome": {
                driver = new ChromeDriver(setDirDownload());
                break;
            }
            case "firefox": {
                driver = new FirefoxDriver();
                break;
            }
            case "edge": {
                driver = new EdgeDriver();
                break;
            }
        }
        return driver;
    }

    /**
     * This method provides access to the WebDriver instance.
     * If the WebDriver has already been initialized (i.e., not null), it returns the existing instance.
     * If the WebDriver is not initialized yet, it creates a new instance and returns it.
     * The method ensures that only one instance of the WebDriver is created during the test session (Singleton pattern).
     *
     * @return WebDriver instance - either an existing one or a newly created one.
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            driver = WebFactory();
            driver.manage().window().maximize();
        }
        return driver;
    }

    /**
     * This method shuts down the WebDriver instance by quitting the browser and releasing resources.
     * It ensures the WebDriver is closed properly, and sets the driver variable to null to indicate it is no longer in use.
     * This method is typically called at the end of a test to clean up the WebDriver instance.
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
