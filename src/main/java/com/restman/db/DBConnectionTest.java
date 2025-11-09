package com.restman.db;

import java.sql.Connection;

public class DBConnectionTest {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Kết nối MySQL thành công!");
            } else {
                System.out.println("Không thể kết nối MySQL.");
            }
        } catch (Exception e) {
            System.err.println("Lỗi kết nối MySQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

