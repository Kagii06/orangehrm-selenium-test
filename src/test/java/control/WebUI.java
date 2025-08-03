package control;

import drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

import static control.WaitElements.waitForVisibleElement;

public class WebUI {

    /***
     * This method takes a By element (which is an existing locator) and a string value to dynamically generate a new locator.
     * @param element : The original By locator that contains a placeholder for dynamic values.
     * @param values: The dynamic value to be inserted into the locator.
     * @return: A new By locator with the dynamic value inserted in the correct place.
     */

    public static By getDynamicElement(By element, String... values) {
        String locator = element.toString().split(": ")[1];
        return By.xpath(String.format(locator, values));
    }

    /***
     *
     * @param locator: The locator of the element to be verified.
     * @return the value of the element
     */
    public static String getValue(By locator) {
        return DriverManager.getDriver().findElement(locator).getAttribute("value");
    }

    /***
     * This method retrieves the "value" attribute of an element located by the given locator
     * @param locator: element wants to get value
     * @return the internal content of the element
     */
    public static String getTextElement(By locator) {
        return DriverManager.getDriver().findElement(locator).getText();
    }

    /***
     * This method to check if the radio button is selected or not
     * @param locator: element wants to get value
     * @return true if radio button is selected, else return false
     */
    public static Boolean isSelected(By locator, String option) {
        locator = WebUI.getDynamicElement(locator, option);
        WebElement radioButton = DriverManager.getDriver().findElement(locator);
        // Check if the radio button is selected or not
        return radioButton.isSelected();
    }

    public static void clickOnElement(By locator) {
        waitForVisibleElement(locator);
        DriverManager.getDriver().findElement(locator).click();
    }

    /***
     * Method to upload image
     * @param locator : element to insert file image
     * @param fileName: path to get image you want to upload
     */
    public static void uploadImage(By locator, String fileName) {
        DriverManager.getDriver().findElement(locator).sendKeys(fileName);
    }

    /***
     * // Method to select an option from a dropdown or select element
     * @param locatorIcon: The locator of the icon element to be verified.
     * @param locatorOption: The locator's option of the element to be verified.
     * @param option: the option you want to select
     */
    public static void selectFormDropdown(By locatorIcon, By locatorOption, String option) {
        DriverManager.getDriver().findElement(locatorIcon).click();
        //Get dynamic option based on the input value
        locatorOption = WebUI.getDynamicElement(locatorOption, option);
        DriverManager.getDriver().findElement(locatorOption).click();
    }

    /***
     * Method to clear and enter the value for the locator
     * @param locator: element wants to get insert value
     * @param content: value you want to input
     */
    public static void clearAndEnter(By locator, String content) {
        DriverManager.getDriver().findElement(locator).sendKeys(Keys.CONTROL, "a", Keys.DELETE);
        DriverManager.getDriver().findElement(locator).sendKeys(content);
    }

    /***
     * Method to verify that the element is display
     * @param locator: element wants to verify that it's display
     */
    public static void verifyElementDisplay(By locator) {
        // Wait until the element is visible
        waitForVisibleElement(locator);
        // Assert that the element is displayed
        Assert.assertTrue(elementIsDisplay(locator), "true");
    }

    public static Boolean elementIsDisplay(By locator)
    {
        return DriverManager.getDriver().findElement(locator).isDisplayed();
    }

    public static List<WebElement> getElements(By locator) {
        // Wait for the element to be visible on the page
        waitForVisibleElement(locator);
        // Find all matching elements (returns a list of WebElements)
        List<WebElement> contents = DriverManager.getDriver().findElements(locator);
        return contents;
    }
}
