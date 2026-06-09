package com.vandan.lab5.ex3;

import com.vandan.lab5.ex3.exception.EmployeeException;

/**
 * Validates employee salary — throws EmployeeException if salary is below 3000.
 */
public class Exercise3 {

    private static final int MINIMUM_SALARY = 3000;

    /**
     * Validates an employee's salary.
     * @param employeeId the employee's ID
     * @param salary     the employee's salary
     * @throws EmployeeException if salary is below MINIMUM_SALARY
     */
    static void validateSalary(int employeeId, double salary) throws EmployeeException {
        if (salary < MINIMUM_SALARY) {
            throw new EmployeeException(
                String.format("Employee [ID: %d] has salary %.2f, which is below the minimum of %d.",
                    employeeId, salary, MINIMUM_SALARY),
                employeeId
            );
        }
        System.out.printf("Employee [ID: %d] salary %.2f is valid.%n", employeeId, salary);
    }

    public static void main(String[] args) {
        int[][] testData = {
            // { employeeId, salary }
        };

        Object[][] employees = {
            { 101, 5000.00 },
            { 102, 2500.00 },
            { 103, 3000.00 },
            { 104, 1500.00 }
        };

        for (Object[] emp : employees) {
            int id     = (int) emp[0];
            double sal = (double) emp[1];
            try {
                validateSalary(id, sal);
            } catch (EmployeeException e) {
                System.out.println("Exception caught [Employee ID " + e.getEmployeeId() + "]: "
                                   + e.getMessage());
            }
        }
    }
}