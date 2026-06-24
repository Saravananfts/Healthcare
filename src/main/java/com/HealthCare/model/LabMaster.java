package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "lab_master")
public class LabMaster {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Column(name="lab_name")
    private String labName;

    private String contact_person;

    private String phone;

    private String email;

    private String address;

    private Integer turnaround_time_days;

    private Double rating;

    private String notes;

    @Column(name="is_active")
    private Boolean isActive = true;

    @Column(name = "status")
    private String status = "ACTIVE"; // PENDING | ACTIVE
    @Column(name = "otp_code")
    private String otpCode;
    @Column(name = "otp_expiry")
    private String otpExpiry;
    
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getOtpCode() {
		return otpCode;
	}

	public void setOtpCode(String otpCode) {
		this.otpCode = otpCode;
	}

	public String getOtpExpiry() {
		return otpExpiry;
	}

	public void setOtpExpiry(String otpExpiry) {
		this.otpExpiry = otpExpiry;
	}

	public String getContact_person() {
		return contact_person;
	}

	public void setContact_person(String contact_person) {
		this.contact_person = contact_person;
	}

	public Integer getTurnaround_time_days() {
		return turnaround_time_days;
	}

	public void setTurnaround_time_days(Integer turnaround_time_days) {
		this.turnaround_time_days = turnaround_time_days;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getLabName() {
		return labName;
	}

	public void setLabName(String labName) {
		this.labName = labName;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
    
    

	
}
