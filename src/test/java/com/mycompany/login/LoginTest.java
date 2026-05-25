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
public class LoginTest {
    
    Login user = new Login("kyl_", "Ch&asec@1", "+27838968976", "Kyle", "Linii");
    
    @Test
    public void testUsernameCorrect() {
        
        assertTrue(user.checkUserName("kyl_"));
    }

    
    @Test
    public void testUsernameIncorrect() {
        
        assertFalse(user.checkUserName("Kylelinii"));
    }
    
    @Test
    public void testPasswordCorrect(){
        
  
        assertTrue(user.checkPasswordComplexity("Ch&asec@1"));
        
    }

    @Test
    public void testPasswordIncorrect() {
        assertFalse(user.checkPasswordComplexity("password"));
    }
     @Test
     public void testPhoneCorrect(){
         assertTrue(user.checkCellPhoneNumber("+27838968976"));
     }
     
    @Test
    public void testPhoneIncorrect(){
        assertFalse(user.checkCellPhoneNumber("08966553"));
    }
            
    @Test
    public void testLoginSuccess(){ 
        assertTrue(user.loginUser("kyl_", "Ch&asec@1"));
    }
    
    @Test
    public void testLoginFail(){
        
        assertFalse(user.loginUser("wrong", "wrong"));
    }

    @Test
    public void testMessageSuccess(){
        
        assertEquals("Welcome Kyle, Linii It is great to see you.",
                  user.returnLoginStatus(true));
        
    }
    
    @Test
    public void testMessageFail(){
    
        assertEquals("Username or password incorrect, please try again.",
                user.returnLoginStatus(false));
       }
}

