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
@Table(name = "patient_allergies")
public class PatientAllergies {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int patient_id;
	private String allergy_on;
	
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private AllergyType allergy_type;
	private String reaction;
	
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private Severity severity;
	private String notes;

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
	
	public String getAllergy_on() {
		return allergy_on;
	}
	public void setAllergy_on(String allergy_on) {
		this.allergy_on = allergy_on;
	}
	public String getReaction() {
		return reaction;
	}
	public void setReaction(String reaction) {
		this.reaction = reaction;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public AllergyType getAllergy_type() {
		return allergy_type;
	}
	public void setAllergy_type(AllergyType allergy_type) {
		this.allergy_type = allergy_type;
	}
	public Severity getSeverity() {
		return severity;
	}
	public void setSeverity(Severity severity) {
		this.severity = severity;
	}
	
	
}
