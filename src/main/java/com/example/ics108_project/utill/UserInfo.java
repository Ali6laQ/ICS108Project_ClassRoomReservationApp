package com.example.ics108_project.utill;



// This class represents a user's information including the password and the role ,with the setters and getters and toString.
// it is used to save the user data in the hashmap.
public class UserInfo {
    String password;
    String role;


    public UserInfo(String password, String role) {
        this.password = password;
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return password +"|" + role;
    }
}
