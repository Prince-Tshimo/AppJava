/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appprog;

/**
 *
 * @author Student
 */
public class LoginClass {
        private String storedUsername;
    private String storedPassword;
    private String storedPhoneNumber;
    
    //store the variable inputed by the user
    public void setUsername(String username){
      this.storedUsername = username;
    }
    
    public void setPasswordComplexity(String password){
        this.storedPassword = password;
    }
    public void setPhoneNumber(String phoneNumber){
        this.storedPhoneNumber = phoneNumber;
    }
    
    
    //username validation
    boolean checkUserName(String username){
        boolean hasUnderscore = false;
        boolean hasLength = false;
        if(username.contains("_") && username.length()<6){
            hasUnderscore = true;
            hasLength = true;
            return true;
    }
    else{
    return false;
        }
}
    
    //password validation
    boolean checkPasswordComplexity(String password){
      boolean  hasSpecialLetters = false;
      boolean hasUpperCase = false;
      boolean hasDigit = false;
      boolean lengthValid = false;
      char c;
      int i;
      
      
      if(password.length() >=8){
      for(i = 0;i <password.length();i++){
          c = password.charAt(i);
          if(!Character.isLetterOrDigit(c)){
          hasSpecialLetters = true;
      }
          if(Character.isUpperCase(c)){
              hasUpperCase = true;
          }
          if(Character.isDigit(c));
          hasDigit = true;
      }
          
     
        
    }
      if(hasSpecialLetters && hasUpperCase && hasDigit && lengthValid){
          return true;
      }
      else{
          return false;
      }
    }
    
    //Phone number validation and code
    boolean checkPhoneNumber(String phoneNumber){
        boolean hasCode = false;
        boolean lengthIsValid = false;
        
        if(phoneNumber.startsWith("+27")){
            hasCode = true;
        }
        if(phoneNumber.length() ==12){
            lengthIsValid = true;
        }
        if(hasCode && lengthIsValid){
            return true;
        }
     else{
    return false;
     }
    }
    
    boolean loginUser(String username,String password,String phoneNumber){
        return username.equals(storedUsername) && password.equals(storedPassword) && phoneNumber.equals(storedPhoneNumber);
    }
}

       

