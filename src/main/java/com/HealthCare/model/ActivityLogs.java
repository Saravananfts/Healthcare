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
@Table(name="activity_logs")
public class ActivityLogs {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int patient_id;
	private int medical_record_id;
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private ActivityType activity_type;
	private String activity_message;
	private int performed_by;
	private String role;
	private String ip_address;
	private String device_info;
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
	public int getMedical_record_id() {
		return medical_record_id;
	}
	public void setMedical_record_id(int medical_record_id) {
		this.medical_record_id = medical_record_id;
	}
	public ActivityType getActivity_type() {
		return activity_type;
	}
	public void setActivity_type(ActivityType activity_type) {
		this.activity_type = activity_type;
	}
	public String getActivity_message() {
		return activity_message;
	}
	public void setActivity_message(String activity_message) {
		this.activity_message = activity_message;
	}
	public int getPerformed_by() {
		return performed_by;
	}
	public void setPerformed_by(int performed_by) {
		this.performed_by = performed_by;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getIp_address() {
		return ip_address;
	}
	public void setIp_address(String ip_address) {
		this.ip_address = ip_address;
	}
	public String getDevice_info() {
		return device_info;
	}
	public void setDevice_info(String device_info) {
		this.device_info = device_info;
	}
	public ActivityLogs() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
