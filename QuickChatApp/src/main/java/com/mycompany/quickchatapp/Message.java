/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapp;

import java.util.ArrayList;
import java.util.Random;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;


public class Message {

    // Instance variables
    
    private int    messageNumber;   // passed in from QuickChat loop counter
    private String messageID;       // auto-generated 10-digit number
    private String recipientCell;
    private String messageText;
    private String messageHash;

    // Static arrays - shared across ALL Message objects in the session
   
    private static ArrayList<String> sentMessages        = new ArrayList<>();
    private static ArrayList<String> disregardedMessages = new ArrayList<>();
    private static ArrayList<String> storedMessages      = new ArrayList<>();
    private static ArrayList<String> messageHashes       = new ArrayList<>();
    private static ArrayList<String> messageIDs          = new ArrayList<>();
    private static ArrayList<String> sentRecipients      = new ArrayList<>();
    private static ArrayList<String> allMessageDetails   = new ArrayList<>();

    private static int totalSent = 0;

    // Constructor
    
    public Message(int messageNumber, String recipientCell, String messageText) {
        this.messageNumber = messageNumber;
        this.recipientCell = recipientCell;
        this.messageText   = messageText;
        this.messageID     = generateMessageID();
        this.messageHash   = createMessageHash();
    }

    
    
     //Generates a random 10-digit number as the unique message ID.
    private String generateMessageID() {
        Random rand = new Random();
        long id = (long)(rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    
    // Public methods (as specified in the task)
    
    
     //Returns true if the message ID is 10 or fewer characters long
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

     //Validates that the recipient number has an international code
  
    public String checkRecipientCell() {
        if (recipientCell.matches("^\\+\\d{9,12}$")) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number incorrectly formatted or does not contain "
             + "an international code. Please correct the number and try again.";
    }

    //Format: [first 2 chars of ID]:[messageNumber]:[FIRSTWORDLASTWORD]
    
    public String createMessageHash() {
        String idPrefix  = messageID.substring(0, 2);
        String[] words   = messageText.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord  = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");
        return (idPrefix + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    //Lets the user choose what to do with a completed message.
    
    public String SentMessage(int choice) {
        // Always record hash and ID regardless of choice
        messageHashes.add(messageHash);
        messageIDs.add(messageID);

        // Full detail string used in the report
        String detail = "Message ID: "   + messageID
                      + " | Hash: "      + messageHash
                      + " | Recipient: " + recipientCell
                      + " | Message: "   + messageText;

        switch (choice) {
            case 1:
                totalSent++;
                sentMessages.add(messageText);
                sentRecipients.add(recipientCell);
                allMessageDetails.add(detail);
                return "Message successfully sent.";

            case 2:
                disregardedMessages.add(messageText);
                return "Press 0 to delete the message.";

            case 3:
                storedMessages.add(messageText);
                allMessageDetails.add(detail);
                storeMessage();   // write to JSON file
                return "Message successfully stored.";

            default:
                return "Invalid option selected.";
        }
    }

    // Returns all sent messages as a formatted string.
    public String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages have been sent yet.";
        }
        StringBuilder sb = new StringBuilder("===== All Sent Messages =====\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            sb.append("\n[").append(i + 1).append("] ")
              .append(sentMessages.get(i)).append("\n");
        }
        return sb.toString();
    }

    //Returns the total number of messages sent.
    public int returnTotalMessages() {
        return totalSent;
    }

   
    public String storeMessage() {
        // Build a JSON object string for this message
        String jsonEntry = "  {\n"
            + "    \"messageID\": \""     + messageID    + "\",\n"
            + "    \"messageNumber\": "   + messageNumber + ",\n"
            + "    \"recipient\": \""     + recipientCell + "\",\n"
            + "    \"message\": \""       + messageText   + "\",\n"
            + "    \"messageHash\": \""   + messageHash   + "\"\n"
            + "  }";

        // Read existing file content
        File file = new File("messages.json");
        StringBuilder existing = new StringBuilder();

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    existing.append(line).append("\n");
                }
            } catch (IOException e) {
                System.out.println("Warning: Could not read existing JSON file.");
            }
        }

        // Build new JSON array content
        String newContent;
        String existingStr = existing.toString().trim();

        if (existingStr.isEmpty() || existingStr.equals("[]")) {
            // Start fresh array
            newContent = "[\n" + jsonEntry + "\n]";
        } else {
            // Append to existing array - remove last ] and add new entry
            int lastBracket = existingStr.lastIndexOf("]");
            String withoutClose = existingStr.substring(0, lastBracket).trim();
            
            if (withoutClose.endsWith(",")) {
                withoutClose = withoutClose.substring(0, withoutClose.length() - 1);
            }
            newContent = withoutClose + ",\n" + jsonEntry + "\n]";
        }

        // Write back to file
        try (FileWriter writer = new FileWriter("messages.json")) {
            writer.write(newContent);
            writer.flush();
        } catch (IOException e) {
            return "Error storing message: " + e.getMessage();
        }

