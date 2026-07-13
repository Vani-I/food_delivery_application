package com.tap.servlets;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.CartItem;
import com.tap.Model.Order;
import com.tap.Model.OrderItem;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
                          throws ServletException, IOException {

    	System.out.println("PlaceOrderServlet Called");
    	
        HttpSession session=req.getSession();

        Cart cart=(Cart)session.getAttribute("cart");

        System.out.println("Cart = " + cart);

        if (cart != null) {
            System.out.println("Cart Size = " + cart.getItems().size());
        }
        
        Integer restaurantId=
        (Integer)session.getAttribute("restaurantId");

        User user=
        (User)session.getAttribute("loggedInUser");

        System.out.println(user);
        
        if (user == null) {

            session.setAttribute("redirectPage", "cart.jsp");

            resp.sendRedirect("login.html");
            return;
        }
        String paymentMode=
        req.getParameter("paymentMode");

        String status="Pending";

        Timestamp orderDate=
        new Timestamp(System.currentTimeMillis());

        double totalAmount=0;

        for(CartItem item:cart.getItems().values()) {
            totalAmount+=item.getTotalPrice();
        }

        Order order=new Order();

        if (user == null) {

            session.setAttribute("redirectPage", "cart.jsp");

            resp.sendRedirect("login.html");
            return;
        }
        order.setUserId(user.getUserId());
        order.setRestaurantId(restaurantId);
        order.setOrderDate(orderDate);
        order.setPaymentMode(paymentMode);
        order.setStatus(status);
        order.setTotalAmount(totalAmount);

        System.out.println(order.getUserId());
        System.out.println(order.getRestaurantId());
        System.out.println(order.getPaymentMode());
        System.out.println(order.getStatus());
        System.out.println(order.getTotalAmount());
        
        OrderDAOImpl orderDAO=
        new OrderDAOImpl();

        int orderId=
        orderDAO.addOrder(order);

        session.setAttribute("orderId", orderId);
        
        OrderItemDAOImpl orderItemDAO=
        new OrderItemDAOImpl();

        for(CartItem item:cart.getItems().values()) {

            OrderItem orderItem=
            new OrderItem();

            orderItem.setOrderId(orderId);
            orderItem.setMenuId(item.getMenuId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getPrice());
            orderItem.setTotalPrice(item.getTotalPrice());

            orderItemDAO.addOrderItem(orderItem);
        }

        session.removeAttribute("cart");

        resp.sendRedirect("orderConfirmation.jsp");
    }
}
