package com.HealthCare.DTO;

public class InventoryStockDTO {
	
	private int id;
	private int user_id;
	private String category;
	private String product_name;
	private String unit;
	private int available_quantity;
	private int used_quantity;
	private int minimum_quantity;
	private String storage_location;
	private String notes;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public int getAvailable_quantity() {
		return available_quantity;
	}
	public void setAvailable_quantity(int available_quantity) {
		this.available_quantity = available_quantity;
	}
	public int getUsed_quantity() {
		return used_quantity;
	}
	public void setUsed_quantity(int used_quantity) {
		this.used_quantity = used_quantity;
	}
	public int getMinimum_quantity() {
		return minimum_quantity;
	}
	public void setMinimum_quantity(int minimum_quantity) {
		this.minimum_quantity = minimum_quantity;
	}
	public String getStorage_location() {
		return storage_location;
	}
	public void setStorage_location(String storage_location) {
		this.storage_location = storage_location;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public InventoryStockDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
