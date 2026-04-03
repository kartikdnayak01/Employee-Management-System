package java.dao;

import java.model.Employee;
import java.util.DBConnection;
import java.util.LoggerUtil;

import java.sql.*;
import java.util.ArrayList;

public class EmployeeDAO {

    //INSERT
    public void addEmployee(Employee emp) {
        String query = "INSERT INTO employee VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, emp.getId());
            ps.setString(2, emp.getName());
            ps.setDouble(3, emp.getSalary());
            ps.setString(4, emp.getDepartment());

            ps.executeUpdate();
            LoggerUtil.info("Employee added: " + emp.getName());

        } catch (Exception e) {
            LoggerUtil.error(e.getMessage());
        }
    }

    // SELECT
    public ArrayList<Employee> getAllEmployees() {
        ArrayList<Employee> list = new ArrayList<>();
        String query = "SELECT * FROM employee";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getString("department")
                );
                list.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    //DELETE
    public void deleteEmployee(int id) {
        String query = "DELETE FROM employee WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                LoggerUtil.info("Employee deleted with ID: " + id);
            else
                System.out.println("Employee not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //UPDATE
    public void updateEmployee(Employee emp) {
        String query = "UPDATE employee SET name=?, salary=?, department=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, emp.getName());
            ps.setDouble(2, emp.getSalary());
            ps.setString(3, emp.getDepartment());
            ps.setInt(4, emp.getId());

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee updated in database!");
            else
                System.out.println("Employee not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //SEARCH BY ID
    public Employee getEmployeeById(int id) {
        String query = "SELECT * FROM employee WHERE id = ?";
        Employee emp = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getString("department")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return emp;
    }
    // CHECK IF EMPLOYEE EXISTS BY ID
    public boolean existsById(int id) {
        String query = "SELECT id FROM employee WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if exists

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}