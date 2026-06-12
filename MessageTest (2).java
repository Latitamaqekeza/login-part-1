/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.login;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){

    Scanner input = new Scanner(System.in);

    System.out.print("Enter first name: ");
    String firstName = input.nextLine();

    System.out.print("Enter last name: ");
    String lastName = input.nextLine();

    System.out.print("Enter username: ");
    String username = input.nextLine();

    System.out.print("Enter password: ");
    String password = input.nextLine();

    System.out.print("Enter phone number: ");
    String phone = input.nextLine();

    // Create object
    Login user = new Login(username, password, phone, firstName, lastName);

    // Show result
    System.out.println(user.registerUser());
    
    
System.out.println("\n=== LOGIN ===");
System.out.print("Enter username: ");
String uTry = input.nextLine();
System.out.print("Enter password: ");
String pTry = input.nextLine();

boolean loggedIn = user.loginUser(uTry, pTry);
System.out.println(user.returnLoginStatus(loggedIn));

if (loggedIn) {
    System.out.println("\nWelcome to QuickChat.");
    int menu = 0;
    while (menu!= 3) {
        System.out.println("");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
        System.out.print("Choose: ");
        menu = input.nextInt();
        input.nextLine();

        if (menu == 1) {
            System.out.print("How many messages do you want to send? ");
            int howMany = input.nextInt();
            input.nextLine();

            for (int i = 0; i < howMany; i++) {
                System.out.println("\nMessage " + (i + 1));
                System.out.print("Enter recipient number (+27...): ");
                String rec = input.nextLine();
                System.out.print("Enter your message: ");
                String msg = input.nextLine();

                Message m = new Message(i, rec, msg);

                System.out.println(m.checkRecipientCell());
                System.out.println(m.checkMessageLength());

                if (m.checkMessageLength().equals("Message ready to send.")) {
                    m.createMessageHash();
                    System.out.println("Press 1 to Send, 2 to Disregard, 3 to Store");
                    int opt = input.nextInt();
                    input.nextLine();
                    System.out.println(m.SentMessage(opt));
                    System.out.println("");
                    System.out.println(m.printMessages());
                }
            }
            Message temp = new Message(0, "", "");
            System.out.println("\nTotal messages sent: " + temp.returnTotalMessagess());
        }
        if (menu == 2) {
            System.out.println("Coming Soon.");
        }
    }
    System.out.println("Goodbye");
}
input.close();
}
}
