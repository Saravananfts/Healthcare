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
@Table(name="prescription_medicines")
public class PrescriptionMedicines {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int prescription_id;
	private int medicine_id;
	private String dosage;
	private String frequency_per_day;
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private MedicineTiming timing; 
	private int duration_days;
	private String instructions;
	private String frequency;
	
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPrescription_id() {
		return prescription_id;
	}
	public void setPrescription_id(int prescription_id) {
		this.prescription_id = prescription_id;
	}
	public int getMedicine_id() {
		return medicine_id;
	}
	public void setMedicine_id(int medicine_id) {
		this.medicine_id = medicine_id;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	
	public String getFrequency_per_day() {
		return frequency_per_day;
	}
	public void setFrequency_per_day(String frequency_per_day) {
		this.frequency_per_day = frequency_per_day;
	}
	public MedicineTiming getTiming() {
		return timing;
	}
	public void setTiming(MedicineTiming timing) {
		this.timing = timing;
	}
	public int getDuration_days() {
		return duration_days;
	}
	public void setDuration_days(int duration_days) {
		this.duration_days = duration_days;
	}
	public String getInstructions() {
		return instructions;
	}
	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}
	
	
	
	public PrescriptionMedicines(int id, int prescription_id, int medicine_id, String dosage, String frequency_per_day,
			MedicineTiming timing, int duration_days, String instructions, String frequency) {
		super();
		this.id = id;
		this.prescription_id = prescription_id;
		this.medicine_id = medicine_id;
		this.dosage = dosage;
		this.frequency_per_day = frequency_per_day;
		this.timing = timing;
		this.duration_days = duration_days;
		this.instructions = instructions;
		this.frequency = frequency;
	}
	public PrescriptionMedicines() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
