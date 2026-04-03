package java.model;

public class Employee {

    private int id;
    private String name;
    private double salary;
    private String department;

    // Constructor
    public Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for Salary
    public double getSalary() {
        return salary;
    }

    // Setter for Salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Getter for Department
    public String getDepartment() {
        return department;
    }

    // Setter for Department
    public void setDepartment(String department) {
        this.department = department;
    }

    // toString() method (very important)
    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Salary: " + salary +
                ", Department: " + department;
    }
}