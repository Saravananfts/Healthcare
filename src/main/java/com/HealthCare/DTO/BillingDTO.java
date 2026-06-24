package com.HealthCare.DTO;

public class BillingDTO {
	private int id;
	private int mr_id;
	private int patient_id;
	private double amount;
	private String payment_mode;
	private int user_id;
	private String role;
	public int getId() {
		return id;
	}
	public void setId(int id) { 
		this.id = id;
	}
	public int getMr_id() {
		return mr_id;
	}
	public void setMr_id(int mr_id) {
		this.mr_id = mr_id;
	}
	public int getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(int patient_id) {
		this.patient_id = patient_id;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public BillingDTO(int id, int mr_id, int patient_id, double amount, String payment_mode, int user_id, String role) {
		super();
		this.id = id;
		this.mr_id = mr_id;
		this.patient_id = patient_id;
		this.amount = amount;
		this.payment_mode = payment_mode;
		this.user_id = user_id;
		this.role = role;
	}
	public BillingDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
