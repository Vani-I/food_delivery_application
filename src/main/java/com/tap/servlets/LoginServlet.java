package com.tap.servlets;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callLoginServlet")
public class LoginServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String redirect = req.getParameter("redirect");

		HttpSession session = req.getSession();

		String redirectPage = (String) session.getAttribute("redirectPage");

	    UserDAOImpl userDAO = new UserDAOImpl();

	    User user = userDAO.getUserByEmail(email);

	    if (user != null && BCrypt.checkpw(password, user.getPassword())) {

	        // Store logged-in user
	        session.setAttribute("loggedInUser", user);
	        session.setAttribute("email", email);
	        if (redirectPage != null) {

	            session.removeAttribute("redirectPage");
	            resp.sendRedirect(redirectPage);

	        } else {

	        	if("cart".equals(redirect)){

	        	    resp.sendRedirect("cart.jsp");

	        	}else{

	        	    resp.sendRedirect("index.jsp");

	        	}

	        }

	    } else {

	        resp.sendRedirect("login.html");
	    }
	}
}