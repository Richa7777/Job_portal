package com.jobportal.util;

/**
 * Provides simple validation helpers used across controllers.
 */
public class ValidationUtil {

    private ValidationUtil() {}

    /** Returns true if the string is null or blank. */
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    /** Basic email format check. */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) return false;
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    /**
     * Password must be at least 6 characters.
     * Extend this rule as needed.
     */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    /** Phone: digits only, 7–15 characters. */
    public static boolean isValidPhone(String phone) {
        if (isEmpty(phone)) return false;
        return phone.matches("\\d{7,15}");
    }

    /** Returns a trimmed value or empty string. */
    public static String sanitize(String value) {
        return value == null ? "" : value.trim();
    }
}