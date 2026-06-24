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
@Table(name = "patient_procedures")
public class PatientProcedures {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int patient_id;
	private int doctor_id;
	private int procedure_id;
	private String planned_date;
	private String completed_date;
	private String notes;
	private String advice;
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private PStatus status;
	private boolean is_closed;
	private int encounter_id;
	private String consent_form_path;
	private double total_amount;
	
	
	public double getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(double total_amount) {
		this.total_amount = total_amount;
	}
	public String getConsent_form_path() {
		return consent_form_path;
	}
	public void setConsent_form_path(String consent_form_path) {
		this.consent_form_path = consent_form_path;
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
	public int getProcedure_id() {
		return procedure_id;
	}
	public void setProcedure_id(int procedure_id) {
		this.procedure_id = procedure_id;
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
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public String getAdvice() {
		return advice;
	}
	public void setAdvice(String advice) {
		this.advice = advice;
	}
	public PStatus getStatus() {
		return status;
	}
	public void setStatus(PStatus status) {
		this.status = status;
	}
	public boolean isIs_closed() {
		return is_closed;
	}
	public void setIs_closed(boolean is_closed) {
		this.is_closed = is_closed;
	}
	public int getEncounter_id() {
		return encounter_id;
	}
	public void setEncounter_id(int encounter_id) {
		this.encounter_id = encounter_id;
	}
	
	

	
}
