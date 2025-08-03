package model;

import static utils.RandomUtils.getIntegerRandom;
import static utils.RandomUtils.getRandomString;

public class Account {
    String[] employeeNames = {"Timothy", "Peter", "Ranga  Akunuri"};
    String userRole = "Admin";
    String employeeName;
    String status = "Enabled";
    String userName;
    String password = "Gii12345";
    String confirmPassword = "Gii12345";


    public Account() {
        // Generate a random userName
        userName = generateRandomUserName();
        employeeName = getRandomEmployeeName();
    }

    private String generateRandomUserName() {
        return "Gii_" + getIntegerRandom();
    }

    private String getRandomEmployeeName() {
        return getRandomString(employeeNames);
    }
    public String getEmployeeName()
    {
        return employeeName;
    }

    public String getUserRole() {
        return userRole;
    }

    public String getStatus() {
        return status;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }
}