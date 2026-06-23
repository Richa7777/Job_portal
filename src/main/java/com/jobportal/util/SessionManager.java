package com.jobportal.util;

import com.jobportal.model.User;

/**
 * Holds the currently logged-in user for the session.
 * Use SessionManager.setCurrentUser() after login,
 * and SessionManager.getCurrentUser() anywhere in the app.
 */
public class SessionManager {

    private static User currentUser;

    // Prevent instantiation
    private SessionManager() {}

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
        }

    /**
     * Returns the current user's ID as a String.
     */
    public static String getCurrentUserId() {
        return currentUser != null ? currentUser.getUserId() : null;
    }


    public static void clearSession() {
        currentUser = null;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static String getCurrentRole() {
        if (currentUser == null) return null;
        return currentUser.getRole();
    }
}