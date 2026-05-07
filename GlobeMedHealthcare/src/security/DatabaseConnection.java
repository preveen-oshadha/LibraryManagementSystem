package security;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton class to manage the connection to the globmed_dbm database.
 */
public class DatabaseConnection {

    private static DatabaseConnection instance;
    private Connection connection;
    
    // Database credentials - Update these as per your local setup
    private final String url = "jdbc:mysql://localhost:3306/globmed_dbm";
    private final String user = "root";
    private final String password = "$0o9p2B2@#!*";

    private DatabaseConnection() {
        try {
            // Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected: globmed_dbm");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database Connection Failed: " + e.getMessage());
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        } else {
            try {
                if (instance.getConnection() == null || instance.getConnection().isClosed()) {
                    instance = new DatabaseConnection();
                }
            } catch (SQLException e) {
                instance = new DatabaseConnection();
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
