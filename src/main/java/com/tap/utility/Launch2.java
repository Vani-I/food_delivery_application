package com.tap.utility;

import java.util.Scanner;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

public class Launch2 {


public static void main(String[] args) {

    Scanner s = new Scanner(System.in);

    System.out.println("Menu Name:");
    String menuName = s.nextLine();

    System.out.println("About Dish:");
    String aboutDish = s.nextLine();

    System.out.println("Menu Price:");
    double menuPrice = s.nextDouble();

    System.out.println("Restaurant ID:");
    int restaurantId = s.nextInt();

    s.nextLine();

    System.out.println("Image URL:");
    String image = s.nextLine();

    System.out.println("Rating:");
    double rating = s.nextDouble();

    System.out.println("Rating Count:");
    int ratingCount = s.nextInt();

    System.out.println("Original Price:");
    double originalPrice = s.nextDouble();

    System.out.println("Is Available (true/false):");
    boolean isAvailable = s.nextBoolean();

    // ✅ FULL OBJECT
    Menu menu = new Menu(
            menuName,
            aboutDish,
            menuPrice,
            restaurantId,
            image,
            rating,
            ratingCount,
            originalPrice,
            isAvailable
    );

    MenuDAOImpl menuDAO = new MenuDAOImpl();
    menuDAO.addMenu(menu);

    System.out.println("Menu Added Successfully:");
    System.out.println(menu);

    s.close();
}


}
