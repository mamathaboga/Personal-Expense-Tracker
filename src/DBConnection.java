
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        Properties properties = new Properties();

try (FileInputStream fis = new FileInputStream("db.properties")) {
    properties.load(fis);
} catch (IOException e) {
    throw new SQLException("Unable to load db.properties", e);
}

String url = properties.getProperty("db.url");
String username = properties.getProperty("db.username");
String password = properties.getProperty("db.password");

        Connection con = DriverManager.getConnection(
            url, username, password
        );

        return con;
    }

    public static void main(String[] args) {

       try (Connection con = getConnection()) {
    System.out.println("Database connected successfully!");

       } catch (SQLException e) {
    System.out.println("Database connection failed!");
    System.out.println("Reason: " + e.getMessage());
}
    }
}
