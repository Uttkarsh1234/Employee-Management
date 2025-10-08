package com.example.employeeservice.dto;

import com.example.employeeservice.model.Employee;

public class EmployeeResponse {
    private Employee employee;
    private Department department;

    public EmployeeResponse() {
        // no-argument constructor
    }
    public EmployeeResponse(Employee employee, Department department) {
        this.employee = employee;
        this.department = department;
    }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}

