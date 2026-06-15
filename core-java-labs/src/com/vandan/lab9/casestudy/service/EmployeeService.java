package com.vandan.lab9.casestudy.service;

import com.vandan.lab9.casestudy.model.Department;
import com.vandan.lab9.casestudy.model.Employee;
import com.vandan.lab9.casestudy.repository.EmployeeRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeService {

    private List<Employee> employees;

    public EmployeeService() {
        this.employees = EmployeeRepository.getEmployees();
    }

    // 1. Find the sum of salary of all employees.
    public double getSumOfSalaries() {
        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();
    }

    // 2. List department names and count of employees in each department.
    public Map<String, Long> getDepartmentEmployeeCount() {
        return employees.stream()
                .filter(e -> e.getDepartment() != null)
                .collect(Collectors.groupingBy(
                        e -> e.getDepartment().getDepartmentName(),
                        Collectors.counting()
                ));
    }

    // 3. Find employees who don't report to anyone.
    public List<Employee> getEmployeesWithoutManager() {
        return employees.stream()
                .filter(e -> e.getManager() == null)
                .collect(Collectors.toList());
    }

    // 4. List employee name, salary and salary increased by 15%.
    public void printEmployeeSalaryWithIncrease() {
        employees.forEach(e -> {
            double increasedSalary = e.getSalary() * 1.15;
            System.out.printf("Name: %s %s, Current Salary: %.2f, Increased Salary (15%%): %.2f%n",
                    e.getFirstName(), e.getLastName(), e.getSalary(), increasedSalary);
        });
    }

    // 5. Sort employees by Employee ID, Department ID, First name.
    public List<Employee> sortEmployees() {
        return employees.stream()
                .sorted(Comparator
                        .comparing(Employee::getId)
                        .thenComparing(e -> e.getDepartment() != null ? e.getDepartment().getDepartmentId() : Integer.MAX_VALUE)
                        .thenComparing(Employee::getFirstName)
                )
                .collect(Collectors.toList());
    }
}
