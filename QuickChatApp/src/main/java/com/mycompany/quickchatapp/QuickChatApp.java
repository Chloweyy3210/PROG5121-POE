/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatapp;


import java.util.ArrayList;
import java.util.Scanner;


public class QuickChatApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        
        //  REGISTRATION
        
        System.out.println("=========================================");
        System.out.println("    Welcome to QuickChat - Register      ");
        System.out.println("=========================================\n");

        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter a username: ");
        String username = input.nextLine();

        System.out.print("Enter a password: ");
        String password = input.nextLine();

        System.out.print("Enter cell number SA code: ");
        String cellPhone = input.nextLine();

        // Create Login object and attempt registration
        Login userLogin = new Login(username, password, cellPhone, firstName, lastName);
        String regResult = userLogin.registerUser();
        System.out.println("\n" + regResult + "\n");

        // Stop if registration failed
        if (!regResult.contains("registered successfully")) {
            System.out.println("Registration unsuccessful. Please restart the application.");
            input.close();
            return;
        }

        // STEP 2 - LOGIN
        
        System.out.println("=========================================");
        System.out.println("             Please Log In               ");
        System.out.println("=========================================\n");

        System.out.print("Enter your username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter your password: ");
        String loginPass = input.nextLine();

        String loginResult = userLogin.returnLoginStatus(loginUser, loginPass);
        System.out.println("\n" + loginResult + "\n");

        // Stop if login failed
        if (!userLogin.loginUser(loginUser, loginPass)) {
            System.out.println("Login unsuccessful. Please restart the application.");
            input.close();
            return;
        }

        // Load any previously stored messages from JSON file
        Message.loadStoredMessagesFromJSON();

        // WELCOME + ASK HOW MANY MESSAGES TO SEND
        
        System.out.println("=========================================");
        System.out.println("         Welcome to QuickChat.           ");
        System.out.println("=========================================\n");

        System.out.print("How many messages would you like to send? ");
        int numMessages = Integer.parseInt(input.nextLine().trim());

        // messageCounter is passed into each Message object as the message number
        int messageCounter = 0;
        boolean running    = true;

        // STEP 4 - MAIN MENU LOOP
       
        while (running) {

            System.out.println("\n==================================");
            System.out.println("        QuickChat Menu            ");
            System.out.println("==================================");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Stored Messages");
            System.out.println("4) Quit");
            System.out.print("Choose an option: ");

            int menuChoice = Integer.parseInt(input.nextLine().trim());

            switch (menuChoice) {

                // OPTION 1: SEND MESSAGES
            
                case 1:
                    for (int i = 0; i < numMessages; i++) {

                        System.out.println("\n--- Composing message "
                                + (i + 1) + " of " + numMessages + " ---");

                        System.out.print("Enter recipient cell number with SA code: ");
                        String recipient = input.nextLine();

                        System.out.print("Enter your message with <=250 characters: ");
                        String msgText = input.nextLine();

                        // Validate message length before creating object
                        if (msgText.length() > 250) {
                            int over = msgText.length() - 250;
                            System.out.println("Message exceeds 250 characters by "
                                    + over + "; please reduce the size.");
                            i--;   // retry this message slot
                            continue;
                        }

                        // Create Message object - constructor: (int, String, String)
                        messageCounter++;
                        Message msg = new Message(messageCounter, recipient, msgText);

                        // Display validation and auto-generated fields
                        System.out.println(msg.checkRecipientCell());
                        System.out.println("Message ID generated: " + msg.getMessageID());
                        System.out.println("Message Hash: "         + msg.getMessageHash());

                        // Ask what to do with the messages written
                        System.out.println("\n1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message to send later");
                        System.out.print("Choose an option: ");

                        int sendChoice = Integer.parseInt(input.nextLine().trim());

                        // SentMessage - capital S matches the task spec
                        System.out.println(msg.SentMessage(sendChoice));

                        // If discarded, undo counter and retry the slot
                        if (sendChoice == 2) {
                            messageCounter--;
                            i--;
                        }
                    }

                    // Show total messages sent and all sent messages
                    Message summary = new Message(0, "+27000000000", "summary");
                    System.out.println("\nTotal messages sent: "
                            + summary.returnTotalMessages());
                    System.out.println(summary.printMessages());
                    break;

                // OPTION 2: COMING SOON
                
                case 2:
                    System.out.println("Coming Soon.");
                    break;

                // OPTION 3: STORED MESSAGES MENU (PART 3)
                
                case 3:
                    storedMessagesMenu(input);
                    break;

                // OPTION 4: QUIT
               
                case 4:
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please enter 1, 2, 3, or 4.");
            }
        }

        input.close();
    }

    // PART 3 - STORED MESSAGES SUB-MENU
    

    
     //Displays and handles the Part 3 stored messages features. Loops until the user chooses to go back to the main menu.
    private static void storedMessagesMenu(Scanner input) {

        boolean back = false;

        while (!back) {

            System.out.println("\n==================================");
            System.out.println("      Stored Messages Menu        ");
            System.out.println("==================================");
            System.out.println("a) Display sender and recipient of all stored messages");
            System.out.println("b) Display the longest stored message");
            System.out.println("c) Search for a message by ID");
            System.out.println("d) Search all messages for a recipient");
            System.out.println("e) Delete a message using its hash");
            System.out.println("f) Display full message ");
            System.out.println("g) Back to main menu");
            System.out.print("Choose an option (a - g): ");

            String choice = input.nextLine().trim().toLowerCase();

            switch (choice) {

                // a) Display sender and recipient of all stored messages
                case "a":
                    ArrayList<String> details = Message.getAllMessageDetails();

                    if (details.isEmpty()) {
                        System.out.println("No messages found.");
                    } else {
                        System.out.println("\n--- All Messages: Recipients ---");
                        for (int i = 0; i < details.size(); i++) {
                            // Extract the recipient from the detail string
                            String detail = details.get(i);
                            String[] parts = detail.split("\\|");
                            for (String part : parts) {
                                if (part.trim().startsWith("Recipient:")) {
                                    System.out.println("[" + (i + 1) + "] "
                                        + part.trim());
                                }
                            }
                        }
                    }
                    break;

                // b) Display the longest stored message
                case "b":
                    System.out.println("\nLongest message:");
                    System.out.println(Message.getLongestMessage());
                    break;

                // c) Search for a message by its ID
                case "c":
                    System.out.print("Enter the Message ID to search: ");
                    String searchID = input.nextLine().trim();
                    System.out.println(Message.searchByMessageID(searchID));
                    break;

                // d) Search all messages for a particular recipient
                case "d":
                    System.out.print("Enter recipient number to search: ");
                    String recipient = input.nextLine().trim();
                    System.out.println(Message.searchByRecipient(recipient));
                    break;

                // e) Delete a message using its hash
                case "e":
                    System.out.print("Enter the Message Hash to delete: ");
                    String hash = input.nextLine().trim();
                    System.out.println(Message.deleteByHash(hash));
                    break;

                // f) Display full message report
                case "f":
                    System.out.println(Message.displayReport());
                    break;

                // g) Go back to main menu
                case "g":
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option. Please enter a letter from a to g.");
            }
        }
    }
}

