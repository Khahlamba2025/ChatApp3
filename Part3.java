/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parttwo;

import java.nio.file.Files;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author RC_Student_Lab
 */
public class Part3 {
    
    public ArrayList<String> sentMessage = new ArrayList<>();
    public ArrayList<String> storeMessage = new ArrayList<>();
    public ArrayList<String> disregardMessage = new ArrayList<>();
    public ArrayList<String> reciepientPhone = new ArrayList<>();
    public ArrayList<String> hashID = new ArrayList<>();
    public ArrayList<String> uniqueMessageID = new ArrayList<>();
    public ArrayList<String> sender = new ArrayList<>();
    
    
    public void loadMessagesFromJSON(String filePath) {
    try {
        String content = new String(Files.readAllBytes(Paths.get(filePath)));
        JSONArray jsonArray = new JSONArray(content);

        // Clear existing arrays
        sentMessage.clear();
        storeMessage.clear();
        disregardMessage.clear();
        reciepientPhone.clear();
        hashID.clear();
        uniqueMessageID.clear();
        sender.clear();

        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject obj = jsonArray.getJSONObject(i);
            sentMessage.add(obj.optString("sentMessage"));
            storeMessage.add(obj.optString("storeMessage"));
            disregardMessage.add(obj.optString("disregardMessage"));
            reciepientPhone.add(obj.optString("reciepientPhone"));
            hashID.add(obj.optString("hashID"));
            uniqueMessageID.add(obj.optString("uniqueMessageID"));
            sender.add(obj.optString("sender"));
        }

        System.out.println("Loaded " + sentMessage.size() + " messages from JSON.");
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error reading JSON file: " + e.getMessage());
    }
}

    public void messageManagement(){
        
//        PartThree partThree = new PartThree();
//partThree.loadMessagesFromJSON();
//partThree.messageManagement();
//        
        String[] options = {
    "👥 Display sender & recipient of all sent messages",
    "📝 Display longest message sent",
    "🔍 Search message by ID",
    "📬 Search messages by recipient",
    "❌ Delete message by hash",
    "📊 Display full message report",
    "🚪 Exit"
};

// Show menu once
int action = JOptionPane.showOptionDialog(
    null,
    "What would you like to do today? 😊",
    "Part 3: Message Funzone",
    JOptionPane.DEFAULT_OPTION,
    JOptionPane.INFORMATION_MESSAGE,
    null,
    options,
    options[0]
);

// Handle choice with if-else
        switch (action) {
            case 0:
                displaySenderAndRecipient();
                
            case 1:
                displayLongestMessage();
            case 2:
                searchByMessageID();
            case 3:
                searchByRecipient();
            case 4:
                deleteByHash();
            case 5:
                displayFullReport();
            case 6:
            case JOptionPane.CLOSED_OPTION:
                JOptionPane.showMessageDialog(null,
                        "Bye bye! 👋 Don't forget to send some love messages 😘");
        }
        
        
    
    }
    
    public void displaySenderAndRecipient(){
        
        // Check if any messages have been sent at all
if (sentMessage.isEmpty()) {
    JOptionPane.showMessageDialog(null, "Uh-oh… No messages have been sent yet 😢");
    return;
}

// Ask for the sender whose messages we want to see
String inputSender = JOptionPane.showInputDialog(null, "Enter sender phone number to view their messages:");

if (inputSender == null || inputSender.isEmpty()) {
    JOptionPane.showMessageDialog(null, "No sender entered 😢");
    return;
}

// StringBuilder to collect messages
StringBuilder display = new StringBuilder("*** Messages Sent by Sender ***\n\n");
boolean found = false; // flag to check if sender has any messages

// Loop through messages
for (int i = 0; i < sentMessage.size(); i++) {
    if (sender.get(i).equals(inputSender)) { // if sender matches
        found = true;
        display.append("Message ").append(i + 1).append(":\n")
               .append("💌 Sender: ").append(sender.get(i)).append("\n")
               .append("📱 Recipient: ").append(reciepientPhone.get(i)).append("\n")
               .append("📝 Message: ").append(sentMessage.get(i)).append("\n")
               .append("🆔 Message ID: ").append(uniqueMessageID.get(i)).append("\n")
               .append("🔑 Hash ID: ").append(hashID.get(i)).append("\n\n");
    }
}

// Show message if sender had messages or not
if (found) {
    JOptionPane.showMessageDialog(null, display.toString(), 
        "Messages Found ✅", JOptionPane.INFORMATION_MESSAGE);
    
} else {
    JOptionPane.showMessageDialog(null, "No messages found for this sender 😢",
        "Not Found ❌", JOptionPane.WARNING_MESSAGE);
}
  
    }
    
    public void displayLongestMessage (){
        
// Check if any messages have been sent
if (sentMessage.isEmpty()) {
    JOptionPane.showMessageDialog(null, "No messages have been sent yet 😢");
    
} else {
// Count total messages sent so far
    int totalMessages = sentMessage.size();

// Initialize maxIndex to first message
    int maxIndex = 0;

// Iterate to find the longest message
    for (int i = 1; i < totalMessages; i++) {
        if (sentMessage.get(i).length() > sentMessage.get(maxIndex).length()) {
            maxIndex = i;
        }
    }

// Get details of the longest message using parallel arrays
    String message = sentMessage.get(maxIndex);
    String recipient = reciepientPhone.get(maxIndex);
    String senderName = sender.get(maxIndex);

// Display the message found
    JOptionPane.showMessageDialog(null,
        "Longest Message Found ✅\n\n" +
        "Sender: " + senderName + "\n" +
        "Recipient: " + recipient + "\n" +
        "Message: " + message + "\n" +
        "Characters: " + message.length());
}
        
    
    }
    
    public void searchByMessageID (){
        
// Start of search method
if (uniqueMessageID.isEmpty()) {
    JOptionPane.showMessageDialog(null, "No messages stored yet… nothing to search 😢");
    return;
}

// Ask user to enter the Message ID
String id = JOptionPane.showInputDialog(null, "Enter the Message ID you are looking for 🔍:");
if (id == null) return; // user pressed cancel

// Search for the message ID in parallel array
int index = uniqueMessageID.indexOf(id);

if (index != -1) { // message found
    // Determine who sent it
    String from = sender.get(index);
    String to = reciepientPhone.get(index);

    // Display message details
    JOptionPane.showMessageDialog(null,
        "Message Found! 🎉\n\n" +
        "Message ID: " + uniqueMessageID.get(index) + "\n" +
        "From (Sender): " + from + "\n" +
        "To (Recipient): " + to + "\n" +
        "Message: " + sentMessage.get(index),
        "Message Found ✅", JOptionPane.INFORMATION_MESSAGE
    );

} else { // message not found
    // Give user options to try again or exit
    int choice = JOptionPane.showOptionDialog(
        null,
        "Message ID not found or not stored 🤷‍♀️.\nWould you like to try again or exit?",
        "Not Found ❌",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE,
        null,
        new Object[]{"Try Again 🔄", "Exit 🚪"},
        "Try Again 🔄"
    );

    if (choice == JOptionPane.YES_OPTION) {
        searchByMessageID(); // recursively call the method to try again
    } else {
        JOptionPane.showMessageDialog(null, "Okay, exiting search 👋");
    }
}
    
    }
    
    public void searchByRecipient(){
        
        // Start of search by recipient
if (reciepientPhone.isEmpty()) {
    JOptionPane.showMessageDialog(null, "No messages stored yet 😢");
    return;
}

// Ask user to enter recipient number
String recipient = JOptionPane.showInputDialog(null, "Enter recipient number to search for:");
if (recipient == null || recipient.isEmpty()) return;

// StringBuilder to collect messages
StringBuilder display = new StringBuilder();
int count = 0; // count of messages found

// Loop through messages using parallel arrays
for (int i = 0; i < sentMessage.size(); i++) {
    if (reciepientPhone.get(i).equals(recipient)) { // if recipient matches
        count++;
        display.append("Message ").append(count).append(":\n")
               .append("Sender: ").append(sender.get(i)).append("\n")
               .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
               .append("Hash ID: ").append(hashID.get(i)).append("\n\n");
    }
}

// Check if any messages were found
if (count > 0) {
    JOptionPane.showMessageDialog(null,
        "Found " + count + " message(s) for recipient: " + recipient + "\n\n" + display.toString(),
        "Messages Found ✅", JOptionPane.INFORMATION_MESSAGE
    );
} else { // no messages found
    int choice = JOptionPane.showOptionDialog(
        null,
        "No messages found for this recipient 😢\nWould you like to try again or exit?",
        "Not Found ❌",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE,
        null,
        new Object[]{"Try Again 🔄", "Exit 🚪"},
        "Try Again 🔄"
    );

    if (choice == JOptionPane.YES_OPTION) {
        searchByRecipient(); // try again
    } else {
        JOptionPane.showMessageDialog(null, "Exiting search 👋");
    }
}
    
    }
    
    public void deleteByHash (){
        
// Check if there are any messages
if (hashID.isEmpty()) {
    JOptionPane.showMessageDialog(null, "No messages stored yet 😢");
    return;
}

// Ask user to enter the hash ID to delete
String hash = JOptionPane.showInputDialog(null, "Enter the message Hash ID to delete ❌:");
if (hash == null || hash.isEmpty()) return;

// Search for the hash in the array
int index = hashID.indexOf(hash);

if (index != -1) { // hash found
    // Display the message details before deletion
    JOptionPane.showMessageDialog(null,
        "Message Found! 🎉\n\n" +
        "Sender: " + sender.get(index) + "\n" +
        "Recipient: " + reciepientPhone.get(index) + "\n" +
        "Message ID: " + uniqueMessageID.get(index) + "\n" +
        "Hash ID: " + hashID.get(index) + "\n" +
        "Message: " + sentMessage.get(index),
        "Message Details ✅", JOptionPane.INFORMATION_MESSAGE
    );

    // Delete the message from all parallel arrays
    sentMessage.remove(index);
    storeMessage.remove(index);
    disregardMessage.remove(index);
    reciepientPhone.remove(index);
    hashID.remove(index);
    uniqueMessageID.remove(index);
    sender.remove(index);

    JOptionPane.showMessageDialog(null, "Message deleted successfully 🗑️");

} else { // hash not found
    int choice = JOptionPane.showOptionDialog(
        null,
        "Hash ID not found 🤷‍♀️\nWould you like to try again or exit?",
        "Not Found ❌",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE,
        null,
        new Object[]{"Try Again 🔄", "Exit 🚪"},
        "Try Again 🔄"
    );

    if (choice == JOptionPane.YES_OPTION) {
        deleteByHash(); // try again
    } else {
        JOptionPane.showMessageDialog(null, "Exiting delete operation 👋");
    }
}
    
    }
    
    public void displayFullReport (){
        
         // Check if any messages exist
    if (sentMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No messages stored yet 😢");
        return;
    }

    // Build the full report
    StringBuilder report = new StringBuilder("*** FULL MESSAGE REPORT ***\n\n");
    for (int i = 0; i < sentMessage.size(); i++) {
        report.append("Message ").append(i + 1).append(":\n")
              .append("Sender: ").append(sender.get(i)).append("\n")
              .append("Recipient: ").append(reciepientPhone.get(i)).append("\n")
              .append("Message: ").append(sentMessage.get(i)).append("\n")
              .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
              .append("Message Hash: ").append(hashID.get(i)).append("\n\n");
    }

    // Display the report
    JOptionPane.showMessageDialog(null, report.toString(), "Full Message Report ✅", JOptionPane.INFORMATION_MESSAGE);

    // Ask user if they want to view the report again or exit
    int choice = JOptionPane.showOptionDialog(
        null,
        "Do you want to view the report again or exit?",
        "Full Report Options",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new Object[]{"View Again 🔄", "Exit 🚪"},
        "View Again 🔄"
    );

    if (choice == JOptionPane.YES_OPTION) {
        displayFullReport(); // show report again
    } else {
        JOptionPane.showMessageDialog(null, "Exiting full report 👋");
    }
}
    
    
    //guided by chat that chat that these methods at the bootom will able to make my tests run better as these only contain command and no GUI options, 
    //this gives me an oppotunity to make sure that the creativity that i instilled at the top remains the without interuption.
    public String displaySenderAndRecipientTest(String inputSender) {
    if (sentMessage.isEmpty()) return "No messages sent";

    if (inputSender == null || inputSender.isEmpty()) return "No sender entered";

    StringBuilder display = new StringBuilder();
    boolean found = false;

    for (int i = 0; i < sentMessage.size(); i++) {
        if (sender.get(i).equals(inputSender)) {
            found = true;
            display.append("Message ").append(i + 1).append(":\n")
                   .append("Sender: ").append(sender.get(i)).append("\n")
                   .append("Recipient: ").append(reciepientPhone.get(i)).append("\n")
                   .append("Message: ").append(sentMessage.get(i)).append("\n")
                   .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
                   .append("Hash ID: ").append(hashID.get(i)).append("\n\n");
        }
    }

    return found ? display.toString() : "No messages found for this sender";
}

