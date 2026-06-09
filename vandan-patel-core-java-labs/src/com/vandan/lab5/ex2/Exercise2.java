package com.vandan.lab5.ex2;

// Custom exception
class InvalidNameException extends Exception {
    InvalidNameException(String message) {
        super(message);
    }
}

public class Exercise2 {

    /**
     * Validates that neither firstName nor lastName is blank.
     * @param firstName employee's first name
     * @param lastName  employee's last name
     * @throws InvalidNameException if either name is blank
     */
    static void validateName(String firstName, String lastName) throws InvalidNameException {
        if (firstName == null || firstName.isBlank()) {
            throw new InvalidNameException("First name cannot be blank.");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new InvalidNameException("Last name cannot be blank.");
        }
        System.out.println("Valid name: " + firstName + " " + lastName);
    }

    public static void main(String[] args) {
        String[][] testCases = {
            { "John",  "Doe"   },
            { "",      "Smith" },
            { "Alice", ""      },
            { "  ",    "Brown" }
        };

        for (String[] tc : testCases) {
            try {
                validateName(tc[0], tc[1]);
            } catch (InvalidNameException e) {
                System.out.println("Exception caught: " + e.getMessage());
            }
        }
    }
}