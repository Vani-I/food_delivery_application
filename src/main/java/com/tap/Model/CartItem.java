package com.tap.Model;

public class CartItem {

	private int menuId;
	private int resaturantId;
	private String name;
	private double price;
	private int quantity;
	
	public CartItem() {
		
	}
	
	
	public CartItem(int menuId, int resaturantId, String name, double price, int quantity) {
		super();
		this.menuId = menuId;
		this.resaturantId = resaturantId;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}


	public int getMenuId() {
		return menuId;
	}


	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}


	public int getResaturantId() {
		return resaturantId;
	}


	public void setResaturantId(int resaturantId) {
		this.resaturantId = resaturantId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public double getTotalPrice() {
        return price * quantity;
    }
	
	
}
