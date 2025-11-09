package com.restman.dao;

import com.restman.model.Dish;
import com.restman.model.DishRevenue;
import com.restman.model.Invoice;
import com.restman.model.OrderDetail;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DishDAO extends DAO {
    public List<Dish> search(String keyword, int offset, int limit) throws SQLException {
        String sql = "SELECT id, name, description, price, imageUrl, status FROM dishes WHERE name LIKE ? LIMIT ? OFFSET ?";
        List<Dish> list = new ArrayList<>();
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setInt(2, limit);
            ps.setInt(3, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Dish d = new Dish();
                    d.setId(rs.getInt("id"));
                    d.setName(rs.getString("name"));
                    d.setDescription(rs.getString("description"));
                    d.setPrice(rs.getFloat("price"));
                    d.setImageUrl(rs.getString("imageUrl"));
                    d.setStatus(rs.getString("status"));
                    list.add(d);
                }
            }
        }
        return list;
    }

    public int count(String keyword) throws SQLException {
        String sql = "SELECT COUNT(*) FROM dishes WHERE name LIKE ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public Dish getById(int id) {
        String sql = "SELECT id, name, description, price, imageUrl, status FROM dishes WHERE id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Dish d = new Dish();
                    d.setId(rs.getInt("id"));
                    d.setName(rs.getString("name"));
                    d.setDescription(rs.getString("description"));
                    d.setPrice(rs.getFloat("price"));
                    d.setImageUrl(rs.getString("imageUrl"));
                    d.setStatus(rs.getString("status"));
                    return d;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
