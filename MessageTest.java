/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.login;

/**
 *
 * @author Student
 */
public class Login {
   
    //User details
    String username;
    String password;
    String phoneNumber;    
    String firstName;
    String lastName;

    // Constructor
    public Login(String username, String password, String phoneNumber, String firstName, String lastName){
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    // check if username is valid 
    public boolean checkUserName(String username){
        return (username.contains("_") && username.length() <= 5);
    }
     
   // check if password meets requirements
    public boolean 
            checkPasswordComplexity(String password){
                boolean hasCapital = false;
                boolean hasNumber = false;
                boolean hasSpecial = false;
                
                for (int i =0; i < password.length(); i++)
                {
                    char ch = password.charAt(i);
                    if (Character.isUpperCase(ch))
                    {
                          hasCapital = true; 
                    }
                    if (Character.isDigit(ch))
                    {
                        hasNumber = true;
                    }
                    if (! Character.isLetterOrDigit(ch))
                    {
                        hasSpecial = true;
                    }
                }
                  return password.length() >= 8 && hasCapital && hasNumber && hasSpecial; }
                    
                
                 // check if phone number is valid
                  public boolean checkCellPhoneNumber(String phoneNumber){
                      if (phoneNumber.startsWith("+27") && phoneNumber.length() == 12){ 
                          
                          for (int i = 3; i < phoneNumber.length(); i++ ){
                              if (! Character.isDigit(phoneNumber.charAt(i))){
                                            return false;
                                          } 
                                       }
                                        return true;
                                     }   
                                   return false;
                  }
                  
                   // Register user
                  public String registerUser(){
                      
                      if (!checkUserName (username)){
                          return "Username is incorrectly formatted;"
                                  + " please ensure that your Username contains"
                                  + " an underscore and is no more than five characters in length.";
                      }
                          if (!checkPasswordComplexity(password)){
                          return "Password is not correctly formatted:"
                                  + " please ensure that the password contains"
                                  + " at least eight characters, a capital letter, "
                                  + "a number and a special character.";
                      }
                          if (!checkCellPhoneNumber(phoneNumber)){
                              return " Cell number is incorrectly formatted"
                                      + "or does not contain an international code;"
                                      + "please correct the number an try again.";
                      }
                            return "Registration successful.";
                      }
                  
                      // Login method
                    public boolean loginUser(String inputUsername, String inputPassword){
                         return
                          inputUsername.equals(username)&&
                          inputPassword.equals(password); 
                           
                     }  
                           
                    // Return login message
                    public String returnLoginStatus(boolean status){
                        if (status){
                            return "Welcome " + firstName + ", " + lastName +
                                    " It is great to see you.";
                                }
                                    return "Username or password incorrect, please try again.";             
                                        
                             }
}
