package java.service;

import java.model.Employee;
import java.util.ArrayList;

public class EmployeeService {

    private ArrayList<Employee> employeeList = new ArrayList<>();

    //Add Employee
    public void addEmployee(Employee emp) {
        employeeList.add(emp);
        System.out.println("Employee added successfully!");
    }

    //View All Employees
    public void viewEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee emp : employeeList) {
            System.out.println(emp);
        }
    }

    //Delete Employee
    public void deleteEmployee(int id) {
        Employee toRemove = null;

        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                toRemove = emp;
                break;
            }
        }

        if (toRemove != null) {
            employeeList.remove(toRemove);
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    //Update Employee
    public void updateEmployee(int id, String name, double salary, String department) {

        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                emp.setName(name);
                emp.setSalary(salary);
                emp.setDepartment(department);
                System.out.println("Employee updated successfully!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }
}