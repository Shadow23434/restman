package com.restman.dao;

import com.restman.model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InvoiceDAO extends DAO{
    public Invoice getByOrderId(int orderId) throws SQLException {
        String sql = "SELECT i.id, i.invoiceDate, i.discount, i.tax, i.totalPrice, " +
                "ss.id AS salesStaffId, m_s.fullName AS salesStaffName, " +
                "c.id AS customerId, m_c.fullName AS customerName, " +
                "od.id AS orderDetailId, od.quantity, d.id AS dishId, d.name AS dishName, d.price AS dishPrice, " +
                "co.id AS comboId, co.comboName, co.price AS comboPrice " +
                "FROM invoices i " +
                "JOIN orders o ON i.orderId = o.id " +
                "JOIN customers c ON o.customerId = c.id " +
                "JOIN members m_c ON c.id = m_c.id " +
                "JOIN staffs ss ON i.staffId = ss.id " +
                "JOIN members m_s ON ss.id = m_s.id " +
                "LEFT JOIN orderdetails od ON o.id = od.orderId " +
                "LEFT JOIN dishes d ON od.dishId = d.id " +
                "LEFT JOIN combos co ON od.comboId = co.id " +
                "WHERE o.id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                Invoice invoice = null;
                SalesStaff salesStaff = null;
                Customer customer = null;
                List<OrderDetail> orderDetails = new ArrayList<>();
                boolean first = true;
                while (rs.next()) {
                    if (first) {
                        invoice = new Invoice();
                        invoice.setId(rs.getInt("id"));
                        invoice.setInvoiceDate(rs.getDate("invoiceDate"));
                        invoice.setDiscount(rs.getFloat("discount"));
                        invoice.setTax(rs.getFloat("tax"));
                        invoice.setTotalPrice(rs.getFloat("totalPrice"));
                        // SalesStaff
                        salesStaff = new SalesStaff();
                        salesStaff.setId(rs.getInt("salesStaffId"));
                        salesStaff.setFullName(rs.getString("salesStaffName"));
                        invoice.setSalesStaff(salesStaff);
                        // Customer
                        customer = new Customer();
                        customer.setId(rs.getInt("customerId"));
                        customer.setFullName(rs.getString("customerName"));
                        invoice.setCustomer(customer);
                        first = false;
                    }
                    // OrderDetail
                    int orderDetailId = rs.getInt("orderDetailId");
                    if (!rs.wasNull()) {
                        OrderDetail od = new OrderDetail();
                        od.setId(orderDetailId);
                        od.setQuantity(rs.getInt("quantity"));
                        // Dish
                        int dishId = rs.getInt("dishId");
                        if (!rs.wasNull() && dishId > 0) {
                            Dish dish = new Dish();
                            dish.setId(dishId);
                            dish.setName(rs.getString("dishName"));
                            dish.setPrice(rs.getFloat("dishPrice"));
                            od.setDish(dish);
                        }
                        // Combo
                        int comboId = rs.getInt("comboId");
                        if (!rs.wasNull() && comboId > 0) {
                            Combo combo = new Combo();
                            combo.setId(comboId);
                            combo.setComboName(rs.getString("comboName"));
                            combo.setPrice(rs.getFloat("comboPrice"));
                            od.setCombo(combo);
                        }
                        orderDetails.add(od);
                    }
                }
                assert invoice != null;
                invoice.setOrderDetails(orderDetails);
                return invoice;
            }
        }
    }
}
