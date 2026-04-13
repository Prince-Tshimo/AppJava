/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.appprog;

/**
 *
 * @author Student
 */
public class AppProg {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String username;
        String password;
        String phoneNumber;
        String loginUsername;
        String loginPassword;
        String loginPhonenumber;
        
        boolean usernameValid = false;
        boolean passwordValid = false;
        boolean phoneNumberValid = false;
        
        LoginClass user = new LoginClass();
        
        //username input
        System.out.print("Enter your username (must contain '_' and a maximum of 5 characters): ");
        username = input.nextLine();
        
        if(user.checkUserName(username)){
            usernameValid = true;
            System.out.println("Username successfully captured.");
        }
        else{
            System.out.println("Username is not correctly formatted; ensure that your username contains an underscore and is no more thsn five characters in length.");
        }
        
        //password input
        System.out.print("Enter password: ");
        password = input.nextLine();
        
        if(user.checkPasswordComplexity(password)){
            passwordValid = true;
            System.out.println("Password successfully captured.");
            
        }
        else{
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a number, and a special character.");
        }
        
        //phone number input
        System.out.println("Enter phone number(please start with the national code +27):");
        phoneNumber = input.nextLine();
        
        if(user.checkPhoneNumber(phoneNumber)){
            phoneNumberValid = true;
            System.out.println("Cell phone number successfully added.");
        }
        else{
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }
        
        //Login proccess
        System.out.println("\n=== Login ===");
        
        System.out.print("Enter username: ");
        loginUsername = input.nextLine();
        
        System.out.print("Enter password: ");
        loginPassword = input.nextLine();
        
        System.out.print("Enter phone number: ");
        loginPhonenumber = input.nextLine();
        
        //validating login
        if(user.loginUser(username, password, phoneNumber)){
            System.out.println("Login successfull.");
        }
        else{
            System.out.println("Login failed.");
        }
    }
}
 
