package pages;

import model.Account;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.ConfigReader;

import static control.Browsers.*;
import static control.WaitElements.waitForVisibleElement;
import static control.WebUI.*;

/*
title: User Management
path: web/index.php/admin/viewSystemUsers
 */
public class AdminPage extends CommonPage {
    // Locators for the button Search element
    private static final By btnSearch = By.cssSelector("button[type='submit']");
    private static final By txtUsername = By.xpath("//label[text()='Username']/../..//input");
    private static final By btnAdd = By.xpath("//button[text()= ' Add ']");
    private static final By iconUserRole = By.xpath("//label[text()='User Role']/../..//i");
    private static final By optionUserRole = By.xpath("//label[text()='User Role']/../..//span[text()='%s']");
    private static final By txtEmployeeName = By.xpath("//label[text()='Employee Name']/../..//input");
    private static final By iconStatus = By.xpath("//label[text()='Status']/../..//i");
    private static final By optionStatus = By.xpath("//label[text()='Status']/../..//span[text()='%s']");
    private static final By txtPassword = By.xpath("//label[text()='Password']/../..//input");
    private static final By txtConfirmPassword = By.xpath("//label[text()='Confirm Password']/../..//input");
    private static final By btnSave = By.xpath("//button[@type='submit']");
    private static final By lblResult = By.xpath("//div[@class='oxd-table-card']//div[text()='%s']/../..//div[text()='%s']");
    private static By lblEmployeeName = By.xpath("//div[@class='oxd-table-card']//div[text()='%s']/../..//div[contains(text(),'%s')]");
    private static By lblUsername = By.xpath("//div[@class='oxd-table-card']//div[text()='%s']");
    private static By findName = By.xpath("//div[@role='cell']//div[text()='%s']");
    private static By optionEmployeeName = By.xpath("//div[@role='listbox']//span[contains(text(),'%s')]");

    /***
     * Method to input the username
     * @param nameUser: value entered into the username field
     */
    public static void searchByUsername(String nameUser) {
        // Locators for the txtUsername element
        waitForVisibleElement(txtUsername); // Wait to ensure elements are loaded
        webDriver.findElement(txtUsername).sendKeys(nameUser);
        webDriver.findElement(btnSearch).click();
    }

    /***
     *  Method to confirm that the user "Admin" appears in the search results
     * @param valueUsername: text value of username in the table
     * @param expectedUsername: value to compare with result
     */
    public static void confirmFindUser(String valueUsername, String expectedUsername) {
        // Locators for the Username element value on the table
        findName = getDynamicElement(findName, valueUsername);
        waitForVisibleElement(findName); // Wait to ensure elements are loaded
        // Get the text of the found name (should be "Admin") from the table cell
        String findNameUser = getTextElement(findName);
        // Assert that the name found is "Admin"
        Assert.assertEquals(findNameUser, expectedUsername);
    }

    //Method to click button Add
    public static void clickBtnAdd() {
        clickOnElement(btnAdd);
    }

    //Method to open new tab Use Management
    public static void openNewTabViewUsers() {
        // Open a new window/tab with a different URL
        openNewTab();
        openTabByUrl(ConfigReader.getProperties("url.viewSystemUsers"));
    }

    //Input method to add users
    public static void inputEmployeeName(String employeeName) {
        optionEmployeeName = getDynamicElement(optionEmployeeName, employeeName);
        //input employee name of user
        clearAndEnter(txtEmployeeName, employeeName);
        //wait until the optionEmpolyeeName element appears
        waitForVisibleElement(optionEmployeeName);
        clickOnElement(optionEmployeeName);
    }

    //Method to add user
    public static void addUser(Account account) {
        //wait until the iconUserRole element appears
        waitForVisibleElement(iconUserRole);
        selectFormDropdown(iconUserRole, optionUserRole, account.getUserRole());
        selectFormDropdown(iconStatus, optionStatus, account.getStatus());
        clearAndEnter(txtUsername, account.getUserName());
        inputEmployeeName(account.getEmployeeName());
        clearAndEnter(txtPassword, account.getPassword());
        clearAndEnter(txtConfirmPassword, account.getConfirmPassword());
    }

    public static void clickSaveButton() {
        clickOnElement(btnSave);
        waitLoadPage();
    }

    //User verification method has been added successfully
    public static void verifyAdminInfo(Account account) {
        waitLoadPage();
        lblUsername = getDynamicElement(lblUsername, account.getUserName());
        lblEmployeeName = getDynamicElement(lblEmployeeName, account.getUserName(), account.getEmployeeName());
        By lblUserRole = getDynamicElement(lblResult, account.getUserName(), account.getUserRole());
        By lblStatus = getDynamicElement(lblResult, account.getUserName(), account.getStatus());
        verifyElementDisplay(lblUsername);
        verifyElementDisplay(lblEmployeeName);
        verifyElementDisplay(lblUserRole);
        verifyElementDisplay(lblStatus);
    }
}

