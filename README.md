# Employee Management System
A Java console-based application for managing employee records using JDBC and MySQL. Built with layered architecture (DAO + Service + Interface).

## Features
 - Add, view, update, and delete employee records
 - Fetch employee by ID or name
 - JDBC-based MySQL connectivity
 - Modular DAO and service layers
 - POJO-based entity modeling
 - Console-driven user interface with validation

## Tech Stack
 - Java 17+
 - MySQL
 - JDBC
 - Scanner (CLI input)

## Setup Instructions
  1. Clone the repository
    ```bash
    git clone https://github.com/your-username/employee-management-jdbc-console.git
    
  2.  Create a MySQL database named `employeedb` and a table:
       
    ``
    CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    address VARCHAR(255),
    department VARCHAR(100),
    salary DOUBLE
    );
    ``

  4. Update your DB credentials in `CreateConnection.java`:

    
    ``
    private static final String url = "jdbc:mysql://localhost:3306/employeedb";
    private static final String username = "root";
    private static final String password = "*****";
    ``
  4. Run `App.java` to launch CLI interface.

## Sample Menu
    
    --- Employee Database Menu ---
      
    1. Add Employee
    2. View Employees
    3. Update Employee
    4. Delete Employee
    5. Exit
  


