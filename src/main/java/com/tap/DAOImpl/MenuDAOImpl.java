package com.tap.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.Model.Menu;
import com.tap.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {


private static final String INSERT_QUERY =
    "INSERT INTO menu(menuName, aboutDish, menuPrice, restaurantId, image, rating, ratingCount, originalPrice, isAvailable) "
  + "VALUES(?,?,?,?,?,?,?,?,?)";

private static final String SELECT_QUERY =
    "SELECT * FROM menu WHERE menuId=?";

private static final String UPDATE_QUERY =
    "UPDATE menu SET menuName=?, aboutDish=?, menuPrice=?, restaurantId=?, image=?, rating=?, ratingCount=?, originalPrice=?, isAvailable=? "
  + "WHERE menuId=?";

private static final String DELETE_QUERY =
    "DELETE FROM menu WHERE menuId=?";

private static final String SELECT_BY_RESTAURANT =
    "SELECT * FROM menu WHERE restaurantId=?";

@Override
public void addMenu(Menu menu) {

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(INSERT_QUERY)) {

        pstmt.setString(1, menu.getMenuName());
        pstmt.setString(2, menu.getAboutDish());
        pstmt.setDouble(3, menu.getMenuPrice());
        pstmt.setInt(4, menu.getRestaurantId());
        pstmt.setString(5, menu.getImage());
        pstmt.setDouble(6, menu.getRating());
        pstmt.setInt(7, menu.getRatingCount());
        pstmt.setDouble(8, menu.getOriginalPrice());
        pstmt.setBoolean(9, menu.isAvailable());

        pstmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

@Override
public Menu getMenu(int menuId) {

    Menu menu = null;

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(SELECT_QUERY)) {

        pstmt.setInt(1, menuId);

        ResultSet res = pstmt.executeQuery();

        if (res.next()) {

            menu = new Menu(
                res.getInt("menuId"),
                res.getString("menuName"),
                res.getString("aboutDish"),
                res.getDouble("menuPrice"),
                res.getInt("restaurantId"),
                res.getString("image"),
                res.getDouble("rating"),
                res.getInt("ratingCount"),
                res.getDouble("originalPrice"),
                res.getBoolean("isAvailable")
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return menu;
}

@Override
public List<Menu> getAllMenus() {

    List<Menu> list = new ArrayList<>();

    try (Connection connection = DBConnection.getConnection();
         Statement stmt = connection.createStatement();
         ResultSet res = stmt.executeQuery("SELECT * FROM menu")) {

        while (res.next()) {

            list.add(new Menu(
                res.getInt("menuId"),
                res.getString("menuName"),
                res.getString("aboutDish"),
                res.getDouble("menuPrice"),
                res.getInt("restaurantId"),
                res.getString("image"),
                res.getDouble("rating"),
                res.getInt("ratingCount"),
                res.getDouble("originalPrice"),
                res.getBoolean("isAvailable")
            ));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}

@Override
public List<Menu> getMenusByRestaurant(int restaurantId) {

    List<Menu> list = new ArrayList<>();

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(SELECT_BY_RESTAURANT)) {

        pstmt.setInt(1, restaurantId);

        ResultSet res = pstmt.executeQuery();

        while (res.next()) {

            list.add(new Menu(
                res.getInt("menuId"),
                res.getString("menuName"),
                res.getString("aboutDish"),
                res.getDouble("menuPrice"),
                res.getInt("restaurantId"),
                res.getString("image"),
                res.getDouble("rating"),
                res.getInt("ratingCount"),
                res.getDouble("originalPrice"),
                res.getBoolean("isAvailable")
            ));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}

@Override
public void updateMenu(Menu menu) {

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(UPDATE_QUERY)) {

        pstmt.setString(1, menu.getMenuName());
        pstmt.setString(2, menu.getAboutDish());
        pstmt.setDouble(3, menu.getMenuPrice());
        pstmt.setInt(4, menu.getRestaurantId());
        pstmt.setString(5, menu.getImage());
        pstmt.setDouble(6, menu.getRating());
        pstmt.setInt(7, menu.getRatingCount());
        pstmt.setDouble(8, menu.getOriginalPrice());
        pstmt.setBoolean(9, menu.isAvailable());
        pstmt.setInt(10, menu.getMenuId());

        pstmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

@Override
public void deleteMenu(int menuId) {

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(DELETE_QUERY)) {

        pstmt.setInt(1, menuId);
        pstmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


}
