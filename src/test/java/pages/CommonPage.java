package pages;

import control.WebUI;
import drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static control.WebUI.clickOnElement;

/*
title: Home Page
path: web/index.php/dashboard/index
 */
public class CommonPage {
    // Instance of WebDriver to interact with the web page
    protected static WebDriver webDriver =  DriverManager.getDriver();
    protected static By itemMenu = By.xpath("//span[text()='%s']");

    /***
     *   Method to navigate to page you click
     * @param menuName : text value of item
     */
    public static void navigateToPage(String menuName) {
        // Locators for the itemAdmin element
        itemMenu = WebUI.getDynamicElement(itemMenu, menuName);
        // Call method clickOnElement to click item in the menu
        clickOnElement(itemMenu);
    }
}

