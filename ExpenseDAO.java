import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    public void addExpense(Expense expense) {
        String sql = "INSERT INTO expenses(title, amount, category, expense_date) VALUES(?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, expense.getTitle());
            pstmt.setDouble(2, expense.getAmount());
            pstmt.setString(3, expense.getCategory());
            pstmt.setDate(4, Date.valueOf(expense.getExpenseDate()));
            pstmt.executeUpdate();
            System.out.println("Expense added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding expense: " + e.getMessage());
        }
    }

    public List<Expense> viewExpenses() {
        List<Expense> list = new ArrayList<>();
        String sql = "SELECT * FROM expenses";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Expense exp = new Expense(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getDouble("amount"),
                    rs.getString("category"),
                    rs.getDate("expense_date").toString()
                );
                list.add(exp);
            }
        } catch (Exception e) {
            System.out.println("Error viewing expenses: " + e.getMessage());
        }
        return list;
    }

    public void updateExpense(Expense expense) {
        String sql = "UPDATE expenses SET title=?, amount=?, category=?, expense_date=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, expense.getTitle());
            pstmt.setDouble(2, expense.getAmount());
            pstmt.setString(3, expense.getCategory());
            pstmt.setDate(4, Date.valueOf(expense.getExpenseDate()));
            pstmt.setInt(5, expense.getId());
            int affected = pstmt.executeUpdate();
            if(affected > 0) {
                System.out.println("Expense updated successfully!");
            } else {
                System.out.println("Expense with ID " + expense.getId() + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Error updating expense: " + e.getMessage());
        }
    }

    public void deleteExpense(int id) {
        String sql = "DELETE FROM expenses WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int affected = pstmt.executeUpdate();
            if(affected > 0) {
                System.out.println("Expense deleted successfully!");
            } else {
                System.out.println("Expense with ID " + id + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Error deleting expense: " + e.getMessage());
        }
    }
}
