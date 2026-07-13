package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.Model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/OrderItemsServlet")
public class OrderItemsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(request.getParameter("orderId"));

        OrderItemDAOImpl orderItemDAO = new OrderItemDAOImpl();

        List<OrderItem> items =
                orderItemDAO.getOrderItemsByOrderId(orderId);

        request.setAttribute("items", items);

        request.getRequestDispatcher("orderItems.jsp")
               .forward(request, response);
    }
}