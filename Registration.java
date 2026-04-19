/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Smart Axis
 */

//importing scanner class//
import java.util.Scanner;

class Registration { 


    Scanner input = new Scanner(System.in);

    String username;
    String password;
    String cellPhone;

    // This method checks if the username is correctly formatted//
    // RETURNS TRUE if correct, FALSE if incorrect//
    public boolean checkUserName(String username) {

        // Username must contain "_" and be no more than 5 characters//
        if (username.contains("_") && username.length() <= 5) {
            return true;   //Correct format//
        } else {
            return false;  //Incorrect format//
        }
    }

    // This method checks password complexity//
    // RETURNS TRUE if requirements are met, FALSE if not//
    public boolean checkPasswordComplexity(String password) {

        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        // Loop through password characters//
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            }
            if (Character.isDigit(c)) {
                hasNumber = true;
            }
            if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        // Checking all conditions//
        if (password.length() >= 8 && hasUppercase && hasNumber && hasSpecial) {
            return true;   // Password meets complexity//
        } else {
            return false;  // Password does NOT meet complexity//
        }
    }

    // This method checks if the cellphone number is correctly formatted//
    // RETURNS TRUE if correct, FALSE if incorrect//
    public boolean checkCellPhoneNumber(String cellPhone) {

        // Must start with "+27" and be long enough//
        if (cellPhone.startsWith("+27") && cellPhone.length() >= 10) {
            return true;   //Correct format//
        } else {
            return false;  //Incorrect format//
        }
    }

    // This method handles full user registration with loops//
    public String registerUser() {

        //USERNAME LOOP//
        while (true) {
            System.out.print("Enter username, please ensure that your username contains an underscore and is no more than five characters in length: ");
            username = input.nextLine();

            // Call validation method//
            if (checkUserName(username) == true) {
                System.out.println("Username successfully captured.");
                break;
            } else {
                System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            }
        }

        //PASSWORD LOOP//
        while (true) {
            System.out.print("Enter password, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character: ");
            password = input.nextLine();

            // password validation method//
            if (checkPasswordComplexity(password) == true) {
                System.out.println("Password successfully captured.");
                break;
            } else {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            }
        }

        //CELL PHONE validation //
        while (true) {
            System.out.print("Enter cell phone number (with international code (+27)): ");
            cellPhone = input.nextLine();

            // Calling validation method//
            if (checkCellPhoneNumber(cellPhone) == true) {
                System.out.println("Cell number successfully captured.");
                break;
            } else {
                System.out.println("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.");
            }
        }

        return "User has been registered successfully.";
    }

}
