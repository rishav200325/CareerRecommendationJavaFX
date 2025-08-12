
package com.careeradvisor.dao;
import com.careeradvisor.Database;
import com.careeradvisor.model.User;
import java.sql.*;
public class UserDao {
    public User authenticate(String username, String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, username); ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new User(rs.getInt("id"), rs.getString("username"), rs.getString("role"));
        }
        return null;
    }
}
