package com.restman.dao;

import com.restman.model.Dish;
import com.restman.model.DishRevenueDetail;
import com.restman.model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DishRevenueDetailDAO extends DAO{
    public List<DishRevenueDetail> getByDishIdAndDateRange(int dishId, Date startDate, Date endDate) throws SQLException {
        String sql = "SELECT d.id as dishId, d.name, i.invoiceDate, od.quantity, d.price, (od.quantity * d.price) as totalPrice, o.id as orderId "
                + "FROM orderdetails od "
                + "JOIN dishes d ON od.dishId = d.id "
                + "JOIN orders o ON od.orderId = o.id "
                + "JOIN invoices i ON o.id = i.orderId "
                + "WHERE d.id = ? AND i.invoiceDate BETWEEN ? AND ? "
                + "ORDER BY i.invoiceDate ASC, o.id ASC";
        List<DishRevenueDetail> list = new ArrayList<>();
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, dishId);
            ps.setDate(2, new java.sql.Date(startDate.getTime()));
            ps.setDate(3, new java.sql.Date(endDate.getTime()));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DishRevenueDetail detail = new DishRevenueDetail();
                    Dish dish = new Dish();
                    dish.setId(rs.getInt("dishId"));
                    dish.setName(rs.getString("name"));
                    detail.setDish(dish);

                    detail.setDate(rs.getDate("invoiceDate"));
                    detail.setQuantity(rs.getInt("quantity"));
                    detail.setTotalPrice(rs.getDouble("totalPrice"));
                    Order order = new Order();
                    order.setId(rs.getInt("orderId"));
                    detail.setOrder(order);
                    list.add(detail);
                }
            }
        }
        return list;
    }
}
