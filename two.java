package asses_15;

import java.sql.*;

public class two {
    public static void main(String[] args) {

        String name = "Hari";
        String email = "hari@gmail.com";
        String password = "abc123";
        String department = "IT";
        double salary = 50000;

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/validate", "root", "hari@22");

            // Check email
            String checkQuery = "SELECT * FROM employees WHERE email=?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setString(1, email);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                System.out.println("Email already exists!");
            } else {
                // Insert new employee
                String insertQuery =
                        "INSERT INTO employees(name,email,password,department,salary) VALUES(?,?,?,?,?)";

                PreparedStatement insertPs = con.prepareStatement(insertQuery);

                insertPs.setString(1, name);
                insertPs.setString(2, email);
                insertPs.setString(3, password);
                insertPs.setString(4, department);
                insertPs.setDouble(5, salary);

                int rows = insertPs.executeUpdate();

                if (rows > 0)
                    System.out.println("Employee inserted successfully!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}