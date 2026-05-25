/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

 
public class MessageTest {

    // Declare Message objects used across tests
    private Message message1;
    private Message message2;

   
    // Resets all static state and creates fresh message objects.
    @BeforeEach
    public void setUp() {
        Message.resetAll();

        // valid number, valid message, user selects Send
        message1 = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");

        // Task 2 - invalid number (no +), user selects Discard
        message2 = new Message(2, "08575975889", "Hi Keegan, did you receive the payment?");
    }


     //A message under 250 characters should be accepted.
    @Test
    public void testMessageLengthSuccess() {
        String msg = "Hi Mike, can you join us for dinner tonight?";
        assertTrue(msg.length() <= 250, "Message ready to send.");
    }

     //A message over 250 characters should be flagged.
    @Test
    public void testMessageLengthFailure() {
        String longMsg = "a".repeat(260);
        int excess = longMsg.length() - 250;
        assertTrue(longMsg.length() > 250,
                "Message exceeds 250 characters by " + excess + "; please reduce the size.");
    }

    
     // +27718693002 starts with + so it is valid.
    @Test
    public void testRecipientCellSuccess() {
        assertEquals("Cell phone number successfully captured.",
                message1.checkRecipientCell());
    }

     //08575975889 has no + so it is invalid.
    @Test
    public void testRecipientCellFailure() {
        assertEquals("Cell phone number incorrectly formatted or does not contain "
                + "an international code. Please correct the number and try again.",
                message2.checkRecipientCell());
    }


     // format 00:0:HITONIGHT
    @Test
    public void testMessageHashFormat() {
        String hash = message1.getMessageHash();

        // Must not be null
        assertNotNull(hash);

        // Must be all uppercase
        assertEquals(hash.toUpperCase(), hash, "Hash must be in all caps.");

        // Must contain colons
        assertTrue(hash.contains(":"), "Hash must contain colons.");

        // Must end with HITONIGHT (first + last word of message1)
        assertTrue(hash.endsWith("HITONIGHT"),
                "Hash should end with HITONIGHT. Actual: " + hash);
    }


    //Test: Message ID is auto-generated and valid, Should be exactly 10 digits long.
    @Test
    public void testMessageIDCreated() {
        String id = message1.getMessageID();
        assertNotNull(id, "Message ID generated: " + id);
        assertEquals(10, id.length(), "Message ID should be 10 digits.");
    }


    //Test: checkMessageID returns true for a valid 10-digit ID
    @Test
    public void testCheckMessageIDTrue() {
        assertTrue(message1.checkMessageID());
    }

    //Test: Login Successful returns true
    @Test
    public void testLoginSuccessful() {
        Login login = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    //Test: Login Failed returns false
    @Test
    public void testLoginFailed() {
        Login login = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertFalse(login.loginUser("kyl_1", "wrongpassword"));
    }

     //"kyl_1" has underscore and is <= 5 chars
    @Test
    public void testUsernameCorrectlyFormatted() {
        Login login = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertTrue(login.checkUserName());
    }

     //"kyle!!!!!!!" has no underscore and is too long
    @Test
    public void testUsernameIncorrectlyFormatted() {
        Login login = new Login("kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertFalse(login.checkUserName());
    }

     //"Ch&&sec@ke99!" has capital, number, special char, and is 8+ chars
    @Test
    public void testPasswordMeetsComplexity() {
        Login login = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertTrue(login.checkPasswordComplexity());
    }

     //"password" has no capital, no number, no special char
    @Test
    public void testPasswordDoesNotMeetComplexity() {
        Login login = new Login("kyl_1", "password", "+27838968976",
                "Kyle", "Smith");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testCellPhoneCorrectlyFormatted() {
        Login login = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976",
                "Kyle", "Smith");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        Login login = new Login("kyl_1", "Ch&&sec@ke99!", "08966553",
                "Kyle", "Smith");
        assertFalse(login.checkCellPhoneNumber());
    }
    // sending message choice (1)
    @Test
    public void testSentMessageSend() {
        assertEquals("Message successfully sent.", message1.SentMessage(1));
    }

    //SentMessage with choice 2 (Disregard)
    @Test
    public void testSentMessageDisregard() {
        assertEquals("Press 0 to delete the message.", message1.SentMessage(2));
    }

    //SentMessage with choice 3 (Store)
    @Test
    public void testSentMessageStore() {
        assertEquals("Message successfully stored.", message1.SentMessage(3));
    }

    
    //Total messages sent increments correctly after sending
    @Test
    public void testReturnTotalMessages() {
        message1.SentMessage(1); // Send message 1
        assertEquals(1, message1.returnTotalMessages());
    }

    
    @Test
    public void testRecipientCellCorrectlyFormattedTrue() {
        assertTrue(message1.checkRecipientCell()
                .equals("Cell phone number successfully captured."));
    }

    @Test
    public void testRecipientCellIncorrectlyFormattedFalse() {
        assertFalse(message2.checkRecipientCell()
                .equals("Cell phone number successfully captured."));
    }
}