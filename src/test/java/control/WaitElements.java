package control;

import drivers.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import static constants.TimeOut.*;
import static pages.MyInfoPage.selectDate;

public class WaitElements {
    /***
     * his method waits for a web element to become visible within a specified timeout period.
     * @param locator: locator The By locator used to find the element on the page.
     */

    public static void waitForVisibleElement(By locator) {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), LOAD_SECOND.getSeconds());
        try {
            // Wait for the element to be present and return it
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            // Handle timeout scenario, you can return null or throw an exception based on your needs
            throw new RuntimeException("Element not found: " + locator + "\nError: " + e);
        }
    }

    public static void waitForSelect(By locator, String input) {
        Wait<WebDriver> wait =
                new FluentWait<>(DriverManager.getDriver())
                        .withTimeout(CLICK_SECOND.getSeconds())
                        .pollingEvery(POLLINGEVERY.getSeconds())
                        .ignoring(ElementNotInteractableException.class);
        wait.until(d -> {
            WebElement el = d.findElement(locator);
            if (el.isDisplayed() && el.isEnabled()) {
                selectDate(locator, input);
                // Delete old data before importing new
                el.sendKeys(Keys.CONTROL, "a", Keys.DELETE);
                // Enter data into the field
                el.sendKeys(input);
                // Returns the element after manipulation
                return el;
            }
            // Returns null if the element cannot be interacted with
            return null;
        });
    }
}
