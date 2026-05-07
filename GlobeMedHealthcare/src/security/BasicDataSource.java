package security;

import java.sql.*;

public class BasicDataSource implements DataSource {

    private Connection connection;

    public BasicDataSource() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void writeData(String data) {
        try {
            String sql = "INSERT INTO app_logs (log_data) VALUES (?)";
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, data);
            pstmt.executeUpdate();
            System.out.println("Data saved to database.");
        } catch (SQLException e) {
            System.err.println("Database Write Error: " + e.getMessage());
        }
    }

    @Override
    public String readData() {
        try {
            String sql = "SELECT log_data FROM app_logs ORDER BY id DESC LIMIT 1";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
                return rs.getString("log_data");
            }
        } catch (SQLException e) {
            System.err.println("Database Read Error: " + e.getMessage());
        }
        return "No data found";
    }
}