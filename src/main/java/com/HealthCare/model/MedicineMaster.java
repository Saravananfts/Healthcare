package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="medicine_master")
public class MedicineMaster {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="hospital_id")
	private int hospitalId;
	@Column(name="medicine_name")
	private String medicineName;
	private String strength;
	private String form;
	@Column(name="default_timing")
	private String defaultTiming;
	private boolean active;
	
	
	public int getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getMedicineName() {
		return medicineName;
	}
	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}
	public String getStrength() {
		return strength;
	}
	public void setStrength(String strength) {
		this.strength = strength;
	}
	public String getForm() {
		return form;
	}
	public void setForm(String form) {
		this.form = form;
	}
	public String getDefaultTiming() {
		return defaultTiming;
	}
	public void setDefaultTiming(String defaultTiming) {
		this.defaultTiming = defaultTiming;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	public MedicineMaster(int id, String medicine_name, String strength, boolean active) {
		super();
		this.id = id;
		this.medicineName = medicine_name;
		this.strength = strength;
		this.active = active;
	}
	public MedicineMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