public String displayLongestMessageTest() {
    if (sentMessage.isEmpty()) return "No messages sent";

    int maxIndex = 0;
    for (int i = 1; i < sentMessage.size(); i++) {
        if (sentMessage.get(i).length() > sentMessage.get(maxIndex).length()) {
            maxIndex = i;
        }
    }

    return "Longest Message:\nSender: " + sender.get(maxIndex) +
           "\nRecipient: " + reciepientPhone.get(maxIndex) +
           "\nMessage: " + sentMessage.get(maxIndex) +
           "\nCharacters: " + sentMessage.get(maxIndex).length();
}

public String searchByMessageIDTest(String id) {
    if (uniqueMessageID.isEmpty()) return "No messages stored";

    int index = uniqueMessageID.indexOf(id);
    if (index != -1) {
        return "Message Found:\nMessage ID: " + uniqueMessageID.get(index) +
               "\nSender: " + sender.get(index) +
               "\nRecipient: " + reciepientPhone.get(index) +
               "\nMessage: " + sentMessage.get(index);
    } else {
        return "Message ID not found";
    }
}

public String searchByRecipientTest(String recipient) {
    if (reciepientPhone.isEmpty()) return "No messages stored";

    if (recipient == null || recipient.isEmpty()) return "No recipient entered";

    StringBuilder display = new StringBuilder();
    int count = 0;

    for (int i = 0; i < sentMessage.size(); i++) {
        if (reciepientPhone.get(i).equals(recipient)) {
            count++;
            display.append("Message ").append(count).append(":\n")
                   .append("Sender: ").append(sender.get(i)).append("\n")
                   .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
                   .append("Hash ID: ").append(hashID.get(i)).append("\n\n");
        }
    }

    return count > 0 ? display.toString() : "No messages found for this recipient";
}

