package com.tap.utility;
import java.util.List;
import java.util.Scanner;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

public class Launch {

	public static void main(String[] args) {
//		     Scanner s=new Scanner(System.in);
//             System.out.println("Username");
//             String userName=s.next();
//             System.out.println("pass");
//             String password=s.next();
//             System.out.println("email");
//             String email=s.next();
//             System.out.println("address");
//             String address=s.next();
//             System.out.println("role");
//             String role=s.next();
//             
//             User u =new User(userName,password,email,address,role);
//             
		     
		     //add user
//             UserDAOImpl userDAO=new UserDAOImpl();
//             userDAO.addUser(u);
//             System.out.println(u);
//             
             // get user
//             UserDAOImpl userDAO=new UserDAOImpl();
//             User u=userDAO.getUser(2);
//             System.out.println(u);
             
             
             // updating
//             UserDAOImpl userDAO=new UserDAOImpl();
//             User u=userDAO.getUser(2);
//             u.setAddress("Dharmapuri");
//             userDAO.updateUser(u);
//             System.out.println("User Updated");
             
		     
		     //delete
//		     UserDAOImpl userDAO=new UserDAOImpl();
//		     userDAO.deleteUser(1);
//		     System.out.println("User Deleted");
		     
		     //get All User
		     
		     UserDAOImpl userDAO=new UserDAOImpl();
		     List<User> allUser=userDAO.getAllUsers();
		     for(User user:allUser) {
		    	 System.out.println(user);
		     }
             
             
	}

}

