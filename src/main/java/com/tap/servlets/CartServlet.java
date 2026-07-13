package com.tap.servlets;

import java.io.IOException;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.CartItem;
import com.tap.Model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cartServlet")
public class CartServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    HttpSession session = req.getSession();

	    Cart cart = (Cart) session.getAttribute("cart");
	    Integer restaurantId =
	            (Integer) session.getAttribute("restaurantId");

	    String action = req.getParameter("action");

	    if ("add".equals(action)) {

	        int newRestaurantId =
	                Integer.parseInt(req.getParameter("restaurantId"));

	        if (cart == null ||
	                restaurantId == null ||
	                !restaurantId.equals(newRestaurantId)) {

	            cart = new Cart();

	            session.setAttribute("cart", cart);
	            session.setAttribute("restaurantId", newRestaurantId);
	        }

	        addItemToCart(req, cart);
	    }
	    else if ("update".equals(action)) {

	        updateItemToCart(req, cart);
	    }
	    else if ("delete".equals(action)) {

	        deleteItemFromCart(req, cart);
	    }

	    resp.sendRedirect("cart.jsp");
	}

	 private void deleteItemFromCart(HttpServletRequest req, Cart cart) {
		  
		 int menuId = Integer.parseInt(req.getParameter("menuId"));

		    System.out.println("Deleting Menu ID = " + menuId);

		    cart.deleteItem(menuId);

		    System.out.println("Cart Size = " + cart.getItems().size());
	}

	 private void updateItemToCart(HttpServletRequest req, Cart cart) {
		
		 int menuId = Integer.parseInt(req.getParameter("menuId"));
		 int quantity = Integer.parseInt(req.getParameter("quantity"));

		 cart.updateItem(menuId, quantity);
	}

	 private void addItemToCart(HttpServletRequest req, Cart cart) {
		
		 int menuId = Integer.parseInt(req.getParameter("menuId"));
		 int quantity = Integer.parseInt(req.getParameter("quantity"));

		    MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		    Menu menu = menuDAOImpl.getMenu(menuId);

		    CartItem cartItem = new CartItem(
		        menu.getMenuId(),
		        menu.getRestaurantId(),
		        menu.getMenuName(),
		        menu.getMenuPrice(),
		        quantity);

		    cart.addItem(cartItem);
	 }
}
