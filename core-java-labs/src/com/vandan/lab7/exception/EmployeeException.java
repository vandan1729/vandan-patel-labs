package com.vandan.lab7.exception;

/**
 * Custom exception for invalid employee operations.
 */
public class EmployeeException extends Exception {

    public EmployeeException(String message) {
        super(message);
    }
}