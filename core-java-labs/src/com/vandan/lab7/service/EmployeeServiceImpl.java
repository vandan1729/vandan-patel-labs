package com.vandan.lab7.service;

import com.vandan.lab7.bean.Employee;
import com.vandan.lab7.exception.EmployeeException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Implementation of EmployeeService.
 */
public class EmployeeServiceImpl implements EmployeeService {

    private final HashMap<Integer, Employee> employeeMap = new HashMap<>();

    @Override
    public void addEmployee(Employee employee) throws EmployeeException {
        if (employee == null) {
            throw new EmployeeException("Employee cannot be null.");
        }
        if (employeeMap.containsKey(employee.getId())) {
            throw new EmployeeException("Employee with ID " + employee.getId() + " already exists.");
        }
        String scheme = findInsuranceScheme(employee.getSalary(), employee.getDesignation());
        employee.setInsuranceScheme(scheme);
        employeeMap.put(employee.getId(), employee);
        System.out.println("Employee added successfully: " + employee.getName());
    }

    @Override
    public String findInsuranceScheme(double salary, String designation) {
        if (salary >= 40000) {
            return "Scheme A";
        } else if (salary >= 20000) {
            return "Scheme B";
        } else if (salary > 5000) {
            return "Scheme C";
        } else {
            return "No Scheme";
        }
    }

    @Override
    public List<Employee> getEmployeesByScheme(String scheme) throws EmployeeException {
        if (scheme == null || scheme.isBlank()) {
            throw new EmployeeException("Insurance scheme cannot be blank.");
        }
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employeeMap.values()) {
            if (emp.getInsuranceScheme().equalsIgnoreCase(scheme)) {
                result.add(emp);
            }
        }
        if (result.isEmpty()) {
            throw new EmployeeException("No employees found under scheme: " + scheme);
        }
        return result;
    }

    @Override
    public void deleteEmployee(int id) throws EmployeeException {
        if (!employeeMap.containsKey(id)) {
            throw new EmployeeException("Employee with ID " + id + " not found.");
        }
        Employee removed = employeeMap.remove(id);
        System.out.println("Employee deleted: " + removed.getName());
    }

    @Override
    public HashMap<Integer, Employee> getAllEmployees() {
        return employeeMap;
    }

    @Override
    public void displayEmployee(int id) throws EmployeeException {
        if (!employeeMap.containsKey(id)) {
            throw new EmployeeException("Employee with ID " + id + " not found.");
        }
        Employee emp = employeeMap.get(id);
        printHeader();
        System.out.println(emp);
        printFooter();
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    public static void printHeader() {
        System.out.println("+------+-----------------+----------+--------------------+--------------+");
        System.out.println("| ID   | Name            |   Salary | Designation        | Scheme       |");
        System.out.println("+------+-----------------+----------+--------------------+--------------+");
    }

    public static void printFooter() {
        System.out.println("+------+-----------------+----------+--------------------+--------------+");
    }
}