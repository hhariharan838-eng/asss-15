package asses_15;

import java.sql.*;

public class three {
    public static void main(String[] args) {

        String department = "IT";

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/validate", "root", "hari@22");

            String query =
                    "UPDATE employees SET salary = salary + (salary * 0.10) WHERE department=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, department);

            int rows = ps.executeUpdate();

            System.out.println(rows + " employees salary updated.");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}