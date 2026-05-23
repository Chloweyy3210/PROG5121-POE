/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userregistration;

/**
 *
 * @author Aluwani
 */

import java.util.regex.Pattern;

/**
 * Regex patterns referenced from: Oracle Java Documentation
 * https://docs.oracle.com/javase/8/docs/api/java/util/regex/Pattern.html
 * @author Your Name
 */
public class Login {
    // Store registered user details
    private String savedUsername;
    private String savedPassword; 
    private String savedCellNumber;
    private String firstName;
    private String lastName;

    // Constructor
    public Login() {
        this.savedUsername = "";
        this.savedPassword = "";
        this.savedCellNumber = "";
        this.firstName = "";
        this.lastName = "";
    }

    // 1. Check username: must contain _ and be <= 5 chars
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // 2. Check password: 8+ chars, capital, number, special char
    public boolean checkPasswordComplexity(String password) {
        // Regex     breakdown: (?=.*[A-Z])=capital, (?=.*\d)=number, (?=.*[@#$%^&+=!])=special, .{8,}=8+ chars
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.matches(regex, password);
    }

    // 3. Check SA cell: +27 followed by 9 digits, total 12 chars max
    public boolean checkCellPhoneNumber(String cellNumber) {
        String regex = "^\\+27[0-9]{9}$";
        return Pattern.matches(regex, cellNumber);
    }

    // 4. Register user
    public String registerUser(String username, String password, String cellNumber, String fName, String lName) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell number is incorrectly formatted or does not contain international code.";
        }
        
        // If all validations pass, save the user
        this.savedUsername = username;
        this.savedPassword = password;
        this.savedCellNumber = cellNumber;
        this.firstName = fName;
        this.lastName = lName;
        
        return "User registered successfully.";
    }

    // 5. Login user - returns true if details match
    public boolean loginUser(String username, String password) {
        return username.equals(this.savedUsername) && password.equals(this.savedPassword);
    }

    // 6. Return login status message
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}