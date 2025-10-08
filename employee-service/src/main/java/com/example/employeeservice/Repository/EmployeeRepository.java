package com.example.employeeservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employeeservice.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
}
