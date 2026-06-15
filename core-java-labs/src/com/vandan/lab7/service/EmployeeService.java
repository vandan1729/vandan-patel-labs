package com.vandan.lab7.service;

import com.vandan.lab7.bean.Employee;
import com.vandan.lab7.exception.EmployeeException;

import java.util.HashMap;
import java.util.List;

/**
 * Interface defining Employee service operations.
 */
public interface EmployeeService {

    /**
     * Adds an employee to the store.
     */
    void addEmployee(Employee employee) throws EmployeeException;

    /**
     * Assigns insurance scheme based on salary and designation.
     */
    String findInsuranceScheme(double salary, String designation);

    /**
     * Returns list of employees matching a given insurance scheme.
     */
    List<Employee> getEmployeesByScheme(String scheme) throws EmployeeException;

    /**
     * Deletes an employee by ID.
     */
    void deleteEmployee(int id) throws EmployeeException;

    /**
     * Returns all employees.
     */
    HashMap<Integer, Employee> getAllEmployees();

    /**
     * Displays details of a single employee.
     */
    void displayEmployee(int id) throws EmployeeException;
}