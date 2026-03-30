/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poe_1;

import java.util.Scanner;
public class POE_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 // Create a Scanner to get user input
Scanner scanner = new Scanner(System.in);

// Show a header for registration
System.out.println("======= User Registration ========");

// Ask for and store user details
System.out.print("Enter first name: ");
String firstName = scanner.nextLine();

System.out.print("Enter last name: ");
String lastName = scanner.nextLine();

System.out.print("Enter username: ");
String username = scanner.nextLine();

System.out.print("Enter password: ");
String password = scanner.nextLine();

System.out.print("Enter cellphone number: ");
String cellphoneNumber = scanner.nextLine(); // fixed camelCase

// Create a Login object with the entered details
Login login = new Login(firstName, lastName, username, password, cellphoneNumber);

// Try to register the user and show the result
String registrationMessage = login.registerUser();
System.out.println(registrationMessage);

// Check and give feedback on username
if (login.checkUserName(username)) {
    System.out.println("Username successfully captured.");
} else {
    System.out.println("Username is not correctly formatted. Please ensure it contains an underscore and is no more than 5 chars.");
}

// Check and give feedback on password
if (login.checkPasswordComplexity(password)) { // fixed method name
    System.out.println("Password successfully captured.");
} else {
    System.out.println("Password is not correctly formatted. Needs 8+ chars, 1 upper, 1 number, 1 special.");
}

// Check and give feedback on cellphone
if (login.checkCellphoneNumber(cellphoneNumber)) { // fixed camelCase
    System.out.println("Cell phone number successfully added");
} else {
    System.out.println("Cell phone number incorrectly formatted or missing +27 code");
}

// Now do login
System.out.println("\n**** Login Form ****");
System.out.print("Enter your username to Login => ");
String enterUsername = scanner.nextLine(); // fixed naming
System.out.print("Enter your password to Login => ");
String enterPassword = scanner.nextLine(); // fixed naming

// Check login and show result
if (login.loginUser(enterUsername, enterPassword)) {
    System.out.println("Login is successful");
    login.returnLoginStatus(username, password, firstName, lastName);
} else {
    System.out.println("Login is unsuccessful");
}
    }
}
    

