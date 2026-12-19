
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisplayExpenses {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM expenses";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                double amount = rs.getDouble("amount");
                String category = rs.getString("category");
                String date = rs.getString("expense_date");

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Amount: " + amount);
                System.out.println("Category: " + category);
                System.out.println("Date: " + date);

                System.out.println("--------------------");
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
