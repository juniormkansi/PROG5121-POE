/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author Smart Axis
 */
//importing scanner class//
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
    System.out.println("-----WELCOME TO JUNIOR'S MESSENGER-----\n");
        Registration reg = new Registration();
        Login login = new Login();

        // Registration page//
        System.out.println("=== REGISTRATION PAGE ===");
        String message = reg.registerUser();
        System.out.println(message);

        // Storing data for login//
        login.setUserDetails(reg.username, reg.password);

        // Loging into your account//
        System.out.println("\n=== LOGIN ===");

        boolean isLoggedIn = false;
        // showing loop//
        while (!isLoggedIn) {

            System.out.print("Enter username(username should be no longer than 5 character and should have an underscore('_')): ");
            String username = input.nextLine();

            System.out.print("\nEnter password(password should be at least 8 characters, contain, a capital letter, a number and a speciatal character: ");
            String password = input.nextLine();

            // Calling the login method in main class//
            isLoggedIn = login.loginUser(username, password);

            // Displaying output//
            System.out.println(login.returnLoginStatus(isLoggedIn));
        }

        System.out.println("Welcome, it is great to see you again");
    }
}
