package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.Model.Order;
import com.tap.utility.DBConnection;

public class OrderDAOImpl {

    private static final String INSERT_ORDER =
            "INSERT INTO orders(user_id, restaurant_id, order_date, payment_mode, status, total_amount) VALUES(?,?,?,?,?,?)";

    public int addOrder(Order order) {

        int orderId = 0;

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Inside addOrder()");
            
            PreparedStatement ps = con.prepareStatement(
                    INSERT_ORDER,
                    Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, order.getOrderDate());
            ps.setString(4, order.getPaymentMode());
            ps.setString(5, order.getStatus());
            ps.setDouble(6, order.getTotalAmount());

            int rows = ps.executeUpdate();

            System.out.println("Rows inserted = " + rows);
            
            if (rows > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    orderId = rs.getInt(1);
                    System.out.println("Generated Order ID = " + orderId);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }
    
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> orders = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setRestaurantId(rs.getInt("restaurant_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setStatus(rs.getString("status"));
                order.setTotalAmount(rs.getDouble("total_amount"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }
    
    
}
   