        return "Message successfully stored.";
    }

    
    // Part 3 - Static array methods
   
    // Returns the sent messages array.
    public static ArrayList<String> getSentMessages() {
        return sentMessages;
    }

    // Returns the disregarded messages array.
    public static ArrayList<String> getDisregardedMessages() {
        return disregardedMessages;
    }

    //Returns the stored messages array.
    public static ArrayList<String> getStoredMessages() {
        return storedMessages;
    }

    // Returns the message hashes array.
    public static ArrayList<String> getMessageHashes() {
        return messageHashes;
    }

    // Returns the message IDs array.
    public static ArrayList<String> getMessageIDs() {
        return messageIDs;
    }

    // Returns the recipients array (parallel to sentMessages).
    public static ArrayList<String> getSentRecipients() {
        return sentRecipients;
    }

    // Returns the full detail strings used in the report.
    public static ArrayList<String> getAllMessageDetails() {
        return allMessageDetails;
    }

    // stored messages and returns the longest one.
    public static String getLongestMessage() {
        ArrayList<String> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);

        if (all.isEmpty()) {
            return "No messages available.";
        }

        String longest = all.get(0);
        for (String msg : all) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return longest;
    }

    
    //Finds and returns the message detail that matches the given ID.
    public static String searchByMessageID(String id) {
        for (String detail : allMessageDetails) {
            if (detail.contains("Message ID: " + id)) {
                return detail;
            }
        }
        return "No message found with ID: " + id;
    }

    
     //Returns all message details for a given recipient number.
    public static String searchByRecipient(String recipient) {
        StringBuilder sb = new StringBuilder();
        for (String detail : allMessageDetails) {
            if (detail.contains("Recipient: " + recipient)) {
                sb.append(detail).append("\n");
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return "No messages found for recipient: " + recipient;
    }

   
     //Finds and removes the message matching the given hash
    public static String deleteByHash(String hash) {
        String hashUpper = hash.toUpperCase();
        String foundDetail = null;

        // Search allMessageDetails for matching hash
        for (String detail : allMessageDetails) {
            if (detail.contains("Hash: " + hashUpper)) {
                foundDetail = detail;
                break;
            }
        }

        if (foundDetail == null) {
            return "No message found with hash: " + hash;
        }

        // Extract the message text from the detail string
        String msgText = "";
        String[] parts = foundDetail.split("\\|");
        for (String part : parts) {
            if (part.trim().startsWith("Message:")) {
                msgText = part.trim().substring("Message:".length()).trim();
                break;
            }
        }

        // Remove from arrays
        allMessageDetails.remove(foundDetail);
        messageHashes.remove(hashUpper);
        sentMessages.remove(msgText);
        storedMessages.remove(msgText);

        return "Message: \"" + msgText + "\" successfully deleted.";
    }

     // Returns a full formatted report of all sent and stored messages.
    public static String displayReport() {
        if (allMessageDetails.isEmpty()) {
            return "No messages to report.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n============ MESSAGE REPORT ============\n");
        for (int i = 0; i < allMessageDetails.size(); i++) {
            sb.append("\n[").append(i + 1).append("] ")
              .append(allMessageDetails.get(i)).append("\n");
        }
        sb.append("========================================\n");
        return sb.toString();
    }

   
    public static void loadStoredMessagesFromJSON() {
        File file = new File("messages.json");

        if (!file.exists()) {
            System.out.println("No stored messages file found (messages.json).");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder sb      = new StringBuilder();
            String line;

            // Read entire file into a string
            while ((line = reader.readLine()) != null) {
                sb.append(line.trim());
            }

            String content = sb.toString();

            // Split on "}" to get individual message blocks
            String[] blocks = content.split("\\}");

            int loaded = 0;
            for (String block : blocks) {
                // Each block should contain our fields
                String msgID     = extractJsonValue(block, "messageID");
                String recipient = extractJsonValue(block, "recipient");
                String message   = extractJsonValue(block, "message");
                String msgHash   = extractJsonValue(block, "messageHash");

                if (!message.isEmpty()) {
                    if (!storedMessages.contains(message)) {
                        storedMessages.add(message);
                    }
                    String detail = "Message ID: "   + msgID
                                  + " | Hash: "      + msgHash
                                  + " | Recipient: " + recipient
                                  + " | Message: "   + message;

                    if (!allMessageDetails.contains(detail)) {
                        allMessageDetails.add(detail);
                    }
                    if (!messageHashes.contains(msgHash)) {
                        messageHashes.add(msgHash);
                    }
                    if (!messageIDs.contains(msgID)) {
                        messageIDs.add(msgID);
                    }
                    loaded++;
                }
            }

            if (loaded > 0) {
                System.out.println(loaded + " stored message(s) loaded from JSON.");
            }

        } catch (IOException e) {
            System.out.println("Error reading JSON file: " + e.getMessage());
        }
    }

    
    private static String extractJsonValue(String block, String key) {
        // Pattern to find: "key": "value"
        String search = "\"" + key + "\":";
        int start = block.indexOf(search);
        if (start == -1) return "";

        start += search.length();

        // Skip whitespace
        while (start < block.length() && block.charAt(start) == ' ') {
            start++;
        }

        // Check if value is a string (starts with ")
        if (start < block.length() && block.charAt(start) == '"') {
            start++; // skip opening quote
            int end = block.indexOf('"', start);
            if (end == -1) return "";
            return block.substring(start, end);
        }

        // Numeric value (no quotes)
        int end = start;
        while (end < block.length()
               && block.charAt(end) != ','
               && block.charAt(end) != '}') {
            end++;
        }
        return block.substring(start, end).trim();
    }

   
     //Clears all static arrays and counters.
    public static void resetAll() {
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessages.clear();
        messageHashes.clear();
        messageIDs.clear();
        sentRecipients.clear();
        allMessageDetails.clear();
        totalSent = 0;
    }

    // Getters
    public String getMessageID()     { return messageID;     }
    public int    getMessageNumber() { return messageNumber; }
    public String getRecipientCell() { return recipientCell; }
    public String getMessageText()   { return messageText;   }
    public String getMessageHash()   { return messageHash;   }
}

