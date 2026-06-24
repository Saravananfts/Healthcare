package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "dental_tooth_procedures")
public class DentalToothProcedure {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int hospital_id;
	private int patient_id;
	private int doctor_id;
	private int procedure_id;
	private String tooth_no;
	private String surfaces;
	private String procedure_date;
	private String status;
	private String notes;
	private double cost;
	private String created_at;
	private String updated_at;

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(int hospital_id) {
		this.hospital_id = hospital_id;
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
	public String getTooth_no() {
		return tooth_no;
	}
	public void setTooth_no(String tooth_no) {
		this.tooth_no = tooth_no;
	}
	public String getSurfaces() {
		return surfaces;
	}
	public void setSurfaces(String surfaces) {
		this.surfaces = surfaces;
	}
	public String getProcedure_date() {
		return procedure_date;
	}
	public void setProcedure_date(String procedure_date) {
		this.procedure_date = procedure_date;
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
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	public String getUpdated_at() {
		return updated_at;
	}
	public void setUpdated_at(String updated_at) {
		this.updated_at = updated_at;
	}
}

