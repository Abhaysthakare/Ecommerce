package com.abhay.Ecomm.dto;

public class OrderItemDTO {
	private String productName;
	private double productPrice;
	public OrderItemDTO(String productName, double productPrice, int quantity) {
		super();
		this.productName = productName;
		this.productPrice = productPrice;
		this.quantity = quantity;
	}
	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}
	private int quantity;
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getProductPrice() {
		return productPrice;
	}
}
