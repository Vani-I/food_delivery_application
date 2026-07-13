package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.Model.Restaurant;
import com.tap.utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO{
	
    private static final String INSERT_QUERY =
            "INSERT INTO restaurant(restaurantName,image,ratings,"
            + "deliveryTimings,cuisineType,discount) "
            + "VALUES(?,?,?,?,?,?)";

    private static final String SELECT_QUERY =
            "SELECT * FROM restaurant WHERE restaurantId=?";

    private static final String UPDATE_QUERY =
            "UPDATE restaurant SET restaurantName=?,image=?,ratings=?,"
            + "deliveryTimings=?,cuisineType=?,discount=? "
            + "WHERE restaurantId=?";

    private static final String DELETE_QUERY =
            "DELETE FROM restaurant WHERE restaurantId=?";

    private static final String SELECT_ALL_QUERY =
            "SELECT * FROM restaurant";

    @Override
    public void addRestaurant(Restaurant restaurant) {

        Connection connection = DBConnection.getConnection();

        try {
            PreparedStatement pstmt =connection.prepareStatement(INSERT_QUERY);

            pstmt.setString(1, restaurant.getRestaurantName());
            pstmt.setString(2, restaurant.getImage());
            pstmt.setDouble(3, restaurant.getRatings());
            pstmt.setString(4, restaurant.getDeliveryTimings());
            pstmt.setString(5, restaurant.getCuisineType());
            pstmt.setString(6, restaurant.getDiscount());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {

        Restaurant restaurant = null;
        Connection connection = DBConnection.getConnection();

        try {

            PreparedStatement pstmt =connection.prepareStatement(SELECT_QUERY);

            pstmt.setInt(1, restaurantId);

            ResultSet res = pstmt.executeQuery();

            while (res.next()) {

                int id = res.getInt("restaurantId");
                String restaurantName=res.getString("restaurantName");
                String image = res.getString("image");
                double ratings = res.getDouble("ratings");
                String deliveryTimings =res.getString("deliveryTimings");
                String cuisineType =res.getString("cuisineType");
                String discount =res.getString("discount");
               
                restaurant = new Restaurant(id,restaurantName,image,ratings,deliveryTimings,cuisineType,discount);
              
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return restaurant;
    }

    @Override
    public void updateRestaurant(Restaurant restaurant) {

        Connection connection = DBConnection.getConnection();

        try {

            PreparedStatement pstmt =connection.prepareStatement(UPDATE_QUERY);

            pstmt.setString(1, restaurant.getRestaurantName());
            pstmt.setString(2, restaurant.getImage());
            pstmt.setDouble(3, restaurant.getRatings());
            pstmt.setString(4, restaurant.getDeliveryTimings());
            pstmt.setString(5, restaurant.getCuisineType());
            pstmt.setString(6, restaurant.getDiscount());
            pstmt.setInt(7, restaurant.getRestaurantId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int restaurantId) {

        Connection connection = DBConnection.getConnection();

        try {

            PreparedStatement pstmt =connection.prepareStatement(DELETE_QUERY);
            pstmt.setInt(1, restaurantId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> list =new ArrayList<Restaurant>();
        Connection connection = DBConnection.getConnection();

        if(connection == null) {
            System.out.println("Database connection is null");
            return list;
        }
        try {

            Statement stmt = connection.createStatement();

            ResultSet res =stmt.executeQuery(SELECT_ALL_QUERY);

            while (res.next()) {

                int id = res.getInt("restaurantId");
                String restaurantName =res.getString("restaurantName");
                String image = res.getString("image");
                double ratings = res.getDouble("ratings");
                String deliveryTimings = res.getString("deliveryTimings");
                String cuisineType =res.getString("cuisineType");
                String discount =res.getString("discount");

                Restaurant restaurant =new Restaurant(id,restaurantName,image, ratings,deliveryTimings,cuisineType,discount);
                list.add(restaurant);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

}

