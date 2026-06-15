package com.vandan.lab5.ex3.exception;

/**
 * Custom exception thrown when an employee's salary is below the minimum threshold.
 */
public class EmployeeException extends Exception {

    private final int employeeId;

    public EmployeeException(String message, int employeeId) {
        super(message);
        this.employeeId = employeeId;
    }

    public int getEmployeeId() {
        return employeeId;
    }
}