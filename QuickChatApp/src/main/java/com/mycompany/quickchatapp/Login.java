/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapp;

public class Login {

    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;

     //stores all user registration details
    public Login(String username, String password, String cellPhoneNumber,
                 String firstName, String lastName) {
        this.username        = username;
        this.password        = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.firstName       = firstName;
        this.lastName        = lastName;
    }

    //Returns true if the username contains '_' AND is 5 or fewer characters.
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

   
     //Returns true if the password meets condition
    public boolean checkPasswordComplexity() {
        if (password.length() < 8) {
            return false;
        }
        boolean hasCapital = false;
        boolean hasNumber  = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))        hasCapital = true;
            if (Character.isDigit(c))            hasNumber  = true;
            if (!Character.isLetterOrDigit(c))   hasSpecial = true;
        }
        return hasCapital && hasNumber && hasSpecial;
    }

    // Returns true if the number starts with + followed by 9 to 12 digits.
    public boolean checkCellPhoneNumber() {
        return cellPhoneNumber.matches("^\\+\\d{9,12}$");
    }

     //Checks username, password and cell number in order.
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your "
                 + "username contains an underscore and is no more than five "
                 + "characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the "
                 + "password contains at least eight characters, a capital letter, "
                 + "a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain "
                 + "international code.";
        }
        return "User registered successfully.";
    }
    
     //Returns true if the entered username AND password match stored values.
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername)
            && this.password.equals(enteredPassword);
    }

     //Returns a welcome message on successful login, or an error on failure.
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + " " + lastName
                 + ", it is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }

    // Getters
    public String getFirstName()  { return firstName;  }
    public String getLastName()   { return lastName;   }
    public String getUsername()   { return username;   }
}