package com.example.employeeservice.model;

public class EmployeewithDepartment {

    private Employee employee;
    private Department department;

    // Constructors
    public EmployeewithDepartment() {
    }

    public EmployeewithDepartment(Employee employee, Department department) {
        this.employee = employee;
        this.department = department;
    }

    // Getters and Setters
    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "EmployeeWithDepartment{" +
                "employee=" + employee +
                ", department=" + department +
                '}';
    }
}
