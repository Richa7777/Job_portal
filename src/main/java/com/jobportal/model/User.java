package com.jobportal.model;

/**
 * Abstract base class for all users.
 * JobSeeker and Admin extend this.
 */
public abstract class User {

    private String userId;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String status = "Active";

    // Constructor
    public User(String userId, String name, String email,
                String password, String phone) {
        this.userId   = userId;
        this.name     = name;
        this.email    = email;
        this.password = password;
        this.phone    = phone;
    }

    public User(String userId, String name, String email,
                String password, String phone, String status) {
        this.userId   = userId;
        this.name     = name;
        this.email    = email;
        this.password = password;
        this.phone    = phone;
        this.status   = status;
    }

    public User() {
    }

    // Every subclass MUST implement this - returns "JOBSEEKER" or "ADMIN"
    public abstract String getRole();

    // --- Getters ---
    public String getUserId()   { return userId; }
    public String getName()     { return name; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public String getPhone()    { return phone; }
    public String getStatus()   { return status; }

    // --- Setters ---
    public void setUserId(String userId)     { this.userId   = userId; }
    public void setName(String name)         { this.name     = name; }
    public void setEmail(String email)       { this.email    = email; }
    public void setPassword(String password) { this.password = password; }
    public void setPhone(String phone)       { this.phone    = phone; }
    public void setStatus(String status)     { this.status   = status; }

    @Override
    public String toString() {
        return name + " (" + getRole() + ")";
    }
}
