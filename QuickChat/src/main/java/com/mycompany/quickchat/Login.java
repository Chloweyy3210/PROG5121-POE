package com.mycompany.quickchat;


public class Login {

  // Instance variables
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    
    //Constructor - stores user registration details
    public Login(String username, String password, String cellPhoneNumber,
                 String firstName, String lastName) {
        this.username        = username;
        this.password        = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.firstName       = firstName;
        this.lastName        = lastName;
    }
    
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        if (password.length() < 8) {
            return false;
        }

        boolean hasCapital = false;
        boolean hasNumber  = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c))      { hasCapital = true; }
            if (Character.isDigit(c))          { hasNumber  = true; }
            if (!Character.isLetterOrDigit(c)) { hasSpecial = true; }
        }

        return hasCapital && hasNumber && hasSpecial;
    }
    
    public boolean checkCellPhoneNumber() {
        // Must start with + followed by 9 to 12 digits
        String regex = "^\\+\\d{9,12}$";
        return cellPhoneNumber.matches(regex);
    }

    //Validates username, password, and cell number.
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
        return "Username successfully captured.\n"
             + "Password successfully captured.\n"
             + "Cell phone number successfully added.\n"
             + "User registered successfully.";
    }

     //Returns true if both username and password match stored values.
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername)
            && this.password.equals(enteredPassword);
    }

     //Returns a welcome message on success or an error on failure
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + " " + lastName
                 + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getters
    public String getFirstName()  { return firstName; }
    public String getLastName()   { return lastName;  }
    public String getUsername()   { return username;  }
}