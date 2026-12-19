
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteExpense {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM expenses WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 1);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense deleted successfully!");
            } else {
                System.out.println("Expense ID not found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
