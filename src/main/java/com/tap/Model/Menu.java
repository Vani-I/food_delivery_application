package com.tap.Model;

public class Menu {


private int menuId;
private String menuName;
private String aboutDish;
private double menuPrice;
private int restaurantId;
private String image;
private double rating;
private int ratingCount;
private double originalPrice;
private boolean isAvailable;

public Menu() {
}

// FULL CONSTRUCTOR
public Menu(int menuId, String menuName, String aboutDish,
            double menuPrice, int restaurantId,
            String image, double rating,
            int ratingCount, double originalPrice,
            boolean isAvailable) {

    this.menuId = menuId;
    this.menuName = menuName;
    this.aboutDish = aboutDish;
    this.menuPrice = menuPrice;
    this.restaurantId = restaurantId;
    this.image = image;
    this.rating = rating;
    this.ratingCount = ratingCount;
    this.originalPrice = originalPrice;
    this.isAvailable = isAvailable;
}

// WITHOUT ID (FOR INSERT)
public Menu(String menuName, String aboutDish,
            double menuPrice, int restaurantId,
            String image, double rating,
            int ratingCount, double originalPrice,
            boolean isAvailable) {

    this.menuName = menuName;
    this.aboutDish = aboutDish;
    this.menuPrice = menuPrice;
    this.restaurantId = restaurantId;
    this.image = image;
    this.rating = rating;
    this.ratingCount = ratingCount;
    this.originalPrice = originalPrice;
    this.isAvailable = isAvailable;
}

// Getters
public int getMenuId() { return menuId; }
public String getMenuName() { return menuName; }
public String getAboutDish() { return aboutDish; }
public double getMenuPrice() { return menuPrice; }
public int getRestaurantId() { return restaurantId; }
public String getImage() { return image; }
public double getRating() { return rating; }
public int getRatingCount() { return ratingCount; }
public double getOriginalPrice() { return originalPrice; }
public boolean isAvailable() { return isAvailable; }

// Setters
public void setMenuId(int menuId) { this.menuId = menuId; }
public void setMenuName(String menuName) { this.menuName = menuName; }
public void setAboutDish(String aboutDish) { this.aboutDish = aboutDish; }
public void setMenuPrice(double menuPrice) { this.menuPrice = menuPrice; }
public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }
public void setImage(String image) { this.image = image; }
public void setRating(double rating) { this.rating = rating; }
public void setRatingCount(int ratingCount) { this.ratingCount = ratingCount; }
public void setOriginalPrice(double originalPrice) { this.originalPrice = originalPrice; }
public void setAvailable(boolean isAvailable) { this.isAvailable = isAvailable; }

@Override
public String toString() {
    return "Menu{" +
            "menuId=" + menuId +
            ", menuName='" + menuName + '\'' +
            ", aboutDish='" + aboutDish + '\'' +
            ", menuPrice=" + menuPrice +
            ", restaurantId=" + restaurantId +
            ", image='" + image + '\'' +
            ", rating=" + rating +
            ", ratingCount=" + ratingCount +
            ", originalPrice=" + originalPrice +
            ", isAvailable=" + isAvailable +
            '}';
}


}
