package com.ecommerce.entities;

import java.time.LocalDate;

/*
 * Table name - products

Typical product details -
product id : Long (auto increment)
name : string (unique) : varchar(50)
product description : string : varchar(300)
manufacture date : LocalDate
price : double
available quantity : int
category : enum (STATIONARY,SHOES,GRAINS,OIL...)
image : byte[]
 */
public class Product {
	private Long productId;
	private String name;
	private String description;
	private LocalDate manufactureDate;
	private double price;
	private int quantity;
	private Category category;
	private byte[] image;
	//default arg-less constructor
	public Product() {
		// TODO Auto-generated constructor stub
	}
	//parameterized ctor - to add product in DB
	public Product(String name, String description, LocalDate manufactureDate, double price, int quantity,
			Category category) {
		super();
		this.name = name;
		this.description = description;
		this.manufactureDate = manufactureDate;
		this.price = price;
		this.quantity = quantity;
		this.category = category;
	}	
	//getters & setters - all
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getManufactureDate() {
		return manufactureDate;
	}
	public void setManufactureDate(LocalDate manufactureDate) {
		this.manufactureDate = manufactureDate;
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
	public Category getCategory() {
		return category;
	}
	public void setCategory(Category category) {
		this.category = category;
	}
	public byte[] getImage() {
		return image;
	}
	public void setImage(byte[] image) {
		this.image = image;
	}
	//toString - for debugging
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", name=" + name + ", description=" + description
				+ ", manufactureDate=" + manufactureDate + ", price=" + price + ", quantity=" + quantity + ", category="
				+ category + "]";
	}
	

}
