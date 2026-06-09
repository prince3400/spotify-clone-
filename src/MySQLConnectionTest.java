import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnectionTest {
    public static void main(String[] args) {
        // Replace these with your actual DB credentials
        String url = "jdbc:mysql://localhost:3306/PROJECT";
        String username = "root";
        String password = "prince23400";

        try {
            // Load MySQL JDBC driver (optional in modern Java)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Attempt connection
            Connection connection = DriverManager.getConnection(url, username, password);

            if (connection != null) {
                System.out.println("✅ Successfully connected to MySQL!");
                connection.close();
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Failed to connect to MySQL.");
            e.printStackTrace();
        }
    }
}
