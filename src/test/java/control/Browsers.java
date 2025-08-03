package control;

import drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

import static constants.TimeOut.LOAD_SECOND;

public class Browsers {

    private static final By iconLoading = By.xpath("//div[@class='oxd-loading-spinner']");

    public static void openNewTab() {
        DriverManager.getDriver().switchTo().newWindow(WindowType.TAB);
    }

    public static void switchToTabByIndex(int index) {
        List<String> windowHandles = getWindowHandles();
        if (index < windowHandles.size()) {
            DriverManager.getDriver().switchTo().window(windowHandles.get(index));
        } else {
            throw new IndexOutOfBoundsException("Invalid tab index: " + index);
        }
    }

    public static void switchToLastTab() {
        List<String> windowHandles = getWindowHandles();
        DriverManager.getDriver().switchTo().window(windowHandles.get(windowHandles.size() - 1));
    }

    public static void switchToDefaultTab() {
        List<String> windowHandles = getWindowHandles();
        DriverManager.getDriver().switchTo().window(windowHandles.get(0));
    }

    private static List<String> getWindowHandles() {
        return new ArrayList<>(DriverManager.getDriver().getWindowHandles());
    }

    public static void openTabByUrl(String url) {
        DriverManager.getDriver().get(url);
    }

    // Method to reload the page
    public static void refresh() {
        DriverManager.getDriver().navigate().refresh();
    }

    public static void waitLoadPage() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), LOAD_SECOND.getSeconds());
        wait.until(ExpectedConditions.visibilityOfElementLocated(iconLoading));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(iconLoading));
    }
}
