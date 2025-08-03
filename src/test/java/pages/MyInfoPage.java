package pages;

import control.WebUI;
import org.openqa.selenium.By;
import org.testng.Assert;
import java.util.HashMap;

import static control.Browsers.waitLoadPage;
import static control.WaitElements.waitForSelect;
import static control.WaitElements.waitForVisibleElement;
import static control.WebUI.*;

/*
title: Info Manager
path: web/index.php/pim/viewPersonalDetails/empNumber/*
 */

public class MyInfoPage extends CommonPage{
    // Locators for the button Search element
    private static final By txtFirstName = By.name("firstName");
    private static final By txtMiddleName = By.name("middleName");
    private static final By txtLastName = By.name("lastName");
    private static final By txtEmployeeId = By.xpath("//label[text()='Employee Id']/../..//input");
    private static final By txtOtherId = By.xpath("//label[text()='Other Id']/../..//input");
    private static final By txtDriversLicenseNumber = By.xpath("//label[contains(text(),'License Number')]/../..//input");
    private static final By txtLicenseExpiryDate = By.xpath("//label[text()='License Expiry Date']/../..//input");
    private static final By txtDateOfBirth = By.xpath("//label[text()='Date of Birth']/../..//input");
    private static final By selectNational = By.xpath("//label[text()='Nationality']/../..//div[@tabindex=0]");
    private static final By optionNationality = By.xpath("//label[text()='Nationality']/../..//div[@role='option']//span[text()='%s']");
    private static final By selectMarital = By.xpath("//label[text()='Marital Status']/../..//div[@tabindex=0]");
    private static final By optionMaritalStatus = By.xpath("//label[text()='Marital Status']/../..//span[text()='%s']");
    private static final By checkGender = By.xpath("//label[text()='%s']/..//input");
    private static final By btnSave = By.xpath("//p[text()=' * Required']/../button");
    private static final By notificationSuccess = By.xpath("//div[contains(@class,'oxd-toast-container')]//p[text()='Success']");
    private static final By iconLoading = By.xpath("//div[@class='oxd-form-loader']/div/div");
    private static By rdoGender = By.xpath("//label[text()='%s']");
    // Method to simulate the uploading of user information
    public static void uploadInfo(HashMap<String, String> users) {
        waitLoadPage();
        clearAndEnter(txtFirstName, users.get("firstName"));
        clearAndEnter(txtFirstName, users.get("firstName"));
        clearAndEnter(txtMiddleName, users.get("middleName"));
        clearAndEnter(txtLastName, users.get("lastName"));
        clearAndEnter(txtEmployeeId, users.get("employeeId"));
        clearAndEnter(txtOtherId, users.get("otherId"));
        clearAndEnter(txtDriversLicenseNumber, users.get("driversLicenseNumber"));
        waitForSelect(txtDateOfBirth, users.get("dateOfBirth"));
        waitForSelect(txtLicenseExpiryDate, users.get("licenseExpiryDate"));
        selectFormDropdown(selectNational, optionNationality, users.get("nationality"));
        selectFormDropdown(selectMarital, optionMaritalStatus, users.get("maritalStatus"));
        selectGender(users.get("gender"));
    }

    // Method to click the Save button
    public static void clickBtnSave() {
        webDriver.findElement(btnSave).click();
    }

    /**
     * This method checks whether a specific gender option is currently selected.
     *
     * @param option: The gender option (e.g., "Male" or "Female") to check.
     * @return Boolean: Returns true if the gender option is currently selected, otherwise false.
     */
    public static Boolean getCurrentGenderSelection(String option) {
        return isSelected(rdoGender, option);
    }

    /***
     * Method to select gender if radio button is not selected
     * @param option: The gender option (e.g., "Male" or "Female") to check.
     */
    public static void selectGender(String option) {
        Boolean currentSelection = getCurrentGenderSelection(option);
        if (!currentSelection) {
            rdoGender = WebUI.getDynamicElement(rdoGender, option);
            webDriver.findElement(rdoGender).click();
        }
    }

    /***
     * Method to select a date from a date picker
     * @param locator:  The locator of the element to be verified.
     * @param optionDate: date you want to input
     */
    public static void selectDate(By locator, String optionDate) {
        webDriver.findElement(locator).click();
        locator = WebUI.getDynamicElement(locator, optionDate);
        webDriver.findElement(locator).click();
    }

    public static void verifyNotificationDisplay() {
        verifyElementDisplay(notificationSuccess);
    }

    public static void verifyIconLoadingDisplay() {
        verifyElementDisplay(iconLoading);
    }

    // Method to verify that all the information is correctly entered into the fields
    public static void verifyAllInformation(HashMap<String, String> user) {
        // Wait until all elements are visible and verify their values
        waitForVisibleElement(txtFirstName);
        Assert.assertEquals(getValue(txtFirstName), user.get("firstName"));
        Assert.assertEquals(getValue(txtMiddleName), user.get("middleName"));
        Assert.assertEquals(getValue(txtLastName), user.get("lastName"));
        Assert.assertEquals(getValue(txtEmployeeId), user.get("employeeId"));
        Assert.assertEquals(getValue(txtOtherId), user.get("otherId"));
        Assert.assertEquals(getValue(txtDriversLicenseNumber), user.get("driversLicenseNumber"));
        Assert.assertEquals(getValue(txtLicenseExpiryDate), user.get("licenseExpiryDate"));
        Assert.assertEquals(getTextElement(selectNational), user.get("nationality"));
        Assert.assertEquals(getTextElement(selectMarital), user.get("maritalStatus"));
        Assert.assertEquals(getValue(txtDateOfBirth), user.get("dateOfBirth"));
        Assert.assertTrue(isSelected(checkGender, "Female"), "true");
    }
}



