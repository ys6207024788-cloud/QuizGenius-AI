
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:mysql://127.0.0.1:3306/quiz_db";

    private static final String USER = "root";

    private static final String PASSWORD =
        System.getenv("DB_PASSWORD");

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
            URL, USER, PASSWORD);
    }

    public static void main(String[] args) {

        try (Connection conn = getConnection()) {

            System.out.println(
                "Database connected successfully!");

        } catch (SQLException e) {

            System.out.println(
                "Connection failed: " + e.getMessage());
        }
    }
}
