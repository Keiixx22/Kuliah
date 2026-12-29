import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/pbo1";
        String user = "pandu";
        String password = "pandu123";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to MySQL!");
        } catch (SQLException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
}