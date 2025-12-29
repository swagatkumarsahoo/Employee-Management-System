package com.swagat.ems.app;

import com.swagat.ems.exception.EmployeeNotFoundException;
import com.swagat.ems.model.Employee;
import com.swagat.ems.service.EmployeeService;
import com.swagat.ems.service.EmployeeServiceImpl;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1 -> {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Salary: ");
                        double salary = sc.nextDouble();

                        service.addEmployee(new Employee(id, name, salary));
                        System.out.println("Employee added successfully!");
                    }

                    case 2 -> service.getAllEmployees()
                            .forEach(System.out::println);

                    case 3 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        System.out.println(service.getEmployeeById(id));
                    }

                    case 4 -> {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        System.out.print("New Name: ");
                        String name = sc.next();
                        System.out.print("New Salary: ");
                        double salary = sc.nextDouble();

                        service.updateEmployee(id, name, salary);
                        System.out.println("Employee updated!");
                    }

                    case 5 -> {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        service.deleteEmployee(id);
                        System.out.println("Employee deleted!");
                    }

                    case 6 -> {
                        System.out.println("Thank you!");
                        System.exit(0);
                    }

                    default -> System.out.println("Invalid choice!");
                }

            } catch (EmployeeNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
