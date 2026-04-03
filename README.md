# Employee Management System

## Overview

The Employee Management System is a Java-based application that allows users to manage employee records efficiently. It supports full CRUD operations (Create, Read, Update, Delete) and integrates with a MySQL database using JDBC. The application is available in both console-based and GUI-based versions.

---

## Features

- Add new employee records  
- View all employees  
- Update employee details (supports partial updates)  
- Delete employee records  
- Search employee by ID  
- Count total employees  
- Input validation to prevent invalid data  
- Duplicate ID prevention  
- Logging support (optional)

---

## Technology Stack

- Java  
- JDBC (Java Database Connectivity)  
- MySQL   
- Git and GitHub  

---

## Project Structure

EmployeeManagementSystem/

│  
├── model/  
│   └── Employee.java  
│  
├── dao/  
│   └── EmployeeDAO.java  
│  
├── util/  
│   ├── DBConnection.java  
│   └── LoggerUtil.java  
│  
├── main/  
│   └── MainApp.java  
│  
├── gui/  
│   └── EmployeeGUI.java  

---

## Database Configuration

Create the database and table using the following SQL:

sql
CREATE DATABASE ems;

USE ems;

CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    salary DOUBLE,
    department VARCHAR(100)
);

How to Run
Console Application
Run the following class:

main.MainApp

Key Functionalities
Add Employee
Adds a new employee after validating input and checking for duplicate ID.

Update Employee
Allows partial updates. If a field is skipped, the existing value is retained.

Delete Employee
Deletes employee after checking existence and confirming the action.

Search Employee
Fetches employee details by ID.

Count Employees
Displays total number of employees in the database.

JDBC Workflow
  Establish database connection
  Prepare SQL statements
  Execute queries
  Process results
  Close resources
  
OOP Concepts Used
  Encapsulation (Employee class)
  Abstraction (DAO layer)
  Modularity (package structure)
  Separation of concerns (UI, DAO, DB layers)
  
Future Enhancements
  Web-based UI using Spring Boot
  REST API implementation
  User authentication system
  Export data to Excel or PDF
  Pagination and filtering
