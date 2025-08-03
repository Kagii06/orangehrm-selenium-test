package model;

import java.util.HashMap;
import java.util.Random;

import static constants.Nationality.AMERICAN;

public class User {
    public static HashMap<String, String> getUserInfo () {

        Random rand = new Random();
        String[] firstNames = {"Anh", "Thanh", "Giang", "Vy", "Van","Tu"};
        String[] middleNames = {"Kieu", "Cong", "Minh", "Thao", "Ngoc","Ni"};
        String[] lastNames = {"Nguyen", "Vo", "Huynh", "Van", "Ho","Cong"};

        HashMap<String, String> users = new HashMap<>();
        users.put("firstName", firstNames[rand.nextInt(firstNames.length)]);
        users.put("middleName",middleNames[rand.nextInt(middleNames.length)]);
        users.put("lastName",lastNames[rand.nextInt(lastNames.length)]);
        users.put("employeeId", "ka01");
        users.put("otherId", "anh123");
        users.put("driversLicenseNumber", "5");
        users.put("licenseExpiryDate", "2024-01-01");
        users.put("nationality", AMERICAN.getNationality());
        users.put("maritalStatus", "Married");
        users.put("dateOfBirth", "2003-01-01");
        users.put("gender", "Female");
        return users;
    }
}
