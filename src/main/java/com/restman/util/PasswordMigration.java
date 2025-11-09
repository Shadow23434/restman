package com.restman.util;

import com.restman.db.DBConnection;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;

public class PasswordMigration {
    public static void main(String[] args) {
        String selectSql = "SELECT id, password FROM members";
        String updateSql = "UPDATE members SET password = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement selectPs = conn.prepareStatement(selectSql);
             ResultSet rs = selectPs.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String password = rs.getString("password");
                // Nếu password chưa phải BCrypt hash (ví dụ: không bắt đầu bằng $2a$)
                if (password != null && !password.startsWith("$2a$") && !password.startsWith("$2b$") && !password.startsWith("$2y$")) {
                    String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
                    try (PreparedStatement updatePs = conn.prepareStatement(updateSql)) {
                        updatePs.setString(1, hashed);
                        updatePs.setInt(2, id);
                        updatePs.executeUpdate();
                        System.out.println("Updated password for user id: " + id);
                    }
                }
            }
            System.out.println("Password migration completed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

