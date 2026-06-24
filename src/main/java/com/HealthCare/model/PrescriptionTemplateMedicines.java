package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="prescription_template_medicines")
public class PrescriptionTemplateMedicines {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="template_id")
	private int templateId;
	private int medicine_id;
	private String dosage;
	private int duration_days;
	private String timing;
	private String instructions;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public int getTemplateId() {
		return templateId;
	}
	public void setTemplateId(int templateId) {
		this.templateId = templateId;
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
	public int getDuration_days() {
		return duration_days;
	}
	public void setDuration_days(int duration_days) {
		this.duration_days = duration_days;
	}
	public String getTiming() {
		return timing;
	}
	public void setTiming(String timing) {
		this.timing = timing;
	}
	public String getInstructions() {
		return instructions;
	}
	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}
	
	public PrescriptionTemplateMedicines(int id, int templateId, int medicine_id, String dosage, int duration_days,
			String timing, String instructions) {
		super();
		this.id = id;
		this.templateId = templateId;
		this.medicine_id = medicine_id;
		this.dosage = dosage;
		this.duration_days = duration_days;
		this.timing = timing;
		this.instructions = instructions;
	}
	public PrescriptionTemplateMedicines() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
