package com.example.departmentservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.departmentservice.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    boolean existsByName(String name);
}
