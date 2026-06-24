package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "billing")
public class Billing {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;  
	private int patient_id;
	private double amount;
	
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private PaymentMode payment_mode;
	
	private String billing_date;
	@Column(name="mr_id")
	private int mrId;
	private boolean is_paid;
	private String billing_no;
	private double tax;
	private double total_amount;
	
	
	
	public double getTax() {
		return tax;
	}
	public void setTax(double tax) {
		this.tax = tax;
	}
	public double getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(double total_amount) {
		this.total_amount = total_amount;
	}
	public String getBilling_no() {
		return billing_no;
	}
	public void setBilling_no(String billing_no) {
		this.billing_no = billing_no;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public PaymentMode getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(PaymentMode payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getBilling_date() {
		return billing_date;
	}
	public void setBilling_date(String billing_date) {
		this.billing_date = billing_date;
	}
	
	public int getMrId() {
		return mrId;
	}
	public void setMrId(int mrId) {
		this.mrId = mrId;
	}
	public boolean isIs_paid() {
		return is_paid;
	}
	public void setIs_paid(boolean is_paid) {
		this.is_paid = is_paid;
	}
	
	
	
	public Billing(int id, int patient_id, double amount, PaymentMode payment_mode, String billing_date, int mr_id,
			boolean is_paid, String billing_no, double tax, double total_amount) {
		super();
		this.id = id;
		this.patient_id = patient_id;
		this.amount = amount;
		this.payment_mode = payment_mode;
		this.billing_date = billing_date;
		this.mrId = mr_id;
		this.is_paid = is_paid;
		this.billing_no = billing_no;
		this.tax = tax;
		this.total_amount = total_amount;
	}
	public Billing() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
