package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/food_delivery_application";

    private static final String USERNAME = "root";
    private static final String PASSWORD = "vani123";

    public static Connection getConnection() {

    	try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully");
            Connection con = DriverManager.getConnection(
            		
                "jdbc:mysql://localhost:3306/food_delivery_application",
                "root",
                "vani123"
            );
            System.out.println("Connection Success");
            return con;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}