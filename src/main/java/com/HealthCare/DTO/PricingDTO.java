package com.HealthCare.DTO;

public class PricingDTO {
	private int id;
	private int procedure_id;
	private int doctor_id;
	private double base_cost;
	private double gst_percent;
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
	
	
	
}
