package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "procedure_pricing")
public class ProcedurePricing {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int procedure_id;
	private int doctor_id;
	private double base_cost;
	private double gst_percent;
	private double final_amount;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getProcedure_id() {
		return procedure_id;
	}
	public void setProcedure_id(int procedure_id) {
		this.procedure_id = procedure_id;
	}
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) {
		this.doctor_id = doctor_id;
	}
	public double getBase_cost() {
		return base_cost;
	}
	public void setBase_cost(double base_cost) {
		this.base_cost = base_cost;
	}
	public double getGst_percent() {
		return gst_percent;
	}
	public void setGst_percent(double gst_percent) {
		this.gst_percent = gst_percent;
	}
	public double getFinal_amount() {
		return final_amount;
	}
	public void setFinal_amount(double final_amount) {
		this.final_amount = final_amount;
	}
	
	
	
}
