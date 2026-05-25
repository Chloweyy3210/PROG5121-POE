package com.mycompany.quickchat;

import java.util.ArrayList;
import java.util.Random;


public class Message {

    // Instance variables
    private int    messageNumber;  
    private String messageID;      
    private String recipientCell;
    private String messageText;
    private String messageHash;

    // Static variables shared across all Message objects
    private static ArrayList<String> allMessages   = new ArrayList<>();
    private static int               totalSent      = 0;

    public Message(int messageNumber, String recipientCell, String messageText) {
        this.messageNumber  = messageNumber;
        this.recipientCell  = recipientCell;
        this.messageText    = messageText;
        this.messageID      = generateMessageID();   // auto-generate ID first
        this.messageHash    = createMessageHash();   // then build hash using ID
    }
    
    // Generates a random 10-digit number as the message ID.
    private String generateMessageID() {
        Random rand = new Random();
        long id = (long)(rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    //public methods
     //Returns true if message ID is not more than 10 characters.
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    
    public String checkRecipientCell() {
        String regex = "^\\+\\d{9,12}$";
        if (recipientCell.matches(regex)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number incorrectly formatted or does not contain "
                 + "an international code. Please correct the number and try again.";
        }
    }

    
     // [first 2 digits of messageID]:[messageNumber]:[FIRSTWORDLASTWORD]
    public String createMessageHash() {
        String idPrefix  = messageID.substring(0, 2);
        String[] words   = messageText.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord  = words[words.length - 1];

        // Strip any trailing punctuation from last word
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");

        String hash = idPrefix + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    
    public String SentMessage(int choice) {
        switch (choice) {
            case 1:
                totalSent++;
                String entry = "Message ID: "   + messageID
                             + "\nMessage Hash: " + messageHash
                             + "\nRecipient: "    + recipientCell
                             + "\nMessage: "      + messageText;
                allMessages.add(entry);
                return "Message successfully sent.";

            case 2:
                return "Press 0 to delete the message.";

            case 3:
                return "Message successfully stored.";

            default:
                return "Invalid option selected.";
        }
    }

    
    public String printMessages() {
        if (allMessages.isEmpty()) {
            return "No messages have been sent yet.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("===== All Sent Messages =====\n");
        for (int i = 0; i < allMessages.size(); i++) {
            sb.append("\n--- Message ").append(i + 1).append(" ---\n");
            sb.append(allMessages.get(i)).append("\n");
        }
        return sb.toString();
    }

    
    //Returns the total number of messages sent.
    public int returnTotalMessages() {
        return totalSent;
    }

    
     //Research method - returns the message as a JSON-style string.
    public String storeMessage() {
        return "{\n"
             + "  \"messageID\": \""     + messageID    + "\",\n"
             + "  \"messageNumber\": "   + messageNumber + ",\n"
             + "  \"recipient\": \""     + recipientCell + "\",\n"
             + "  \"message\": \""       + messageText   + "\",\n"
             + "  \"messageHash\": \""   + messageHash   + "\"\n"
             + "}";
    }

    
     //Clears static data between unit tests so tests are independent.
    public static void resetAll() {
        allMessages.clear();
        totalSent = 0;
    }

    // Getters
    public String getMessageID()     { return messageID;     }
    public int    getMessageNumber() { return messageNumber;  }
    public String getRecipientCell() { return recipientCell;  }
    public String getMessageText()   { return messageText;    }
    public String getMessageHash()   { return messageHash;    }
}