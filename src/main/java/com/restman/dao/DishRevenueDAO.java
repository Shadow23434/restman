package com.restman.dao;

import com.restman.model.DishRevenue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DishRevenueDAO extends DAO {
    public List<DishRevenue> getRevenue(Date startDate, Date endDate, int offset, int limit) throws SQLException {
        String sql = "SELECT d.id, d.name, d.imageUrl, SUM(od.quantity) AS totalQuantity, "
                + "SUM(od.quantity * d.price) AS totalRevenue "
                + "FROM orderdetails od "
                + "JOIN dishes d ON od.dishId = d.id "
                + "JOIN orders o ON od.orderId = o.id "
                + "JOIN invoices i ON o.id = i.orderId "
                + "WHERE i.invoiceDate BETWEEN ? AND ? "
                + "AND o.status = 'completed' "
                + "GROUP BY d.id, d.name, d.imageUrl "
                + "ORDER BY totalRevenue DESC "
                + "LIMIT ? OFFSET ?";
        List<DishRevenue> list = new ArrayList<>();
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(startDate.getTime()));
            ps.setDate(2, new java.sql.Date(endDate.getTime()));
            ps.setInt(3, limit);
            ps.setInt(4, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DishRevenue dr = new DishRevenue();
                    dr.setId(rs.getInt("id"));
                    dr.setName(rs.getString("name"));
                    dr.setImageUrl(rs.getString("imageUrl"));
                    dr.setTotalQuantity(rs.getInt("totalQuantity"));
                    dr.setTotalRevenue(rs.getFloat("totalRevenue"));
                    list.add(dr);
                }
            }
        }
        return list;
    }

    public int getRevenueCount(Date startDate, Date endDate) throws SQLException {
        String sql = "SELECT COUNT(*) AS cnt FROM ("
                + "SELECT d.id "
                + "FROM orderdetails od "
                + "JOIN dishes d ON od.dishId = d.id "
                + "JOIN orders o ON od.orderId = o.id "
                + "JOIN invoices i ON o.id = i.orderId "
                + "WHERE i.invoiceDate BETWEEN ? AND ? "
                + "AND o.status = 'completed' "
                + "GROUP BY d.id, d.name, d.imageUrl"
                + ") AS sub";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(startDate.getTime()));
            ps.setDate(2, new java.sql.Date(endDate.getTime()));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("cnt");
                }
            }
        }
        return 0;
    }
}
