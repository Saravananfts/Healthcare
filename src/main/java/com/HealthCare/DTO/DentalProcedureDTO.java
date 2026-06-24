package com.HealthCare.DTO;

public class DentalProcedureDTO {
	private int id;
	private int user_id;
	private String procedure_name;
	private String procedure_code;
	private double default_cost;
	private boolean is_active = true;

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
	public String getProcedure_name() {
		return procedure_name;
	}
	public void setProcedure_name(String procedure_name) {
		this.procedure_name = procedure_name;
	}
	public String getProcedure_code() {
		return procedure_code;
	}
	public void setProcedure_code(String procedure_code) {
		this.procedure_code = procedure_code;
	}
	public double getDefault_cost() {
		return default_cost;
	}
	public void setDefault_cost(double default_cost) {
		this.default_cost = default_cost;
	}
	public boolean isIs_active() {
		return is_active;
	}
	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
}

