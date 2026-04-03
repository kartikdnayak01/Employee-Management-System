package java.main;

import java.dao.EmployeeDAO;
import java.model.Employee;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("6. Search Employee by ID");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid choice!");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    //Add Employee

                    int id;
                    while (true) {
                        System.out.print("Enter ID: ");
                        if (sc.hasNextInt()) {
                            id = sc.nextInt();
                            sc.nextLine();
                            break;
                        } else {
                            System.out.println("Invalid ID!");
                            sc.next();
                        }
                    }


                    //Check duplicate
                    if (dao.existsById(id)) {
                        System.out.println("Employee with this ID already exists!");
                        break;
                    }

                    String name;
                    while (true) {
                        System.out.print("Enter Name: ");
                        name = sc.nextLine();
                        if (!name.trim().isEmpty()) break;
                        else System.out.println("Name cannot be empty!");
                    }

                    double salary;
                    while (true) {
                        System.out.print("Enter Salary: ");
                        if (sc.hasNextDouble()) {
                            salary = sc.nextDouble();
                            sc.nextLine();
                            if (salary > 0) break;
                            else System.out.println("Salary must be positive!");
                        } else {
                            System.out.println("Invalid salary!");
                            sc.next();
                        }
                    }

                    String dept;
                    while (true) {
                        System.out.print("Enter Department: ");
                        dept = sc.nextLine();
                        if (!dept.trim().isEmpty()) break;
                        else System.out.println("Department cannot be empty!");
                    }

                    dao.addEmployee(new Employee(id, name, salary, dept));
                    break;

                case 2:
                    // View Employees
                    dao.getAllEmployees().forEach(System.out::println);
                    break;

                case 3:

                    int updateId;
                    while (true) {
                        System.out.print("Enter Employee ID to update: ");
                        if (sc.hasNextInt()) {
                            updateId = sc.nextInt();
                            sc.nextLine();
                            break;
                        } else {
                            System.out.println("Invalid ID!");
                            sc.next();
                        }
                    }

                    if (!dao.existsById(updateId)) {
                        System.out.println("Employee does not exist!");
                        break;
                    }

                    // Fetch existing employee
                    Employee existing = dao.getEmployeeById(updateId);

                    // Allow skip (no loop here)
                    System.out.print("Enter new Name (leave blank to skip): ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new Salary (0 to skip): ");
                    double newSalary;
                    if (sc.hasNextDouble()) {
                        newSalary = sc.nextDouble();
                        sc.nextLine();
                    } else {
                        newSalary = 0;
                        sc.next();
                    }

                    System.out.print("Enter new Department (leave blank to skip): ");
                    String newDept = sc.nextLine();

                    // Apply partial update logic
                    if (newName.isEmpty()) newName = existing.getName();
                    if (newSalary == 0) newSalary = existing.getSalary();
                    if (newDept.isEmpty()) newDept = existing.getDepartment();

                    dao.updateEmployee(new Employee(updateId, newName, newSalary, newDept));
                    break;

                case 4:

                    int deleteId;
                    while (true) {
                        System.out.print("Enter Employee ID to delete: ");
                        if (sc.hasNextInt()) {
                            deleteId = sc.nextInt();
                            break;
                        } else {
                            System.out.println("Invalid ID!");
                            sc.next();
                        }
                    }

                    //CHECK BEFORE DELETE
                    if (!dao.existsById(deleteId)) {
                        System.out.println("Employee does not exist!");
                        break;
                    }

                    //  CONFIRMATION
                    System.out.print("Are you sure you want to delete? (yes/no): ");
                    sc.nextLine(); // consume newline
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("yes")) {
                        dao.deleteEmployee(deleteId);
                    } else {
                        System.out.println("Delete cancelled.");
                    }

                    break;

                case 6:
                    // Search Employee

                    int searchId;
                    while (true) {
                        System.out.print("Enter Employee ID to search: ");
                        if (sc.hasNextInt()) {
                            searchId = sc.nextInt();
                            break;
                        } else {
                            System.out.println("Invalid ID!");
                            sc.next();
                        }
                    }

                    Employee emp = dao.getEmployeeById(searchId);

                    if (emp != null) {
                        System.out.println("Employee Found:");
                        System.out.println(emp);
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}