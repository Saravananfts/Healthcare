package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "medicine_taper")
public class MedicineTaper {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int prescription_medicine_id;
	private int sequence_order;
	private String dosage;
	private String frequency;
	private int days;
	private String timing;
	private String created_at;
	private String updated_at;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPrescription_medicine_id() {
		return prescription_medicine_id;
	}
	public void setPrescription_medicine_id(int prescription_medicine_id) {
		this.prescription_medicine_id = prescription_medicine_id;
	}
	public int getSequence_order() {
		return sequence_order;
	}
	public void setSequence_order(int sequence_order) {
		this.sequence_order = sequence_order;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public int getDays() {
		return days;
	}
	public void setDays(int days) {
		this.days = days;
	}
	public String getTiming() {
		return timing;
	}
	public void setTiming(String timing) {
		this.timing = timing;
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
	public MedicineTaper() {
		super();
		// TODO Auto-generated constructor stub
	}
	public MedicineTaper(int prescription_medicine_id, int sequence_order, String dosage, String frequency,
			int days, String timing) {
		super();
		this.prescription_medicine_id = prescription_medicine_id;
		this.sequence_order = sequence_order;
		this.dosage = dosage;
		this.frequency = frequency;
		this.days = days;
		this.timing = timing;

	}
	
	
	
	
	
	
}
