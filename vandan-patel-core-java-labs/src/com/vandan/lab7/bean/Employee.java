package com.vandan.lab7.bean;

/**
 * Bean class representing an Employee.
 */
public class Employee {

    private int id;
    private String name;
    private double salary;
    private String designation;
    private String insuranceScheme;

    public Employee() {}

    public Employee(int id, String name, double salary, String designation) {
        this.id          = id;
        this.name        = name;
        this.salary      = salary;
        this.designation = designation;
    }

    public int getId()                          { return id; }
    public String getName()                     { return name; }
    public double getSalary()                   { return salary; }
    public String getDesignation()              { return designation; }
    public String getInsuranceScheme()          { return insuranceScheme; }

    public void setId(int id)                   { this.id = id; }
    public void setName(String name)            { this.name = name; }
    public void setSalary(double salary)        { this.salary = salary; }
    public void setDesignation(String d)        { this.designation = d; }
    public void setInsuranceScheme(String s)    { this.insuranceScheme = s; }

    @Override
    public String toString() {
        return String.format(
            "| %-4d | %-15s | %8.2f | %-18s | %-12s |",
            id, name, salary, designation, insuranceScheme
        );
    }
}