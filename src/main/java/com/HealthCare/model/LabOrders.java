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
@Table(name="lab_orders")
public class LabOrders {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int hospital_id;
	private int procedure_id;
	private int lab_id;
	private int patient_id;
	private int order_type_id;
	private String tooth_number;
	private int quantity;
	private double unit_price;
	private double total_amount;
	private String notes;
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private OrderStatus status;
	private String expected_delivery_date;
	private String actual_delivery_date;
	private int created_by;
	private boolean is_active;
	private boolean is_paid;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(int hospital_id) {
		this.hospital_id = hospital_id;
	}
	public int getProcedure_id() {
		return procedure_id;
	}
	public void setProcedure_id(int procedure_id) {
		this.procedure_id = procedure_id;
	}
	public int getLab_id() {
		return lab_id;
	}
	public void setLab_id(int lab_id) {
		this.lab_id = lab_id;
	}
	public int getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(int patient_id) {
		this.patient_id = patient_id;
	}
	public int getOrder_type_id() {
		return order_type_id;
	}
	public void setOrder_type_id(int order_type_id) {
		this.order_type_id = order_type_id;
	}
	public String getTooth_number() {
		return tooth_number;
	}
	public void setTooth_number(String tooth_number) {
		this.tooth_number = tooth_number;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getUnit_price() {
		return unit_price;
	}
	public void setUnit_price(double unit_price) {
		this.unit_price = unit_price;
	}
	public double getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(double total_amount) {
		this.total_amount = total_amount;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	public String getExpected_delivery_date() {
		return expected_delivery_date;
	}
	public void setExpected_delivery_date(String expected_delivery_date) {
		this.expected_delivery_date = expected_delivery_date;
	}
	public String getActual_delivery_date() {
		return actual_delivery_date;
	}
	public void setActual_delivery_date(String actual_delivery_date) {
		this.actual_delivery_date = actual_delivery_date;
	}
	public int getCreated_by() {
		return created_by;
	}
	public void setCreated_by(int created_by) {
		this.created_by = created_by;
	}
	public boolean isIs_active() {
		return is_active;
	}
	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
	public boolean isIs_paid() {
		return is_paid;
	}
	public void setIs_paid(boolean is_paid) {
		this.is_paid = is_paid;
	}
	
	
	
}
