package tests;

import drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import utils.ConfigReader;

import static pages.LoginPage.loginWebsite;

public class BaseTest {
    private static final WebDriver webDriver = DriverManager.getDriver(); 
    private static final String username = ConfigReader.getProperties("username");
    private static final String password = ConfigReader.getProperties("password");

    /*
    S1: https://opensource-demo.orangehrmlive.com/
    S2: perform login (Username: Admin; password: admin123)
    */
    // Create a static WebDriver instance to interact with the web browser
    @BeforeTest
    public static void navigateToWeb() {
        // Use the provided WebDriver instance to navigate to the specified URL
        webDriver.navigate().to(ConfigReader.getProperties("url.orangehrm"));
        // Perform login actions (enter username, password, and click login button)
        loginWebsite(username, password);
    }

    //Method to close the browser
    @AfterTest
    public static void closeBrowser() {
        DriverManager.quitDriver();
    }
}
