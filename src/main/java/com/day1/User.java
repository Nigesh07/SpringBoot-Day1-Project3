package com.day1;

public class User {
    private int userId;
    private String username;
    private String email;

    public User(int userId, String username , String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public void displayUserDetails(){
        System.out.println("userId:"+userId);
        System.out.println("userName:"+username);
        System.out.println("useremail:"+email);
    }
}
