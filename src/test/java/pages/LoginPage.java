package pages;

import org.openqa.selenium.By;

import static control.WaitElements.waitForVisibleElement;

/*
title: Login Management
path: web/index.php/auth/login
 */

public class LoginPage extends CommonPage {
    // Instance of WebDriver to interact with the web page
    private static final By txtUsername = By.name("username"); // Locators for the txtUsername element
    private static final By txtPassword = By.name("password");
    private static final By btnLogin = By.cssSelector("button[type='submit']");// Locators for the button Login element

    /***
     *  Method to perform login by entering username, password, and clicking the login button
     * @param username: value you want to enter the username field
     * @param password: value you want to enter the password field
     */
    public static void loginWebsite(String username, String password) {
        // Wait to ensure elements are fully loaded
        waitForVisibleElement(txtUsername);
        webDriver.findElement(txtUsername).sendKeys(username);
        webDriver.findElement(txtPassword).sendKeys(password);
        webDriver.findElement(btnLogin).click();
    }
}