public boolean deleteByHashTest(String hash) {
    if (hashID.isEmpty()) return false;

    int index = hashID.indexOf(hash);
    if (index != -1) {
        sentMessage.remove(index);
        storeMessage.remove(index);
        disregardMessage.remove(index);
        reciepientPhone.remove(index);
        hashID.remove(index);
        uniqueMessageID.remove(index);
        sender.remove(index);
        return true; // deleted
    } else {
        return false; // not found
    }
}

public ArrayList<String> displayFullReportTest() {
    ArrayList<String> report = new ArrayList<>();
    for (int i = 0; i < sentMessage.size(); i++) {
        report.add("Message " + (i+1) +
                   "\nSender: " + sender.get(i) +
                   "\nRecipient: " + reciepientPhone.get(i) +
                   "\nMessage: " + sentMessage.get(i) +
                   "\nMessage ID: " + uniqueMessageID.get(i) +
                   "\nHash ID: " + hashID.get(i));
    }
    return report;
}
    
    
    
}
//    public void loadMessagesFromJSON() {
//        "sentMessage": "Hello world",
//    "storeMessage": "Hello world",
//    "disregardMessage": "",
//    "reciepientPhone": "0812345678",
//    "hashID": "abc123",
//    "uniqueMessageID": "msg001",
//    "sender": "0823456789"
//  }
//  {
//    "sentMessage": "Another message",
//    "storeMessage": "Another message",
//    "disregardMessage": "",
//    "reciepientPhone": "0812345678",
//    "hashID": "def456",
//    "uniqueMessageID": "msg002",
//    "sender": "0823456789"
//  }
//        
        
    
    
    
    
    

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

