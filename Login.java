/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_1;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Login {



    // These are the user's details
    private String firstName;    
    private String lastName;     
    private String username;      
    private String password;      
    private String cellphoneNumber; 

    // Constructor - sets up a new user with these details
    public Login(String firstName, String lastName, String username, String password, String cellphoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellphoneNumber = cellphoneNumber;
    }

    // Checks if username is valid (1-5 chars, must have _ in it)
    public boolean checkUserName(String username) {
        String rule = "^(?=.*_).{1,5}$"; // the rule for valid usernames
        Pattern pattern = Pattern.compile(rule); // turn rule into something Java can use
        Matcher matcher = pattern.matcher(username); // check the username
        return matcher.matches(); // true if it matches the rule
    }

    // Checks if password is strong (needs upper, lower, digit, special, 8-20 chars)
    public boolean checkPasswordComplexity(String password) {
        String rule = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%?&])[A-Za-z\\d@$!%?&]{8,20}$";
        Pattern pattern = Pattern.compile(rule);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }

    // Checks if cellphone is a valid SA number
    public boolean checkCellphoneNumber(String cellphoneNumber) {
        String rule = "^\\+27\\d{9}$"; // +27 followed by 9 digits
        Pattern pattern = Pattern.compile(rule);
        Matcher matcher = pattern.matcher(cellphoneNumber);
        return matcher.matches();
    }

    // Tries to register the user if everything is valid
    public String registerUser() {
        if (checkUserName(username) && checkPasswordComplexity(password) && checkCellphoneNumber(cellphoneNumber)) {
            return "Registration is successful"; 
        } else {
            return "Registration is unsuccessful"; 
        }
    }

    // Checks if login details are correct
    public boolean loginUser(String username, String password) {
        return this.username.equals(username) && this.password.equals(password); // match?
    }

    // Prints a message if login worked or not
    public void returnLoginStatus(String username, String password, String firstName, String lastName) {
        if (loginUser(username, password)) {
            System.out.println("Welcome " + firstName + " " + lastName + ", it is great to see you again");
        } else {
            System.out.println("Username or password is incorrect, please try again");
        }
    }
}
