package com.tap.servlets;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.Order;
import com.tap.Model.OrderItem;
import com.tap.Model.User;
import com.tap.Model.CartItem;
import com.tap.DAOImpl.OrderItemDAOImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("loggedInUser");

        int restaurantId =(int)session.getAttribute("restaurantId");
        
        double finalAmount = (Double)session.getAttribute("finalAmount");
        
        Cart cart=(Cart)session.getAttribute("cart");
        String paymentMode = req.getParameter("paymentMode");
        if (user == null) {
        	resp.sendRedirect("login.html?action=checkout");
        	return;
        }
        
        if(user != null && cart!=null & !cart.getItems().isEmpty()) {
        Order order = new Order();
        
        order.setUserId(user.getUserId());
        order.setRestaurantId(restaurantId);
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        order.setPaymentMode(paymentMode);
        order.setTotalAmount(finalAmount);
        

        OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
         
        int orderId = orderDAOImpl.addOrder(order);

        OrderItemDAOImpl orderItemDAOImpl = new OrderItemDAOImpl();

        for (CartItem items : cart.getItems().values()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(orderId);
            orderItem.setMenuId(items.getMenuId());
            orderItem.setQuantity(items.getQuantity());
            orderItem.setPrice(items.getPrice());
            orderItem.setTotalPrice(items.getTotalPrice());

            orderItemDAOImpl.addOrderItem(orderItem);
            
            
        }
        session.removeAttribute("cart");
        session.removeAttribute("restaurantId");
        session.removeAttribute("finalAmount");
        
        session.setAttribute("orderId", orderId);
        resp.sendRedirect("orderConfirmation.jsp");
    }
        
        else {
        	resp.sendRedirect("cart.jsp");
        }
    }
}
       