package com.restman.dao;

import com.restman.db.DBConnection;
import com.restman.model.Staff;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.mindrot.jbcrypt.BCrypt;

public class StaffDAO {
    public static Staff authenticate(String username, String password) {
        Staff staff = null;
        String sql = "SELECT m.*, s.position FROM members m JOIN staffs s ON m.id = s.id WHERE m.username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hashed = rs.getString("password");
                    String position = rs.getString("position");
                    if ("manager".equalsIgnoreCase(position) && BCrypt.checkpw(password, hashed)) {
                        staff = new Staff();
                        staff.setId(rs.getInt("id"));
                        staff.setUsername(rs.getString("username"));
                        staff.setPassword(hashed);
                        staff.setFullName(rs.getString("fullName"));
                        staff.setBirthDate(rs.getDate("birthDate"));
                        staff.setAddress(rs.getString("address"));
                        staff.setEmail(rs.getString("email"));
                        staff.setPhone(rs.getString("phone"));
                        staff.setRole(rs.getString("role"));
                        staff.setPosition(position);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return staff;
    }

    public static boolean existsByUsername(String username) {
        String sql = "SELECT id FROM members WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean register(Staff staff) {
        String sqlMembers = "INSERT INTO members (username, password, fullName, birthDate, address, email, phone, role) VALUES (?, ?, ?, NULL, NULL, ?, ?, ?)";
        String sqlStaffs = "INSERT INTO staffs (id, position) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement psMembers = null;
        PreparedStatement psStaffs = null;
        ResultSet rs = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            psMembers = conn.prepareStatement(sqlMembers, PreparedStatement.RETURN_GENERATED_KEYS);
            psMembers.setString(1, staff.getUsername());
            psMembers.setString(2, staff.getPassword());
            psMembers.setString(3, staff.getFullName());
            psMembers.setString(4, staff.getEmail());
            psMembers.setString(5, staff.getPhone());
            psMembers.setString(6, staff.getRole() != null ? staff.getRole() : "staff");
            int affectedRows = psMembers.executeUpdate();
            if (affectedRows == 0) throw new Exception("Insert members failed");
            rs = psMembers.getGeneratedKeys();
            int memberId = -1;
            if (rs.next()) memberId = rs.getInt(1);
            else throw new Exception("No generated key for members");
            psStaffs = conn.prepareStatement(sqlStaffs);
            psStaffs.setInt(1, memberId);
            psStaffs.setString(2, staff.getPosition() != null ? staff.getPosition() : "");
            psStaffs.executeUpdate();
            conn.commit();
            return true;
        } catch (Exception e) {
            if (conn != null) try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (psMembers != null) psMembers.close(); } catch (Exception e) {}
            try { if (psStaffs != null) psStaffs.close(); } catch (Exception e) {}
            try { if (conn != null) conn.setAutoCommit(true); conn.close(); } catch (Exception e) {}
        }
        return false;
    }
}
