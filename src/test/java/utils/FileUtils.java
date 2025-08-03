package utils;

import constants.Paths;
import drivers.DriverManager;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

import java.io.File;

import static constants.TimeOut.DOWNLOAD;
import static constants.TimeOut.POLLINGEVERY;

public class FileUtils {

    /***
     * The method to check if the file exists or not
     * @return true if file existed or returns false otherwise
     */
    public static Boolean isFileExist(String path) {
        File downloadFile = new File(path);
        return downloadFile.exists();
    }

    /***
     * The method to delete file if file is existed
     */
    public static void deleteFileExisted(String path) {
        File downloadFile = new File(path);
        if (isFileExist(path)) {
            downloadFile.delete();
        }
    }

    /***
     * The method to wait download file
     * @param fileName: the name of file you want to download
     */
    public static void waitForFileDownloaded(String fileName) {
        FluentWait<WebDriver> wait = new FluentWait<>(DriverManager.getDriver())
                // Maximum time to wait until the file is downloaded
                .withTimeout(DOWNLOAD.getSeconds())
                // Check frequency every 1 second (1000 milliseconds).
                .pollingEvery(POLLINGEVERY.getSeconds())
                //Ignore exceptions like NoSuchElementException and StaleElementReferenceException during testing.
                .ignoring(NoSuchElementException.class, StaleElementReferenceException.class);
        wait.until((x) -> {
            File[] files = new File(Paths.DOWNLOAD_PATH).listFiles();
            for (File file : files) {
                // If a file with a matching name is found, return 'true' to end the wait loop.
                if (file.getName().equals(fileName)) {
                    return true;
                }
            }
            return false;
        });
    }
}

