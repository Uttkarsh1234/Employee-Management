package com.example.employeeservice.Service;

import com.example.employeeservice.model.Employee;
import com.example.employeeservice.dto.Department;
import com.example.employeeservice.dto.EmployeeResponse;
import com.example.employeeservice.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    // Add a new employee
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get a single employee by ID
    public Employee getEmployeeById(Long id) {
        Optional<Employee> emp = repository.findById(id);
        return emp.orElse(null);
    }

    // Delete an employee
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    // ✅ Get employee with department safely
    public EmployeeResponse getEmployeeWithDepartment(Long Id) {
        Employee employee = repository.findById(Id).orElse(null);
        if (employee == null) return null;

        Department department = null;
        try {
            // Make sure the URL matches department-service endpoint
            department = restTemplate.getForObject(
                "http://localhost:8081/departments/" + employee.getDepartmentId(),
                Department.class
            );
        } catch (Exception e) {
            System.out.println("⚠ Department service unavailable: " + e.getMessage());
        }

        return new EmployeeResponse(employee, department);
    }
}
