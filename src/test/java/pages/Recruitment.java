package pages;

import constants.Paths;
import org.openqa.selenium.By;
import org.testng.Assert;

import static control.Browsers.waitLoadPage;
import static control.WaitElements.waitForVisibleElement;
import static control.WebUI.*;
import static utils.FileUtils.*;

public class Recruitment extends CommonPage {
    private static final By txtCandidateName = By.xpath("//label[text()='Candidate Name']/../..//input");
    private static final By btnSearch = By.xpath("//button[text()=' Search ']");
    private static By iconDownload = By.xpath("//div[contains(text(),'%s')]/../..//i[contains(@class,'bi-download')]");
    private static By optionCandidateName = By.xpath("//div[@role='listbox']//span[contains(text(),'%s')]");

    /***
     * The method to search candidate
     * @param candidateName: the name of candidate
     */
    public static void searchCandidate(String candidateName) {
        //input candidate you want to search
        inputCandidateName(candidateName);
        //click button Search
        clickOnElement(btnSearch);
    }

    /***
     * The method to input the name of the candidate
     * @param candidateName: the name of candidate
     */
    public static void inputCandidateName(String candidateName) {
        optionCandidateName = getDynamicElement(optionCandidateName, candidateName);
        //Wait until the website finishes loading
        waitLoadPage();
        //delete data and re-enter candidate
        clearAndEnter(txtCandidateName, candidateName);
        //wait until the element is visible
        waitForVisibleElement(optionCandidateName);
        //click the candidate's name option
        clickOnElement(optionCandidateName);
    }

    /***
     * The method to click to icon download
     * @param candidateName: the name of candidate you want to download file
     */
    public static void clickIconDownload(String candidateName) {
        iconDownload = getDynamicElement(iconDownload, candidateName);
        //wait until the element is visible
        waitForVisibleElement(iconDownload);
        //click icon download
        clickOnElement(iconDownload);
    }

    /***
     * The method to download file
     * @param candidateName: the name of candidate you want to download file
     * @param fileName: the name of file you download
     */
    public static void downloadFile(String candidateName, String fileName) {
        //delete if file existed
        deleteFileExisted(Paths.PATH_FILE);
        //search candidate you want to download file
        searchCandidate(candidateName);
        //click icon download
        clickIconDownload(candidateName);
        //wait for the file to download
        waitForFileDownloaded(fileName);
    }

    /***
     * The method to verify that the file is downloaded
     * @param fileName: the name of file you download
     */
    public static void verifyFileDownloaded(String fileName) {
        Assert.assertTrue(isFileExist(Paths.PATH_FILE), "true");
    }
}