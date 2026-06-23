package com.jobportal.model;

/**
 * Represents an Admin user.
 * Has full access to the system.
 * Extends User - no extra fields needed.
 */
public class Admin extends User {

    // Constructor with all fields
    public Admin(String userId, String name, String email,
                 String password, String phone) {
        super(userId, name, email, password, phone);
    }

    // No-arg constructor
    public Admin() {
        super();
    }

    @Override
    public String getRole() { return "ADMIN"; }
}
