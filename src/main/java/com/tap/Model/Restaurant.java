package com.tap.Model;

public class Restaurant {

	    private int restaurantId;
	    private String restaurantName;
	    private String image;
	    private double ratings;
	    private String deliveryTimings;
	    private String cuisineType;
	    private String discount;

	    public Restaurant() {

	    }

	    public Restaurant(int restaurantId, String restaurantName, String image,
	                      double ratings, String deliveryTimings,
	                      String cuisineType, String discount) {

	        this.restaurantId = restaurantId;
	        this.restaurantName = restaurantName;
	        this.image = image;
	        this.ratings = ratings;
	        this.deliveryTimings = deliveryTimings;
	        this.cuisineType = cuisineType;
	        this.discount = discount;
	    }

	    public Restaurant(String restaurantName, String image,
	                      double ratings, String deliveryTimings,
	                      String cuisineType, String discount) {

	        this.restaurantName = restaurantName;
	        this.image = image;
	        this.ratings = ratings;
	        this.deliveryTimings = deliveryTimings;
	        this.cuisineType = cuisineType;
	        this.discount = discount;
	    }

	    public int getRestaurantId() {
	        return restaurantId;
	    }

	    public void setRestaurantId(int restaurantId) {
	        this.restaurantId = restaurantId;
	    }

	    public String getRestaurantName() {
	        return restaurantName;
	    }

	    public void setRestaurantName(String restaurantName) {
	        this.restaurantName = restaurantName;
	    }

	    public String getImage() {
	        return image;
	    }

	    public void setImage(String image) {
	        this.image = image;
	    }

	    public double getRatings() {
	        return ratings;
	    }

	    public void setRatings(double ratings) {
	        this.ratings = ratings;
	    }

	    public String getDeliveryTimings() {
	        return deliveryTimings;
	    }

	    public void setDeliveryTimings(String deliveryTimings) {
	        this.deliveryTimings = deliveryTimings;
	    }

	    public String getCuisineType() {
	        return cuisineType;
	    }

	    public void setCuisineType(String cuisineType) {
	        this.cuisineType = cuisineType;
	    }

	    public String getDiscount() {
	        return discount;
	    }

	    public void setDiscount(String discount) {
	        this.discount = discount;
	    }

	    @Override
	    public String toString() {
	        return "Restaurant [restaurantId=" + restaurantId +
	                ", restaurantName=" + restaurantName +
	                ", image=" + image +
	                ", ratings=" + ratings +
	                ", deliveryTimings=" + deliveryTimings +
	                ", cuisineType=" + cuisineType +
	                ", discount=" + discount +"]";
	    }
	}

