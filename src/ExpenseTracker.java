
import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");

            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Calculate Total Expenses");
            System.out.println("6. Category Wise Expense Report");
            System.out.println("7. Search Expense By ID");
            System.out.println("8. Monthly Expense Report");
            System.out.println("9. Exit");
           

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addExpense(sc);
                    break;

                case 2:
                    viewExpenses();
                    break;

               case 3:
                    updateExpense(sc);
                    break;

               case 4:
                    deleteExpense(sc);
                    break;

                    case 5:
                       calculateTotalExpenses();
                        break;
                    case 6:
                        categoryWiseExpenses();
                        break;
                    case 7:
                        searchExpenseById(sc);
                        break;
                    case 8:
                        monthlyExpenseReport();
                        break;

                    case 9:
                         System.out.println("Thank you for using Expense Tracker!");
                         break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }

public static void addExpense(Scanner sc) {

    System.out.print("Enter expense name: ");
    String name = sc.nextLine().trim();

if (name.isEmpty()) {
    System.out.println("Expense name cannot be empty!");
    return;
}

    System.out.print("Enter amount: ");
   double amount;

try {
    amount = Double.parseDouble(sc.nextLine());

    if (!Double.isFinite(amount) || amount <= 0) {
        System.out.println("Enter a valid amount greater than zero!");
        return;
    }

} catch (NumberFormatException e) {
    System.out.println("Invalid amount! Please enter a number.");
    return;
}

if (amount <= 0) {
    System.out.println("Amount must be greater than zero!");
    return;
}

    System.out.print("Enter category: ");
    String category = sc.nextLine().trim();

if (category.isEmpty()) {
    System.out.println("Category cannot be empty!");
    return;
}

    System.out.print("Enter date (YYYY-MM-DD): ");
    String date = sc.nextLine().trim();

try {
    java.time.LocalDate.parse(date);
} catch (java.time.format.DateTimeParseException e) {
    System.out.println("Invalid date! Enter date in YYYY-MM-DD format.");
    return;
}

    String query = "INSERT INTO expenses " +
                   "(name, amount, category, expense_date) " +
                   "VALUES (?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setString(1, name);
        ps.setDouble(2, amount);
        ps.setString(3, category);
        ps.setDate(4, java.sql.Date.valueOf(date));

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Expense added successfully!");
        }

    } catch (SQLException | IllegalArgumentException e) {

        System.out.println("Error: " + e.getMessage());

    }
}


public static void viewExpenses() {

    String query = "SELECT * FROM expenses";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("\n===== ALL EXPENSES =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Amount: " + rs.getDouble("amount"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Date: " + rs.getDate("expense_date"));

            System.out.println("--------------------");
        }

        if (!found) {
            System.out.println("No expenses found!");
        }

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }
}
public static void updateExpense(Scanner sc) {

    System.out.print("Enter expense ID to update: ");
    int id;

try {
    id = Integer.parseInt(sc.nextLine());

    if (id <= 0) {
        System.out.println("ID must be greater than zero!");
        return;
    }

} catch (NumberFormatException e) {
    System.out.println("Invalid ID! Please enter a number.");
    return;
}

    System.out.print("Enter new amount: ");
    double amount = Double.parseDouble(sc.nextLine());

    String query = "UPDATE expenses SET amount = ? WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setDouble(1, amount);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Expense updated successfully!");
        } else {
            System.out.println("Expense ID not found!");
        }

    } catch (SQLException | IllegalArgumentException e) {

        System.out.println("Error: " + e.getMessage());

    }
}

public static void deleteExpense(Scanner sc) {

    System.out.print("Enter expense ID to delete: ");
    int id;

try {
    id = Integer.parseInt(sc.nextLine());

    if (id <= 0) {
        System.out.println("ID must be greater than zero!");
        return;
    }

} catch (NumberFormatException e) {
    System.out.println("Invalid ID! Please enter a number.");
    return;
}

    String query = "DELETE FROM expenses WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Expense ID not found!");
        }

    } catch (SQLException | IllegalArgumentException e) {

        System.out.println("Error: " + e.getMessage());

    }
}

public static void calculateTotalExpenses() {

    String query = "SELECT COALESCE(SUM(amount), 0) AS total FROM expenses";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {

            double total = rs.getDouble("total");

            System.out.println("\n===== TOTAL EXPENSES =====");
            System.out.println("Total Expenses: Rs. " + total);
        }

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }
}
 

public static void categoryWiseExpenses() {

    String query = "SELECT category, SUM(amount) AS total " +
                   "FROM expenses GROUP BY category";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("\n===== CATEGORY-WISE EXPENSE REPORT =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            String category = rs.getString("category");
            double total = rs.getDouble("total");

            System.out.println("Category: " + category);
            System.out.println("Total: Rs. " + total);
            System.out.println("-------------------------");
        }

        if (!found) {
            System.out.println("No expenses found!");
        }

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }
}

   
public static void monthlyExpenseReport() {

    String query = "SELECT MONTH(expense_date) AS month, " +
                   "YEAR(expense_date) AS year, " +
                   "SUM(amount) AS total " +
                   "FROM expenses " +
                   "GROUP BY YEAR(expense_date), MONTH(expense_date) " +
                   "ORDER BY YEAR(expense_date), MONTH(expense_date)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("\n===== MONTHLY EXPENSE REPORT =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            int month = rs.getInt("month");
            int year = rs.getInt("year");
            double total = rs.getDouble("total");

            String monthName = java.time.Month.of(month).name();

            System.out.println("\nMonth: " + monthName + " " + year);
            System.out.println("Total Expenses: Rs. " + total);
            System.out.println("-------------------------");
        }

        if (!found) {
            System.out.println("No expenses found!");
        }

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }
}


public static void searchExpenseById(Scanner sc) {

    System.out.print("Enter Expense ID: ");
    int id;

try {
    id = Integer.parseInt(sc.nextLine());

    if (id <= 0) {
        System.out.println("ID must be greater than zero!");
        return;
    }

} catch (NumberFormatException e) {
    System.out.println("Invalid ID! Please enter a number.");
    return;
}
    String query = "SELECT * FROM expenses WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("\n===== EXPENSE DETAILS =====");

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Amount: " + rs.getDouble("amount"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Date: " + rs.getDate("expense_date"));

            } else {
                System.out.println("Expense not found!");
            }
        }

    } catch (SQLException | NumberFormatException e) {

        System.out.println("Error: " + e.getMessage());

    }
}


}

