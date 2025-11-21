/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parttwo;

import java.util.ArrayList;
//import java.util.HashSet;
import java.util.Random;
import javax.swing.JOptionPane;

//import org.json.JSONArray;
//import org.json.JSONObject;
//import java.io.FileWriter;
//import java.io.IOException;
/**
 *
 * @author RC_Student_Lab
 */
public class Registration {
    
    String registeredUser;
    String registeredPassword;
    String registeredPhone;
    
    ArrayList<String> disregardMessage = new ArrayList<>();
    ArrayList<String> storeMessage = new ArrayList<>();
    ArrayList<String> sentMessage = new ArrayList<>();
    ArrayList<String> reciepientPhone = new ArrayList<>();
    ArrayList<String> hashID = new ArrayList<>();
    ArrayList<String> uniqueMessageID = new ArrayList<>();
     Random random = new Random();
     
     public ArrayList<String> sender = new ArrayList<>();

    
    public boolean userNameCheck(String username){
       if (username.contains("_")&& username.length() <= 5){
            return true;
       }else{
       JOptionPane.showMessageDialog(null,"!😢 It should contain an underscore (_) and be 5 characters or less.");
         return false;
       }
    
    }
    
    public boolean passwordCheck(String password){
      if (password.matches("^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*_+=-])(?=\\S+$).{8,}$")) {
        return true;
    }else{
          JOptionPane.showMessageDialog(null, """
                                              Invalid password!
                                              Your password must include:
                                             - At least 8 characters
                                              - At least one uppercase letter
                                              - At least one digit (0\u20139)
                                              - At least one special character (!@#$%^&*_+=-)
                                              - No spaces allowed""");
        return false;
    }
  } 
    
    
    public boolean cellNumberCheck(String cellphone){
      if (cellphone.matches("^(\\+27|0)[6-8][0-9]{8}$")){
          return true;
      }else{
          return false;
      }
    }
    
    public void signUP(){
        String userName;
        String userPassword;
        String userCellNumber;
        
        //a loop for username
        do{
           userName = JOptionPane.showInputDialog("enter you username");
            if (userName == null){
               return;
            }
        
            if (!userNameCheck(userName)){
               JOptionPane.showMessageDialog(null, "Invalid username 😢");
            }
            
        }while(!userNameCheck(userName));
        registeredUser = userName;
        
        //a loop for password
        do{
            userPassword = JOptionPane.showInputDialog("Enter password");
             if (userPassword == null) {
               return;
             }
             if (!passwordCheck(userPassword)) {
               JOptionPane.showMessageDialog(null, "weak password 😭");
             }
             
        }while(!passwordCheck(userPassword));
         registeredPassword = userPassword;
         
         //a loop for cellphone
         userCellNumber = JOptionPane.showInputDialog("Enter cellphone");
         if (userCellNumber == null) {
              return;
         }
        while(!cellNumberCheck(userCellNumber)){
              JOptionPane.showMessageDialog(null, "Invalid cellphone 😢");
              userCellNumber = JOptionPane.showInputDialog("Re-enter cellphone");
        }
         registeredPhone = userCellNumber;
  }
     
    public void signIn(){
    
        if (registeredUser == null && registeredPassword == null) {
           JOptionPane.showMessageDialog(null, "You need to sign up before you can register"  );
            return;
        }
       
        String userName = JOptionPane.showInputDialog("Enter your username to login");
        String userPassword = JOptionPane.showInputDialog("enter your password to login");
        
        if (userName.equals(registeredUser) && userPassword.equals(registeredPassword)){
            String[] options = {"Send message ✅", "(coming soon 🔜 )", "Exit ❌"};
          int choices = JOptionPane.showOptionDialog( null,"Welcome to chatbot","Options", JOptionPane.DEFAULT_OPTION,JOptionPane.INFORMATION_MESSAGE, null,options,options[0] );        
            
            switch (choices){
                case 0 ->
                    sendMessage();
                case 1 ->
                    JOptionPane.showMessageDialog(null, "Coming soon 🔜");
                case 2 ->
                    System.exit(0);
}            
     
            
            
            }else{
               JOptionPane.showMessageDialog (null, "You credintials incorrectly 😢");
               
        }
    }
        
