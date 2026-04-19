/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Smart Axis
 */
class Login {
    
    String storedUsername;
    String storedPassword;

    // Stores registered user details//
    public void setUserDetails(String username, String password) {
        storedUsername = username;
        storedPassword = password;
    }

    //Checking login credentials//
    // RETURNS TRUE if login is successful, FALSE if login fails//
    public boolean loginUser(String username, String password) {

        if (username.equals(storedUsername) && password.equals(storedPassword)) {
            return true;   // Login successful//
        } else {
            return false;  //Login failed//
        }
    }

    //Returns system message based on login result//
    public String returnLoginStatus(boolean status) {

        if (status == true) {
            return "Login successful";
        } else {
            return "Login failed";
        }
    }

    
}
