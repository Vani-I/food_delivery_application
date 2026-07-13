package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.Model.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDAOImpl {

    private static final String INSERT_ORDER_ITEM =
        "INSERT INTO orderitem(order_id, menu_id, quantity, price, total_price) VALUES(?,?,?,?,?)";

    private static final String GET_ORDER_ITEMS =
        "SELECT m.menuName, m.image, oi.order_id, oi.menu_id, oi.quantity, oi.price, oi.total_price " +
        "FROM orderitem oi " +
        "JOIN menu m ON oi.menu_id = m.menuId " +
        "WHERE oi.order_id = ?";

    // Insert Order Item
    public void addOrderItem(OrderItem orderItem) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(INSERT_ORDER_ITEM);

            ps.setInt(1, orderItem.getOrderId());
            ps.setInt(2, orderItem.getMenuId());
            ps.setInt(3, orderItem.getQuantity());
            ps.setDouble(4, orderItem.getPrice());
            ps.setDouble(5, orderItem.getTotalPrice());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get Order Items by Order Id
    public List<OrderItem> getOrderItemsByOrderId(int orderId) {

        List<OrderItem> items = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(GET_ORDER_ITEMS);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderId(rs.getInt("order_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setItemName(rs.getString("menuName"));
                item.setImagePath(rs.getString("image"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));
                item.setTotalPrice(rs.getDouble("total_price"));

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }
}