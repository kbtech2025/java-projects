/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;

/**
 *
 * @author Kevin
 */
public class User implements Serializable
{
   private String firstName,
                  lastName,
                  emailAddress,
                  userID;
              
    public User() {
        
        
        firstName=lastName=emailAddress=userID="";
       
        
    }
      
    public User(String firstName, String lastName, String emailAddress, String userID, String address1, String address2, String city, String state, int zip) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddress = emailAddress;
        this.userID = userID;
       
    }

    public User(String firstName, String lastName, String emailAddress, String userID)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddress = emailAddress;
        this.userID = userID;
        
        
    }
    
    
    
    
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

 
   
   
    
}
