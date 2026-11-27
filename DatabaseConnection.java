import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // database connection info (change these to your own Oracle account)
    private static final String URL = "jdbc:oracle:thin:@calvin.humber.ca:1521:grok";
    private static final String USER = "your_n_number";
    private static final String PASSWORD = "your_password";
    // connect to the Oracle database and return the connection
    // returns null if the connection fails
    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            return conn;
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }

    // quick test to check if the connection works
    public static void main(String[] args) {
        Connection conn = getConnection();

        if (conn != null) {
            System.out.println("Connected to the database successfully!");
            try {
                conn.close(); // close the connection after the test
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e.getMessage());
            }
        } else {
            System.out.println("Could not connect. Please check the URL, username and password.");
        }
    }
}