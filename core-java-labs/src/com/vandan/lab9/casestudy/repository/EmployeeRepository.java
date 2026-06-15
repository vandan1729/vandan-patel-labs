package com.vandan.lab9.casestudy.repository;

import com.vandan.lab9.casestudy.model.Department;
import com.vandan.lab9.casestudy.model.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeRepository {
    private static List<Department> departments = new ArrayList<>();
    private static List<Employee> employees = new ArrayList<>();

    static {
        // Initialize departments
        Department hr = new Department(1, "HR");
        Department engineering = new Department(2, "Engineering");
        Department sales = new Department(3, "Sales");
        
        departments.addAll(Arrays.asList(hr, engineering, sales));

        // Initialize employees
        Employee ceo = new Employee(100, "John", "Doe", 150000.0, LocalDate.of(2015, 1, 10), null, null);
        Employee cto = new Employee(101, "Alice", "Smith", 120000.0, LocalDate.of(2016, 5, 15), engineering, ceo);
        Employee eng1 = new Employee(102, "Bob", "Johnson", 80000.0, LocalDate.of(2020, 3, 20), engineering, cto);
        Employee eng2 = new Employee(103, "Charlie", "Brown", 85000.0, LocalDate.of(2019, 7, 22), engineering, cto);
        Employee hrMgr = new Employee(104, "Diana", "Prince", 90000.0, LocalDate.of(2018, 11, 5), hr, ceo);
        Employee salesRep = new Employee(105, "Eve", "Davis", 70000.0, LocalDate.of(2021, 2, 1), sales, ceo);

        employees.addAll(Arrays.asList(ceo, cto, eng1, eng2, hrMgr, salesRep));
    }

    public static List<Employee> getEmployees() {
        return employees;
    }

    public static List<Department> getDepartments() {
        return departments;
    }
}
