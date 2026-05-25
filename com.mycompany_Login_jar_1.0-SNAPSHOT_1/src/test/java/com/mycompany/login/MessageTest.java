/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.login;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */

public class MessageTest {
    @Test public void testMessageLengthSuccess() {
        Message m = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", m.checkMessageLength());
    }
    @Test public void testMessageLengthFailure() {
        String longMsg = "a".repeat(260);
        Message m = new Message(0, "+27718693002", longMsg);
        assertTrue(m.checkMessageLength().startsWith("Message exceeds 250 characters"));
    }
    @Test public void testRecipientSuccess() {
        Message m = new Message(0, "+27718693002", "Hi");
        assertEquals("Cell phone number successfully captured.", m.checkRecipientCell());
    }
    @Test public void testRecipientFailure() {
        Message m = new Message(0, "08575975889", "Hi");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", m.checkRecipientCell());
    }
    @Test public void testMessageHash() {
        Message m = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        m.setMessageID("0012345678");
        assertEquals("00:0:HITONIGHT", m.createMessageHash());
    }
    @Test public void testMessageIDLength() {
        Message m = new Message(0, "+27718693002", "Hi");
        assertTrue(m.checkMessageID());
        assertEquals(10, m.messageID.length());
    }
    @Test public void testSendDisregardStore() {
        Message m1 = new Message(0, "+27718693002", "Hi");
        assertEquals("Message successfully sent.", m1.SentMessage(1));
        Message m2 = new Message(0, "+27718693002", "Hi");
        assertEquals("Press 0 to delete the message.", m2.SentMessage(2));
        Message m3 = new Message(0, "+27718693002", "Hi");
        assertEquals("Message successfully stored.", m3.SentMessage(3));
    }
}