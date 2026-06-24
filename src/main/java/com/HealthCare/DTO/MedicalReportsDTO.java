package com.HealthCare.DTO;

public class MedicalReportsDTO {

	private int mr_id;
    private int patient_id;
    private int report_type_id;
    private String report_name;
    private String remarks;
    private int user_id;
    private String role;
    private int report_id;
    private String testNumber;
    private String priority;
    private String impression="";
    private String notes="";
    private int scanned_by;
     
    
	public int getScanned_by() {
		return scanned_by;
	}
	public void setScanned_by(int scanned_by) {
		this.scanned_by = scanned_by;
	}
	public String getImpression() {
		return impression;
	}
	public void setImpression(String impression) {
		this.impression = impression;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public int getReport_id() {
		return report_id;
	}
	public void setReport_id(int report_id) {
		this.report_id = report_id;
	}
	public int getMr_id() { 
		return mr_id;
	}
	public void setMr_id(int mr_id) {
		this.mr_id = mr_id;
	}
	public int getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(int patient_id) {
		this.patient_id = patient_id;
	}
	public int getReport_type_id() {
		return report_type_id;
	}
	public void setReport_type_id(int report_type_id) {
		this.report_type_id = report_type_id;
	}
	public String getReport_name() {
		return report_name;
	}
	public void setReport_name(String report_name) {
		this.report_name = report_name;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}

	public String getTestNumber() {
		return testNumber;
	}
	public void setTestNumber(String testNumber) {
		this.testNumber = testNumber;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	
	public MedicalReportsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
}
