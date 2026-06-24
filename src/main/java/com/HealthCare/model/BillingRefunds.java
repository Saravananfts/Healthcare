package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="billing_refunds")
public class BillingRefunds {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int billing_id;
	private double refund_amount;
	private String refund_date;
	private String refund_reason;
	private int refunded_by;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getBilling_id() {
		return billing_id;
	}
	public void setBilling_id(int billing_id) {
		this.billing_id = billing_id;
	}
	public double getRefund_amount() {
		return refund_amount;
	}
	public void setRefund_amount(double refund_amount) {
		this.refund_amount = refund_amount;
	}
	public String getRefund_date() {
		return refund_date;
	}
	public void setRefund_date(String refund_date) {
		this.refund_date = refund_date;
	}
	public String getRefund_reason() {
		return refund_reason;
	}
	public void setRefund_reason(String refund_reason) {
		this.refund_reason = refund_reason;
	}
	public int getRefunded_by() {
		return refunded_by;
	}
	public void setRefunded_by(int refunded_by) {
		this.refunded_by = refunded_by;
	}
	public BillingRefunds() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
