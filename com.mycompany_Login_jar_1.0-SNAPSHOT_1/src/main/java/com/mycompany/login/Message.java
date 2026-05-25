/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.login;

/**
 *
 * @author Student
 */

import java.io.FileWriter;

public class Message {
    public String messageID;
    public int messageNum;
    public String recipient;
    public String messageText;
    public String messageHash;
    public static int totalMessages = 0;

    public Message(int num, String rec, String msg) {
        messageNum = num;
        recipient = rec;
        messageText = msg;
        long id = (long)(Math.random() * 9000000000L) + 1000000000L;
        messageID = String.valueOf(id);
    }

    public void setMessageID(String id) { messageID = id; }

    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        if (recipient.startsWith("+") && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    public String checkMessageLength() {
        if (messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int extra = messageText.length() - 250;
            return "Message exceeds 250 characters by " + extra + "; please reduce the size.";
        }
    }

    public String createMessageHash() {
        String[] words = messageText.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String start = messageID.substring(0, 2);
        messageHash = start + ":" + messageNum + ":" + firstWord + lastWord;
        messageHash = messageHash.toUpperCase();
        return messageHash;
    }

    public String SentMessage(int choice) {
        if (choice == 1) {
            totalMessages = totalMessages + 1;
            return "Message successfully sent.";
        }
        if (choice == 2) {
            return "Press 0 to delete the message.";
        }
        if (choice == 3) {
            storeMessage();
            return "Message successfully stored.";
        }
        return "";
    }

    public String printMessages() {
        return "Message ID: " + messageID + "\nMessage Hash: " + messageHash + "\nRecipient: " + recipient + "\nMessage: " + messageText;
    }

    public int returnTotalMessagess() {
        return totalMessages;
    }

    public void storeMessage() {
        try {
            FileWriter fw = new FileWriter("messages.json", true);
            fw.write("{\"id\":\"" + messageID + "\",\"hash\":\"" + messageHash + "\",\"recipient\":\"" + recipient + "\",\"message\":\"" + messageText + "\"}\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving");
        }
    }
}
