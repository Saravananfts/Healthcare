package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "reminder_log")
public class ReminderLog {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long patient_id;
	private Long prescription_id;
	private String medicines;
	private String reminder_date;
	private String slot;
	private String reminder_mode;
	
	
	public String getReminder_mode() {
		return reminder_mode;
	}
	public void setReminder_mode(String reminder_mode) {
		this.reminder_mode = reminder_mode;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(Long patient_id) {
		this.patient_id = patient_id;
	}
	public Long getPrescription_id() {
		return prescription_id;
	}
	public void setPrescription_id(Long prescription_id) {
		this.prescription_id = prescription_id;
	}
	
	public String getMedicines() {
		return medicines;
	}
	public void setMedicines(String medicines) {
		this.medicines = medicines;
	}
	public String getReminder_date() {
		return reminder_date;
	}
	public void setReminder_date(String reminder_date) {
		this.reminder_date = reminder_date;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	public ReminderLog() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ReminderLog(Long patient_id, Long prescription_id, String medicines, String reminder_date,
			String slot,String reminder_mode) {
		super();
		this.patient_id = patient_id;
		this.prescription_id = prescription_id;
		this.medicines = medicines;
		this.reminder_date = reminder_date;
		this.slot = slot;
		this.reminder_mode=reminder_mode;
	}
	

	
	
}
