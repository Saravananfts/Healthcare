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
@Table(name = "patient_tooth_procedures")
public class PatientToothProcedures {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int patient_id;
	private int tooth_id;
	private int procedure_id;
	private boolean is_active;
	private int encounter_id;
	private int dental_procedure_id;

	
	public int getDental_procedure_id() {
		return dental_procedure_id;
	}
	public void setDental_procedure_id(int dental_procedure_id) {
		this.dental_procedure_id = dental_procedure_id;
	}
	public int getEncounter_id() {
		return encounter_id;
	}
	public void setEncounter_id(int encounter_id) {
		this.encounter_id = encounter_id;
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
	public int getTooth_id() {
		return tooth_id;
	}
	public void setTooth_id(int tooth_id) {
		this.tooth_id = tooth_id;
	}
	public int getProcedure_id() {
		return procedure_id;
	}
	public void setProcedure_id(int procedure_id) {
		this.procedure_id = procedure_id;
	}
	
	public boolean isIs_active() {
		return is_active;
	}
	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
	
	
	
}
