package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {


@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    String restaurantIDStr = req.getParameter("restaurantID");

    if (restaurantIDStr == null || restaurantIDStr.trim().isEmpty()) {
        resp.getWriter().println("Error: restaurantID parameter is missing.");
        return;
    }

    try {
        int restaurantID = Integer.parseInt(restaurantIDStr);

        System.out.println("Received restaurantID = " + restaurantID);

        MenuDAOImpl menuDAO = new MenuDAOImpl();

        // ✅ FIX: fetch only menus for this restaurant
        List<Menu> menus = menuDAO.getMenusByRestaurant(restaurantID);

        System.out.println("Menu Count = " + menus.size());

        req.setAttribute("allMenus", menus);
        req.setAttribute("restaurantID", restaurantID);

        RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
        rd.forward(req, resp);

    } catch (NumberFormatException e) {
        resp.getWriter().println("Error: Invalid restaurantID.");
    }
}


}
