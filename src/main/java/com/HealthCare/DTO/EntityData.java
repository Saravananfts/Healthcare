package com.HealthCare.DTO;

public class EntityData {
	private int hospital_id=0;
	private int doctor_id=0;
	private int center_id=0;
	
	
	public int getCenter_id() {
		return center_id;
	}
	public void setCenter_id(int center_id) {
		this.center_id = center_id;
	}
	public int getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(int hospital_id) {
		this.hospital_id = hospital_id;
	}
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) { 
		this.doctor_id = doctor_id;
	}
	public EntityData() { 
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
