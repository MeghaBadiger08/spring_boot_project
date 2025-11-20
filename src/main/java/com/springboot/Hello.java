package com.springboot;

import org.springframework.web.bind.annotation.*;
import java.sql.*;
import java.util.*;

@RestController
@RequestMapping("/customer")
public class Hello {

    // ✅ 1️⃣ Fetch all customers
    @GetMapping("/all")
    public List<Customer> getCustomerRecord() {
        List<Customer> list = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "root");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM customer");

            while (rs.next()) {
                list.add(new Customer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("location")
                ));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ 2️⃣ Insert customer
    @PostMapping("/add")
    public String insertCustomer(@RequestBody Customer c) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "root");
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO customer (id, name, location) VALUES (?, ?, ?)");
            ps.setInt(1, c.getId());
            ps.setString(2, c.getName());
            ps.setString(3, c.getLocation());
            ps.executeUpdate();
            con.close();
            return "Customer inserted successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error inserting customer.";
        }
    }

    // ✅ 3️⃣ Update customer
    @PutMapping("/update/{id}")
    public String updateCustomer(@PathVariable int id, @RequestBody Customer c) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "root");
            PreparedStatement ps = con.prepareStatement(
                "UPDATE customer SET name=?, location=? WHERE id=?");
            ps.setString(1, c.getName());
            ps.setString(2, c.getLocation());
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            con.close();
            return rows > 0 ? "Updated!" : "No record found!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error updating customer.";
        }
    }

    // ✅ 4️⃣ Delete customer
    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable int id) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "root");
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM customer WHERE id=?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            con.close();
            return rows > 0 ? "Deleted!" : "No record found!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting customer.";
        }
    }
}
