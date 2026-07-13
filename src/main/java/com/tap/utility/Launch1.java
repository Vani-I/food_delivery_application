
package com.tap.utility;
import java.util.Scanner;

import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.Model.Restaurant;

public class Launch1 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        // Add Restaurant

//        System.out.println("Restaurant Name");
//        String restaurantName = s.nextLine();
//
//        System.out.println("Ratings");
//        double ratings = s.nextDouble();
//        s.nextLine();
//
//        System.out.println("Delivery Timings");
//        String deliveryTimings = s.nextLine();
//
//        System.out.println("Cuisine Type");
//        String cuisineType = s.nextLine();
//
//        System.out.println("Discount");
//        String discount = s.nextLine();
//
//        byte[] image = null;
//
//        Restaurant restaurant = new Restaurant(restaurantName,image,ratings, deliveryTimings, cuisineType,discount);
//       
//
//        RestaurantDAOImpl restaurantDAO =new RestaurantDAOImpl();
//        restaurantDAO.addRestaurant(restaurant);
//        System.out.println("Restaurant Added");


        // Get Restaurant

//        RestaurantDAOImpl restaurantDAO =new RestaurantDAOImpl();
//
//        Restaurant restaurant =restaurantDAO.getRestaurant(1);
//        System.out.println(restaurant);


        // Update Restaurant

//        RestaurantDAOImpl restaurantDAO =new RestaurantDAOImpl();
//
//        Restaurant restaurant =restaurantDAO.getRestaurant(1);
//
//        restaurant.setDiscount("50% OFF");
//
//        restaurantDAO.updateRestaurant(restaurant);
//
//        System.out.println("Restaurant Updated");


        // Delete Restaurant

        RestaurantDAOImpl restaurantDAO = new RestaurantDAOImpl();

        restaurantDAO.deleteRestaurant(3);

        System.out.println("Restaurant Deleted");


        // Get All Restaurants

//        RestaurantDAOImpl restaurantDAO =
//                new RestaurantDAOImpl();
//
//        List<Restaurant> allRestaurants =
//                restaurantDAO.getAllRestaurants();
//
//        for (Restaurant restaurant : allRestaurants) {
//
//            System.out.println(restaurant);
//        }

        s.close();
    }
}
