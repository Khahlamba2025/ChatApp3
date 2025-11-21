/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parttwo;

/**
 *
 * @author RC_Student_Lab
 */
public class Part2 {
    
     public static void main(String[] args) {
     Registration reg = new Registration();
    reg.signUP(); 
    reg.signIn(); 
    
       Part3 part3 = new Part3();

       part3.sentMessage = reg.sentMessage;
        part3.storeMessage = reg.storeMessage;
        part3.disregardMessage = reg.disregardMessage;
        part3.reciepientPhone = reg.reciepientPhone;
        part3.hashID = reg.hashID;
        part3.uniqueMessageID = reg.uniqueMessageID;
        part3.sender = reg.sender; // make sure you add sender in Registration when sending messages

        // Step 4: Launch Part3 menu
        part3.messageManagement();
    }

    
    
    
}
