/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.userregistration;
import java.util.Scanner;

public class UserRegistration {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login loginSystem = new Login();
        
        System.out.println("=== USER REGISTRATION ===");
        System.out.print("Enter first name: ");
        String fName = input.nextLine();
        
        System.out.print("Enter last name: ");
        String lName = input.nextLine();
        
        System.out.print("Enter username: ");
        String username = input.nextLine();
        
        System.out.print("Enter password: ");
        String password = input.nextLine();
        
        System.out.print("Enter cell number with +27: ");
        String cell = input.nextLine();
        
        // Try to register
        String regResult = loginSystem.registerUser(username, password, cell, fName, lName);
        System.out.println(regResult);
        
        // Only allow login if registration was successful
        if (regResult.equals("User registered successfully.")) {
            System.out.println("\n=== USER LOGIN ===");
            System.out.print("Enter username to login: ");
            String loginUser = input.nextLine();
            
            System.out.print("Enter password to login: ");
            String loginPass = input.nextLine();
            
            // Show login message
            String loginResult = loginSystem.returnLoginStatus(loginUser, loginPass);
            System.out.println(loginResult);
        }
        
        input.close();
    }
}
