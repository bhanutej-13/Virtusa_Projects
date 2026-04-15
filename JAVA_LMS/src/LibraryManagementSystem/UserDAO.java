package LibraryManagementSystem;

import java.sql.*;

public class UserDAO {

    public void addUser(User user) throws SQLException {
        String sql = "insert into users (user_id, user_name) values (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, user.getUserId());
            ps.setString(2, user.getUserName());

            ps.executeUpdate();
        }
    }

    public User getUserById(int userId) throws SQLException {
        String sql = "select * from users where user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("user_id"),
                        rs.getString("user_name")
                );
            }
        }

        return null;
    }
}