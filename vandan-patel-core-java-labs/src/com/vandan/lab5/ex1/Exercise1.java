package com.vandan.lab5.ex1;

// Custom exception
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class Exercise1 {

    /**
     * Validates that age is above 15.
     * @param age the age to validate
     * @throws InvalidAgeException if age is 15 or below
     */
    static void validateAge(int age) throws InvalidAgeException {
        if (age <= 15) {
            throw new InvalidAgeException("Invalid age: " + age + ". Age must be above 15.");
        }
        System.out.println("Age " + age + " is valid.");
    }

    public static void main(String[] args) {
        int[] testAges = { 20, 15, 10, 16 };

        for (int age : testAges) {
            try {
                validateAge(age);
            } catch (InvalidAgeException e) {
                System.out.println("Exception caught: " + e.getMessage());
            }
        }
    }
}