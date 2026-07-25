package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

/**
 * Centralized Validation Utility.
 * Enforces encapsulation and invariants across all domain models.
 */
public final class Validator {

    private Validator() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated.");
    }

    public static void validateNotNull(Object object, String fieldName) {
        if (object == null) {
            throw new InvalidDataException(fieldName + " cannot be null.");
        }
    }

    public static void validateStringNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidDataException(fieldName + " cannot be empty or null.");
        }
    }

    public static void validateAge(int age) {
        if (age < 0 || age > 130) {
            throw new InvalidDataException("Invalid age: " + age + ". Age must be between 0 and 130.");
        }
    }

    public static void validatePositiveNumber(double number, String fieldName) {
        if (number <= 0) {
            throw new InvalidDataException(fieldName + " must be a positive value greater than zero. Provided: " + number);
        }
    }

    public static void validateNonNegativeNumber(double number, String fieldName) {
        if (number < 0) {
            throw new InvalidDataException(fieldName + " cannot be negative. Provided: " + number);
        }
    }

    public static void validatePhone(String phone) {
        validateStringNotEmpty(phone, "Phone number");
        // Simple regex allowing 10-15 digits, optionally prefixed with +
        if (!phone.matches("^\\+?[0-9]{7,15}$")) {
            throw new InvalidDataException("Invalid phone number format: " + phone + ". Must contain 7-15 digits.");
        }
    }

    public static void validateEmail(String email) {
        validateStringNotEmpty(email, "Email");
        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
            throw new InvalidDataException("Invalid email address format: " + email);
        }
    }
}
