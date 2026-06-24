package com.HealthCare.DTO;

import java.util.List;

public class DentalProcedureRecordDTO {
	private int id;
	private int user_id;
	private int patient_id;
	private int doctor_id;
	private int procedure_id;
	private List<TeethInfo> teeth_info;
	private boolean is_closed;
	private String surfaces; // e.g. O,M,D,B,L
	private String planned_date; // yyyy-MM-dd or datetime string, keep as String to match existing style
	private String completed_date;
	private String status; // PLANNED/COMPLETED/CANCELLED
	private String notes;
	private String advice;

	
	
	public String getAdvice() {
		return advice;
	}
	public void setAdvice(String advice) {
		this.advice = advice;
	}
	
	public List<TeethInfo> getTeeth_info() {
		return teeth_info;
	}
	public void setTeeth_info(List<TeethInfo> teeth_info) {
		this.teeth_info = teeth_info;
	}
	public boolean isIs_closed() {
		return is_closed;
	}
	public void setIs_closed(boolean is_closed) {
		this.is_closed = is_closed;
	}
	public String getPlanned_date() {
		return planned_date;
	}
	public void setPlanned_date(String planned_date) {
		this.planned_date = planned_date;
	}
	public String getCompleted_date() {
		return completed_date;
	}
	public void setCompleted_date(String completed_date) {
		this.completed_date = completed_date;
	}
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
	public int getProcedure_id() {
		return procedure_id;
	}
	public void setProcedure_id(int procedure_id) {
		this.procedure_id = procedure_id;
	}
	
	public String getSurfaces() {
		return surfaces;
	}
	public void setSurfaces(String surfaces) {
		this.surfaces = surfaces;
	}
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
}
