package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "radiologists")
public class Radiologists {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="user_id")
	private int userId;
	@Column(name="scan_center_id")
	private int scanCenterId;
	private String first_name;
	private String last_name;
	private String phone;
	private String email;
	private Integer specialization_id; 
	private int experience;
	private double consultation_fee;
	private Integer qualification_id;
	
	@Column(name = "register_number")
	private String registrationNumber;
	
	private String available_from;
	private String available_to;
	private boolean is_profile;
	private boolean isactive;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getScanCenterId() {
		return scanCenterId;
	}
	public void setScanCenterId(int scanCenterId) {
		this.scanCenterId = scanCenterId;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getLast_name() {
		return last_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Integer getSpecialization_id() {
		return specialization_id;
	}
	public void setSpecialization_id(Integer specialization_id) {
		this.specialization_id = specialization_id;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public double getConsultation_fee() {
		return consultation_fee;
	}
	public void setConsultation_fee(double consultation_fee) {
		this.consultation_fee = consultation_fee;
	}
	public Integer getQualification_id() {
		return qualification_id;
	}
	public void setQualification_id(Integer qualification_id) {
		this.qualification_id = qualification_id;
	}
	public String getRegistrationNumber() {
		return registrationNumber;
	}
	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	public String getAvailable_from() {
		return available_from;
	}
	public void setAvailable_from(String available_from) {
		this.available_from = available_from;
	}
	public String getAvailable_to() {
		return available_to;
	}
	public void setAvailable_to(String available_to) {
		this.available_to = available_to;
	}
	public boolean isIs_profile() {
		return is_profile;
	}
	public void setIs_profile(boolean is_profile) {
		this.is_profile = is_profile;
	}
	public boolean isIsactive() {
		return isactive;
	}
	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}
	
	
	
	
	
	
}
