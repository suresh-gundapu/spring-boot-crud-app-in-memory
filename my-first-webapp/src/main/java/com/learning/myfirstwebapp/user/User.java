package com.learning.myfirstwebapp.user;

public class User {

    private Long id;
    private String username;
    private String email;

    // A no-argument constructor is a good practice, as frameworks sometimes need it.
    public User() {
    }

    // A constructor with fields makes it easy for us to create new users.
    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // Public Getters and Setters are essential for Spring and Thymeleaf to read and set data.
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // The toString() method is very helpful for printing object details in the console for debugging.
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}