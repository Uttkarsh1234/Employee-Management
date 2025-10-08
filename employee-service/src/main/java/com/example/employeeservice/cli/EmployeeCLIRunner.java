package com.example.employeeservice.cli;

import com.example.employeeservice.dto.EmployeeResponse;
import com.example.employeeservice.model.Employee;
import com.example.employeeservice.Service.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class EmployeeCLIRunner implements CommandLineRunner {

    private final EmployeeService employeeService;
    private final Scanner scanner = new Scanner(System.in);

    public EmployeeCLIRunner(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public void run(String... args) {
        while (true) {
            System.out.println("\n===== Employee CLI =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. View Employee with Department");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = -1;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } else {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> viewEmployeeWithDepartment();
                case 4 -> deleteEmployee();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    private void addEmployee() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter departmentId: ");
        Long departmentId = scanner.nextLong();
        scanner.nextLine();

        Employee emp = new Employee();
        emp.setName(name);
        emp.setEmail(email);
        emp.setDepartmentId(departmentId);

        try {
            employeeService.addEmployee(emp);
            System.out.println("✅ Employee saved successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private void viewEmployees() {
        employeeService.getAllEmployees().forEach(emp ->
                System.out.println(emp.getId() + ": " + emp.getName() + " | " + emp.getEmail() + " | Dept ID: " + emp.getDepartmentId()));
    }

   private void viewEmployeeWithDepartment() {
    System.out.print("Enter Employee ID: ");
    Long id = scanner.nextLong();
    scanner.nextLine();

    try {
        EmployeeResponse response = employeeService.getEmployeeWithDepartment(id);

        if (response == null || response.getEmployee() == null) {
            System.out.println("❌ Employee not found");
            return;
        }

        System.out.println("Employee: " + response.getEmployee().getName() +
                ", Email: " + response.getEmployee().getEmail());

        if (response.getDepartment() != null) {
            System.out.println("Department: " + response.getDepartment().getName() +
                    " (" + response.getDepartment().getLocation() + ")");
        } else {
            System.out.println("⚠ Department info not available");
        }

    } catch (Exception e) {
        System.out.println("❌ Error while fetching employee with department: " + e.getMessage());
        // don’t exit the app, just continue loop
    }
}


    private void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        employeeService.deleteEmployee(id);
        System.out.println("🗑 Employee deleted successfully!");
    }
}
