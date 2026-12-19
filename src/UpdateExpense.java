
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateExpense {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE expenses SET amount = ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, 300.0);
            ps.setInt(2, 1);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense updated successfully!");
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
