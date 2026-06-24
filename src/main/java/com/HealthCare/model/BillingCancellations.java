package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="billing_cancellations")
public class BillingCancellations {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int billing_id;
	private String cancelled_reason;
	private int cancelled_by;
	private String cancelled_at;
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
	public String getCancelled_reason() {
		return cancelled_reason;
	}
	public void setCancelled_reason(String cancelled_reason) {
		this.cancelled_reason = cancelled_reason;
	}
	public int getCancelled_by() {
		return cancelled_by;
	}
	public void setCancelled_by(int cancelled_by) {
		this.cancelled_by = cancelled_by;
	}
	public String getCancelled_at() {
		return cancelled_at;
	}
	public void setCancelled_at(String cancelled_at) {
		this.cancelled_at = cancelled_at;
	}
	public BillingCancellations() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