    public void sendMessage(){//start of method
    
        String recipientNumber;
    do {
        recipientNumber = JOptionPane.showInputDialog(null, "Enter recipient number");
        if (recipientNumber == null) {
            return;
        }

        if (!cellNumberCheck(recipientNumber)) {
            JOptionPane.showMessageDialog(null, "Invalid recipient number 😢");
        }
    } while (!cellNumberCheck(recipientNumber));

    String messageNumber = JOptionPane.showInputDialog("How many messages would you like to send?");
    if (messageNumber == null) {
        return;
    }

    try {
        int messageCount = Integer.parseInt(messageNumber);

        for (int i = 0; i < messageCount; i++) {

            String message;
            do {
                message = JOptionPane.showInputDialog(null,
                        String.format("Enter your message (%d of %d):", i + 1, messageCount));
                if (message == null) {
                    return; // user pressed cancel
                }

                if (message.length() > 250) {
                    JOptionPane.showMessageDialog(null,
                            "ERROR!! Please enter a message that is less than 250 characters 😢");
                } else {
                    JOptionPane.showMessageDialog(null, "Message is valid ✅");
                    break;
                }
            } while (true);

            int actions = JOptionPane.showOptionDialog(null,
                    "What would you like to do with this message? 🤷‍",
                    "Message Action",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new Object[]{"Send  ✅", "Store 📥", "Disregard 🗑"},
                    "Send");

            String id = checkMessageId();

            switch (actions) {

                case 0 -> {
                    sentMessage.add(message);  

                    uniqueMessageID.add(id);

                    int number = sentMessage.size();  

                    String hash = createMessageHash(id, number);

                    hashID.add(hash);
                    reciepientPhone.add(recipientNumber);
                    
                        sender.add(registeredPhone);


                    JOptionPane.showMessageDialog(null,
                            "Message sent successfully 🎉!\nMessage ID: " + id + "\nMessage: " + message);
                }

                case 1 -> {
                    storeMessage.add(message);
                    JOptionPane.showMessageDialog(null, "Message stored successfully 🎉!");
                }

                case 2 -> {
                    disregardMessage.add(message);
                    JOptionPane.showMessageDialog(null, "Message disregarded 🎉!");
                }

                default -> {
                    return;
                }
            }

        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null,
                "Please enter a valid number",
                "Error ❌",
                JOptionPane.ERROR_MESSAGE);
    }

    printMessages();

         
    }
    
    public String checkMessageId(){
    String Id;

    do {
        int firstNum = 1 + random.nextInt(9);
        int remainingNum = random.nextInt(1_000_000_000);

        // FIXED FORMAT ↓↓↓
        Id = firstNum + String.format("%09d", remainingNum);

    } while (uniqueMessageID.contains(Id));

    return Id;
}

   public String createMessageHash(String id, int number) {
    return id.substring(0, 2) + ":" + number;
}

    public void printMessages() {
      if (sentMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No message was sent 🤷‍");
        return;
    }

    StringBuilder display = new StringBuilder("\n*** SENT MESSAGES ***\n");
    
    for (int i = 0; i < sentMessage.size(); i++) {
        display.append("Message ").append(i + 1).append(":\n")
                .append("Message HashID: ").append(hashID.get(i)).append("\n")
                .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
                .append("Message content: ").append(sentMessage.get(i)).append("\n")
                .append("Recipient: ").append(reciepientPhone.get(i)).append("\n\n");
    }

    JOptionPane.showMessageDialog(null, display.toString());
}

    int returnTotalMessages() {

            return sentMessage.size();


    }


    }


        
        
    
    
//    public void storeMessageToJSON() {
//    if (storeMessage.isEmpty()) {
//        JOptionPane.showMessageDialog(null, "No stored messages to save 😢");
//        return;
//    }
//
//    for (int i = 0; i < storeMessage.size(); i++) {
//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("MessageContent", storeMessage.get(i));
//        
//        // Add recipient if available
//        if (i < reciepientPhone.size()) {
//            jsonObject.put("Recipient", reciepientPhone.get(i));
//        } else {
//            jsonObject.put("Recipient", "N/A");
//        }
//
//        // Add a unique message ID if available
//        if (i < uniqueMessageID.size()) {
//            jsonObject.put("MessageID", uniqueMessageID.get(i));
//        } else {
//            jsonObject.put("MessageID", "N/A");
//        }
//
//        jsonArray.put(jsonObject);
//    }
//
//    try (FileWriter file = new FileWriter("messages.json")) {
//        file.write(jsonArray.toString(4)); // Pretty print with 4-space indentation
//        JOptionPane.showMessageDialog(null, "Stored messages saved successfully 🎉 (messages.json created)");
//    } catch (IOException e) {
//        JOptionPane.showMessageDialog(null, "Error saving messages 😢: " + e.getMessage());
//    }
//}
    

   

         
         
         
         
