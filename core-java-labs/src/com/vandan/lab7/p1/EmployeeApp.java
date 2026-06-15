package com.vandan.lab7.p1;

import com.vandan.lab7.bean.Employee;
import com.vandan.lab7.exception.EmployeeException;
import com.vandan.lab7.service.EmployeeService;
import com.vandan.lab7.service.EmployeeServiceImpl;

import java.util.List;
import java.util.Scanner;

/**
 * Presentation layer — handles user input/output and invokes service methods.
 */
public class EmployeeApp {

    private static final EmployeeService service = new EmployeeServiceImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> searchByScheme();
                case 3 -> deleteEmployee();
                case 4 -> displayAllEmployees();
                case 5 -> { running = false; System.out.println("Goodbye!"); }
                default -> System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }

        scanner.close();
    }

    // ── Menu ─────────────────────────────────────────────────────────────────

    static void printMenu() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    Employee Insurance Management     ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Add Employee                     ║");
        System.out.println("║  2. Search Employees by Scheme       ║");
        System.out.println("║  3. Delete Employee                  ║");
        System.out.println("║  4. Display All Employees            ║");
        System.out.println("║  5. Exit                             ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ── Operations ───────────────────────────────────────────────────────────

    static void addEmployee() {
        System.out.println("\n-- Add Employee --");
        System.out.print("Enter ID         : "); int id     = readInt();
        System.out.print("Enter Name       : "); String name = scanner.nextLine().trim();
        System.out.print("Enter Salary     : "); double salary = readDouble();
        System.out.print("Enter Designation: "); String desig  = scanner.nextLine().trim();

        Employee emp = new Employee(id, name, salary, desig);
        try {
            service.addEmployee(emp);
            System.out.println("Insurance Scheme assigned: " + emp.getInsuranceScheme());
        } catch (EmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void searchByScheme() {
        System.out.println("\n-- Search by Insurance Scheme --");
        System.out.println("Available schemes: Scheme A, Scheme B, Scheme C, No Scheme");
        System.out.print("Enter scheme: ");
        String scheme = scanner.nextLine().trim();

        try {
            List<Employee> employees = service.getEmployeesByScheme(scheme);
            System.out.println("\nEmployees under \"" + scheme + "\":");
            EmployeeServiceImpl.printHeader();
            employees.forEach(System.out::println);
            EmployeeServiceImpl.printFooter();
        } catch (EmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void deleteEmployee() {
        System.out.println("\n-- Delete Employee --");
        System.out.print("Enter Employee ID to delete: ");
        int id = readInt();

        try {
            service.deleteEmployee(id);
        } catch (EmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void displayAllEmployees() {
        System.out.println("\n-- All Employees --");
        var allEmployees = service.getAllEmployees();
        if (allEmployees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        EmployeeServiceImpl.printHeader();
        allEmployees.values().forEach(System.out::println);
        EmployeeServiceImpl.printFooter();
    }

    // ── Input helpers ─────────────────────────────────────────────────────────

    static int readInt() {
        int value = Integer.parseInt(scanner.nextLine().trim());
        return value;
    }

    static double readDouble() {
        double value = Double.parseDouble(scanner.nextLine().trim());
        return value;
    }
}