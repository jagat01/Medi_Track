package com.airtribe.meditrack.exception;

/**
 * Custom Exception thrown when data validation fails.
 * Demonstrates custom runtime exception and exception chaining.
 */
public class InvalidDataException extends RuntimeException {

    public InvalidDataException(String message) {
        super(message);
    }

    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
