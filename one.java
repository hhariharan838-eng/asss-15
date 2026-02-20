package asses_15;

import java.sql.*;

public class one {
    public static void main(String[] args) {

        String email = "user@gmail.com";
        String password = "12345";

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/validate", "root", "hari@22");

            String query = "SELECT * FROM employees WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful!");
            } else {
                System.out.println("Invalid Email or Password");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
