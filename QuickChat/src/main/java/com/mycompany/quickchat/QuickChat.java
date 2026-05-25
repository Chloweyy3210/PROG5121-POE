package com.mycompany.quickchat;

import java.util.Scanner;

public class QuickChat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        // STEP 1 – REGISTRATION
        System.out.println("========================================");
        System.out.println("   Welcome to QuickChat Register      ");
        System.out.println("========================================\n");

        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter a username: ");
        String username = input.nextLine();

        System.out.print("Enter a password: ");
        String password = input.nextLine();

        System.out.print("Enter your cell number with SA code: ");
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

        // STEP 2 – LOGIN
        System.out.println("========================================");
        System.out.println("            Please Log In               ");
        System.out.println("========================================\n");

        System.out.print("Enter your username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter your password: ");
        String loginPass = input.nextLine();

        String loginStatus = userLogin.returnLoginStatus(loginUser, loginPass);
        System.out.println("\n" + loginStatus + "\n");

        // Stop if login failed
        if (!userLogin.loginUser(loginUser, loginPass)) {
            System.out.println("Login unsuccessful. Please restart the application.");
            input.close();
            return;
        }

        // STEP 3 – WELCOME + ASK HOW MANY MESSAGES
        System.out.println("========================================");
        System.out.println("        Welcome to QuickChat.           ");
        System.out.println("========================================\n");

        System.out.print("How many messages would you like to send? ");
        int numMessages = Integer.parseInt(input.nextLine().trim());

        // messageCounter is passed into each Message object as the message number
        int messageCounter = 0;

        // STEP 4 – MAIN MENU LOOP
        boolean running = true;

        while (running) {

            System.out.println("\n===========================");
            System.out.println("      QuickChat Menu       ");
            System.out.println("===========================");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");

            int menuChoice = Integer.parseInt(input.nextLine().trim());

            switch (menuChoice) {

                //  OPTION 1: SEND MESSAGES 
                case 1:
                    for (int i = 0; i < numMessages; i++) {

                        System.out.println("\n--- Composing message "
                                + (i + 1) + " of " + numMessages + " ---");

                        System.out.print("Recipient cell number (e.g. +27XXXXXXXXX): ");
                        String recipient = input.nextLine();

                        System.out.print("Enter message (max 250 characters): ");
                        String msgText = input.nextLine();

                        // Validate message length
                        if (msgText.length() > 250) {
                            int over = msgText.length() - 250;
                            System.out.println("Message exceeds 250 characters by "
                                    + over + "; please reduce the size.");
                            i--;   // retry this slot
                            continue;
                        }

                        // Create the Message object
                        // Constructor: Message(int messageNumber, String recipient, String text)
                        messageCounter++;
                        Message msg = new Message(messageCounter, recipient, msgText);

                        // Show validation and auto-generated info
                        System.out.println(msg.checkRecipientCell());
                        System.out.println("Message ID generated: " + msg.getMessageID());
                        System.out.println("Message Hash: "         + msg.getMessageHash());

                        // Ask what to do with the message
                        System.out.println("\nWhat would you like to do?");
                        System.out.println("1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message to send later");
                        System.out.print("Choose an option: ");

                        int sendChoice = Integer.parseInt(input.nextLine().trim());

                        // SentMessage has capital S – matches task spec and Message class
                        String sendResult = msg.SentMessage(sendChoice);
                        System.out.println(sendResult);

                        // If discarded, undo counter and retry the slot
                        if (sendChoice == 2) {
                            messageCounter--;
                            i--;
                        }
                    }

                    // Display summary after all messages processed
                    // Use a temporary Message just to access static methods
                    Message summary = new Message(0, "+27000000000", "summary");
                    System.out.println("\nTotal messages sent: " + summary.returnTotalMessages());
                    System.out.println(summary.printMessages());
                    break;

                // OPTION 2: COMING SOON
                case 2:
                    System.out.println("Coming Soon.");
                    break;

                //  OPTION 3: QUIT
                case 3:
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please enter 1, 2, or 3.");
            }
        }

        input.close();
    }
}