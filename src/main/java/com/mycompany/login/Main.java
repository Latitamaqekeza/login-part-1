/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.login;

/**
 *
 * @author Student
 */
public class Main {
    public static void main(String[] args){
        
        Login user = new Login("kyl_", "Ch&asec@1", "+27838968976", "Kyle" ,"Linii");
        
         //DEBUG (check if names are stored correctly)
         System.out.println(user.firstName);
         System.out.println(user.lastName);
         
         //Register
        System.out.println(user.registerUser());
        
        //Login result
        boolean login = user.loginUser("kyl_", "Ch&asec@1");
        
        System.out.println(user.returnLoginStatus(login));
    
       }

}