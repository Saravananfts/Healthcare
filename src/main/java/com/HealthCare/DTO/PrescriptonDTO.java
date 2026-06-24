package com.HealthCare.DTO;

import java.util.List;
import java.util.Map;

public class PrescriptonDTO {
	private int id;
	private int user_id;
	private int patient_id;
	private int doctor_id;
	private String diagnosis;
	private String advice;
	private String prescription_date;
	private String created_at;
	private int mr_id;
	private List<Map<String,Object>> medications;
	private List<Map<String, Object>> reports;
	private String role;
	private String followup_date;
	 
	
	public List<Map<String, Object>> getReports() {
		return reports;
	}
	public void setReports(List<Map<String, Object>> reports) {
		this.reports = reports;
	}
	public String getFollowup_date() {
		return followup_date;
	}
	public void setFollowup_date(String followup_date) {
		this.followup_date = followup_date;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public List<Map<String, Object>> getMedications() {
		return medications;
	}
	public void setMedications(List<Map<String, Object>> medications) {
		this.medications = medications;
	}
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
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) {
		this.doctor_id = doctor_id;
	}
	public String getDiagnosis() {
		return diagnosis;
	}
	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}
	public String getAdvice() {
		return advice;
	}
	public void setAdvice(String advice) {
		this.advice = advice;
	}
	public String getPrescription_date() {
		return prescription_date;
	}
	public void setPrescription_date(String prescription_date) {
		this.prescription_date = prescription_date;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	public int getMr_id() {
		return mr_id;
	}
	public void setMr_id(int mr_id) {
		this.mr_id = mr_id;
	}

	public PrescriptonDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
