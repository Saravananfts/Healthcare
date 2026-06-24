package com.HealthCare.DTO;

import java.util.List;

public class EncounterDTO {
	
	private int id;
	private int patient_id;
	private int doctor_id;
	private String encounter_date;
	private String issue;
	private boolean is_closed;
	List<DentalProcedureRecordDTO> procedures;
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
	public String getEncounter_date() {
		return encounter_date;
	}
	public void setEncounter_date(String encounter_date) {
		this.encounter_date = encounter_date;
	}
	public String getIssue() {
		return issue;
	}
	public void setIssue(String issue) {
		this.issue = issue;
	}
	public boolean isIs_closed() {
		return is_closed;
	}
	public void setIs_closed(boolean is_closed) {
		this.is_closed = is_closed;
	}
	public List<DentalProcedureRecordDTO> getProcedures() {
		return procedures;
	}
	public void setProcedures(List<DentalProcedureRecordDTO> procedures) {
		this.procedures = procedures;
	}
	
	
	
	
	
}
