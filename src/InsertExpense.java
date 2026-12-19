
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertExpense {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/expense_db";
        String username = "root";
        String password = "mamatha@2498";

        String query = "INSERT INTO expenses (name, amount, category, expense_date) VALUES (?, ?, ?, ?)";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "Food");
            ps.setDouble(2, 250.0);
            ps.setString(3, "Personal");
            ps.setDate(4, java.sql.Date.valueOf("2026-12-14"));

            int rows = ps.executeUpdate();

            System.out.println(rows + " expense inserted successfully!");

            ps.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Error occurred!");
            e.printStackTrace();

        }
    }
}
