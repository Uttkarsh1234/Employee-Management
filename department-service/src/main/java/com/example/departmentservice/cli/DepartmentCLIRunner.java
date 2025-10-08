package com.example.departmentservice.cli;

import com.example.departmentservice.model.Department;
import com.example.departmentservice.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class DepartmentCLIRunner implements CommandLineRunner {

    private final DepartmentService departmentService;
    private final Scanner scanner = new Scanner(System.in);

    @Autowired
    public DepartmentCLIRunner(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @Override
    public void run(String... args) {
        while (true) {
            System.out.println("\n=== Department CLI ===");
            System.out.println("1. Add Department");
            System.out.println("2. View Department by ID");
            System.out.println("3. Delete Department");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addDepartment();
                case 2 -> viewDepartment();
                case 3 -> deleteDepartment();
                case 4 -> {
                    System.out.println("Exiting Department CLI...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private void addDepartment() {
        System.out.print("Enter Department Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department Location: ");
        String location = scanner.nextLine();

        Department dept = new Department();
        dept.setName(name);
        dept.setLocation(location);

        departmentService.addDepartment(dept);
        System.out.println("✅ Department saved successfully!");
    }

    private void viewDepartment() {
        System.out.print("Enter Department ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        Department dept = departmentService.getDepartmentById(id);
        if (dept == null) {
            System.out.println("❌ Department not found");
        } else {
            System.out.println("Department: " + dept.getName() + " (" + dept.getLocation() + ")");
        }
    }

    private void deleteDepartment() {
        System.out.print("Enter Department ID to delete: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        departmentService.deleteDepartment(id);
        System.out.println("🗑 Department deleted successfully!");
    }
}
