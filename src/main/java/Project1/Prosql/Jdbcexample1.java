package Project1.Prosql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Jdbcexample1{
    public static void main(String[] args) {

        String dbURL = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "jananis@456";

        try (Connection conn = DriverManager.getConnection(dbURL, user, password)) {

            String sql = "INSERT INTO student2 (ID, Name, Course, Email) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, 1);
            ps.setString(2, "Janani");
            ps.setString(3, "Java");
            ps.setString(4, "janani@gmail.com");

            ps.executeUpdate();

            System.out.println("Record inserted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}