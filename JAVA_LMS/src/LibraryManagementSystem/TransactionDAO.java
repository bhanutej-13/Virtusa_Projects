package LibraryManagementSystem;

import java.sql.*;
import java.time.LocalDate;

public class TransactionDAO {

    public void createTransaction(int bookId, int userId) throws SQLException {
        String sql = "insert into transactions (book_id, user_id, issue_date, due_date) values (?, ?, ?, ?)";

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(14);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            ps.setDate(3, Date.valueOf(issueDate));
            ps.setDate(4, Date.valueOf(dueDate));

            ps.executeUpdate();
        }
    }

    public LocalDate getDueDate(int bookId) throws SQLException {
        String sql = "select due_date from transactions where book_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDate("due_date").toLocalDate();
            }
        }

        return null;
    }

    public void deleteTransaction(int bookId) throws SQLException {
        String sql = "delete from transactions where book_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.executeUpdate();
        }
    }
}