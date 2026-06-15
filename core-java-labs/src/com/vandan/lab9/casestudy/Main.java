package com.vandan.lab9.casestudy;

import com.vandan.lab9.casestudy.model.Employee;
import com.vandan.lab9.casestudy.service.EmployeeService;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        System.out.println("--- 1. Sum of all salaries ---");
        System.out.println("Total Salary: " + service.getSumOfSalaries());

        System.out.println("\n--- 2. Department names and count of employees ---");
        Map<String, Long> deptCount = service.getDepartmentEmployeeCount();
        deptCount.forEach((dept, count) -> System.out.println(dept + ": " + count));

        System.out.println("\n--- 3. Employees who don't report to anyone ---");
        List<Employee> bosses = service.getEmployeesWithoutManager();
        bosses.forEach(System.out::println);

        System.out.println("\n--- 4. Employee salary with 15% increase ---");
        service.printEmployeeSalaryWithIncrease();

        System.out.println("\n--- 5. Sorted Employees ---");
        List<Employee> sorted = service.sortEmployees();
        sorted.forEach(System.out::println);
    }
}
