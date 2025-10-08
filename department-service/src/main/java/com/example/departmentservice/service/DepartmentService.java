package com.example.departmentservice.service;

import com.example.departmentservice.model.Department;
import com.example.departmentservice.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    public Department addDepartment(Department department) {
        return repository.save(department);
    }

    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Department updateDepartment(Long id, Department department) {
        Department existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(department.getName());
            return repository.save(existing);
        }
        return null;
    }

    public void deleteDepartment(Long id) {
        repository.deleteById(id);
    }
}
