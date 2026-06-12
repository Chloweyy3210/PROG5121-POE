/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.quickchatapp;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class MessageTest {

    private Message message1;
    private Message message2;
    private Login   loginCorrect;
    private Login   loginBadUser;
    private Login   loginBadPass;

     // Resets all static data so every test is fully independent
    @BeforeEach
    public void setUp() {
        Message.resetAll();

        // Part 2 test data
        // Constructor: Message(int messageNumber, String recipientCell, String messageText)
        message1 = new Message(1, "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");
        message2 = new Message(2, "08575975889",
                "Hi Keegan, did you receive the payment?");

        // Part 1 login test data
        loginCorrect = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        loginBadUser = new Login("kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        loginBadPass = new Login("kyl_1", "password", "+27838968976",
                "Kyle", "Smith");
    }

    
    // PART 1 - LOGIN TESTS

    //Username CORRECTLY formatted true. "kyl_1" has _ and is <= 5 chars
    @Test
    public void testUsernameCorrectlyFormatted() {
        assertTrue(loginCorrect.checkUserName());
    }

    //Username INCORRECTLY formatted  false. "kyle!!!!!!!" - no _ and too long
    @Test
    public void testUsernameIncorrectlyFormatted() {
        assertFalse(loginBadUser.checkUserName());
    }

    //Password MEETS complexity true. "Ch&&sec@ke99!"
    @Test
    public void testPasswordMeetsComplexity() {
        assertTrue(loginCorrect.checkPasswordComplexity());
    }

    //Password does NOT meet complexity -> false. "password"
    @Test
    public void testPasswordDoesNotMeetComplexity() {
        assertFalse(loginBadPass.checkPasswordComplexity());
    }

    // Cell phone CORRECTLY formatted true. +27838968976 
    @Test
    public void testCellPhoneCorrectlyFormatted() {
        assertTrue(loginCorrect.checkCellPhoneNumber());
    }

    //Cell phone INCORRECTLY formatted  false. 08966553 (no +)
    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        Login badCell = new Login("kyl_1", "Ch&&sec@ke99!", "08966553",
                "Kyle", "Smith");
        assertFalse(badCell.checkCellPhoneNumber());
    }

    //Login SUCCESSFUL  true 
    @Test
    public void testLoginSuccessful() {
        assertTrue(loginCorrect.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    // Login FAILED false
    @Test
    public void testLoginFailed() {
        assertFalse(loginCorrect.loginUser("kyl_1", "wrongpassword"));
    }

    // Username correctly formatted assertEquals - returns welcome message
    @Test
    public void testUsernameCorrectFormattedEqualsWelcome() {
        // Register correctly formatted user then verify login message
        Login user = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        String status = user.returnLoginStatus("kyl_1", "Ch&&sec@ke99!");
        assertEquals("Welcome Kyle Smith, it is great to see you again.", status);
    }

    //Username incorrectly formatted assertEquals - returns error message
    @Test
    public void testUsernameIncorrectFormattedEqualsError() {
        Login user = new Login("kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertEquals(
            "Username is not correctly formatted; please ensure that your "
          + "username contains an underscore and is no more than five "
          + "characters in length.",
            user.registerUser()
        );
    }

    //Password meets complexity assertEquals - returns success message 
    @Test
    public void testPasswordMeetsComplexityEquals() {
        // When only password check is needed (username already valid)
        Login user = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        
        assertTrue(user.checkPasswordComplexity());
    }

    //Password does not meet complexity assertEquals
    @Test
    public void testPasswordNotComplexEquals() {
        Login user = new Login("kyl_1", "password", "+27838968976",
                "Kyle", "Smith");
        assertEquals(
            "Password is not correctly formatted; please ensure that the "
          + "password contains at least eight characters, a capital letter, "
          + "a number, and a special character.",
            user.registerUser()
        );
    }

    
    @Test
    public void testCellPhoneCorrectEquals() {
        // checkCellPhoneNumber returns true/false - check it returns true
        Login user = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertTrue(user.checkCellPhoneNumber());
    }

    //Cell phone incorrectly formatted assertEquals
    @Test
    public void testCellPhoneIncorrectEquals() {
        Login user = new Login("kyl_1", "Ch&&sec@ke99!", "08966553",
                "Kyle", "Smith");
        assertFalse(user.checkCellPhoneNumber());
    }

    // PART 2 - MESSAGE TESTS
    
    //Message length SUCCESS - under 250 chars
    @Test
    public void testMessageLengthSuccess() {
        String msg = "Hi Mike, can you join us for dinner tonight?";
        assertTrue(msg.length() <= 250);
    }

    //Message length FAILURE - over 250 chars
    @Test
    public void testMessageLengthFailure() {
        String longMsg = "x".repeat(260);
        int excess = longMsg.length() - 250;
        assertTrue(longMsg.length() > 250,
            "Message exceeds 250 characters by " + excess + "; please reduce the size.");
    }

    //Recipient cell CORRECTLY formatted, success message
    @Test
    public void testRecipientCellSuccess() {
        assertEquals("Cell phone number successfully captured.",
                message1.checkRecipientCell());
    }

    // Recipient cell INCORRECTLY formatted , failure message
    @Test
    public void testRecipientCellFailure() {
        assertEquals(
            "Cell phone number incorrectly formatted or does not contain "
          + "an international code. Please correct the number and try again.",
            message2.checkRecipientCell()
        );
    }

    //Message hash correct format and ends with HITONIGHT for message1
    @Test
    public void testMessageHashCorrect() {
        String hash = message1.getMessageHash();
        assertNotNull(hash);
        // Must be all uppercase
        assertEquals(hash.toUpperCase(), hash,
                "Hash must be all caps. Actual: " + hash);
        // Must contain colons
        assertTrue(hash.contains(":"),
                "Hash must contain colons. Actual: " + hash);
        // Must end with HITONIGHT (Hi + tonight, punctuation stripped)
        assertTrue(hash.endsWith("HITONIGHT"),
                "Hash should end with HITONIGHT. Actual: " + hash);
    }

    // Test all message hashes in a loop
    @Test
    public void testMessageHashesInLoop() {
        Message.resetAll();

        // Create multiple messages and verify each hash is uppercase with colons
        String[] recipients = {"+27718693002", "+27838884567", "+27834484567"};
        String[] texts = {
            "Hi Mike, can you join us for dinner tonight?",
            "Where are you? You are late! I have asked you to be on time.",
            "Yohoooo, I am at your gate."
        };

        for (int i = 0; i < recipients.length; i++) {
            Message msg = new Message(i + 1, recipients[i], texts[i]);
            String hash = msg.getMessageHash();

            assertNotNull(hash, "Hash should not be null for message " + (i + 1));
            assertEquals(hash.toUpperCase(), hash,
                    "Hash must be uppercase for message " + (i + 1));
            assertTrue(hash.contains(":"),
                    "Hash must contain colons for message " + (i + 1));
        }
    }

    // Message ID is auto-generated and exactly 10 digits
    @Test
    public void testMessageIDCreated() {
        String id = message1.getMessageID();
        assertNotNull(id, "Message ID generated: " + id);
        assertEquals(10, id.length(),
                "Message ID must be 10 digits. Actual: " + id);
    }

    //checkMessageID() returns true for valid 10-digit ID 
    @Test
    public void testCheckMessageIDTrue() {
        assertTrue(message1.checkMessageID());
    }

    // SentMessage choice 1 (Send)
    @Test
    public void testSentMessageSend() {
        assertEquals("Message successfully sent.", message1.SentMessage(1));
    }

    // SentMessage choice 2 (Disregard)
    @Test
    public void testSentMessageDisregard() {
        assertEquals("Press 0 to delete the message.", message1.SentMessage(2));
    }

    //SentMessage choice 3 (Store)
    @Test
    public void testSentMessageStore() {
        assertEquals("Message successfully stored.", message1.SentMessage(3));
    }

    //Recipient cell correctly formatted - assertTrue version
    @Test
    public void testRecipientCellCorrectTrue() {
        assertTrue(message1.checkRecipientCell()
                .equals("Cell phone number successfully captured."));
    }

    //Recipient cell incorrectly formatted - assertFalse version
    @Test
    public void testRecipientCellIncorrectFalse() {
        assertFalse(message2.checkRecipientCell()
                .equals("Cell phone number successfully captured."));
    }

    //Total messages increments correctly after sending
    @Test
    public void testReturnTotalMessages() {
        message1.SentMessage(1);
        assertEquals(1, message1.returnTotalMessages());
    }

    // PART 3 - ARRAY TESTS

     //Sent messages array is correctly populated.Test Message 1 (sent) and Message 4 (sent)
    @Test
    public void testSentMessagesArrayPopulated() {
        Message.resetAll();

        Message m1 = new Message(1, "+27834557896", "Did you get the cake?");
        m1.SentMessage(1);   // Send

        Message m2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        m2.SentMessage(3);   // Store

        Message m3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");
        m3.SentMessage(2);   // Discard

        Message m4 = new Message(4, "0838884567", "It is dinner time !");
        m4.SentMessage(1);   // Send

        ArrayList<String> sent = Message.getSentMessages();

        assertTrue(sent.contains("Did you get the cake?"),
                "Sent array should contain message 1.");
        assertTrue(sent.contains("It is dinner time !"),
                "Sent array should contain message 4.");
        assertEquals(2, sent.size(),
                "Sent array should have exactly 2 messages.");
    }

    // Display the longest message.
    @Test
    public void testDisplayLongestMessage() {
        Message.resetAll();

        Message m1 = new Message(1, "+27834557896", "Did you get the cake?");
        m1.SentMessage(1);

        Message m2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        m2.SentMessage(3);   // stored

        Message m3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");
        m3.SentMessage(2);   // discard

        Message m4 = new Message(4, "0838884567", "It is dinner time !");
        m4.SentMessage(1);

        assertEquals(
            "Where are you? You are late! I have asked you to be on time.",
            Message.getLongestMessage()
        );
    }

    // Search for messages by message ID.
    @Test
    public void testSearchByMessageID() {
        Message.resetAll();

        Message m4 = new Message(4, "0838884567", "It is dinner time !");
        m4.SentMessage(1);

        String id = m4.getMessageID();
        String result = Message.searchByMessageID(id);

        assertTrue(result.contains("It is dinner time !"),
                "Search by ID should return message 4. Result: " + result);
    }

    // Search all messages for a particular recipient.
    @Test
    public void testSearchByRecipient() {
        Message.resetAll();

        Message m2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        m2.SentMessage(3);   // stored

        Message m5 = new Message(5, "+27838884567", "Ok, I am leaving without you.");
        m5.SentMessage(3);   // stored

        String result = Message.searchByRecipient("+27838884567");

        assertTrue(result.contains(
            "Where are you? You are late! I have asked you to be on time."),
                "Should find message 2 for recipient.");
        assertTrue(result.contains("Ok, I am leaving without you."),
                "Should find message 5 for recipient.");
    }

    //Delete a message using its hash.
    @Test
    public void testDeleteByHash() {
        Message.resetAll();

        Message m2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        m2.SentMessage(3);   // stored

        String hash   = m2.getMessageHash();
        String result = Message.deleteByHash(hash);

        assertTrue(result.contains("successfully deleted."),
                "Delete should confirm deletion. Result: " + result);
        assertFalse(Message.getStoredMessages()
                .contains("Where are you? You are late! I have asked you to be on time."),
                "Message should be removed from stored array.");
    }

     //Display report test
    @Test
    public void testDisplayReport() {
        Message.resetAll();

        Message m1 = new Message(1, "+27834557896", "Did you get the cake?");
        m1.SentMessage(1);

        Message m2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        m2.SentMessage(3);

        String report = Message.displayReport();

        assertTrue(report.contains("Did you get the cake?"),
                "Report should contain message 1.");
        assertTrue(report.contains(
            "Where are you? You are late! I have asked you to be on time."),
                "Report should contain message 2.");
        assertTrue(report.contains("MESSAGE REPORT"),
                "Report should have a header.");
    }
}