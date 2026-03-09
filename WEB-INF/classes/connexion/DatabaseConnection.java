package connexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static Connection getConnection() throws SQLException {
        try {
            String url = "jdbc:mysql://localhost:3306/bacc";
            String username = "root";
            String password = "";
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("DEBUG: Database connection successful");
            return conn;
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: MySQL Driver not found");
            throw new SQLException("MySQL Driver not found", e);
        } catch (SQLException e) {
            System.out.println("ERROR: Database connection failed: " + e.getMessage());
            throw e;
        }
    }
}