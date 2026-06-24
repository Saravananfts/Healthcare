package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "reminders")
public class Reminders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long hospital_id;
	private Long patient_id;
	private String reminder_type;
	private String reminder_mode;
	private String reminder_date;
	private boolean is_failed;
	private String error_message;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(Long hospital_id) {
		this.hospital_id = hospital_id;
	}
	public Long getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(Long patient_id) {
		this.patient_id = patient_id;
	}
	public String getReminder_type() {
		return reminder_type;
	}
	public void setReminder_type(String reminder_type) {
		this.reminder_type = reminder_type;
	}
	public String getReminder_mode() {
		return reminder_mode;
	}
	public void setReminder_mode(String reminder_mode) {
		this.reminder_mode = reminder_mode;
	}
	public String getReminder_date() {
		return reminder_date;
	}
	public void setReminder_date(String reminder_date) {
		this.reminder_date = reminder_date;
	}
	public boolean isIs_failed() {
		return is_failed;
	}
	public void setIs_failed(boolean is_failed) {
		this.is_failed = is_failed;
	}
	public String getError_message() {
		return error_message;
	}
	public void setError_message(String error_message) {
		this.error_message = error_message;
	}
	public Reminders(Long hospital_id, Long patient_id, String reminder_type, String reminder_mode,
			String reminder_date, boolean is_failed, String error_message) {
		super();
		this.hospital_id = hospital_id;
		this.patient_id = patient_id;
		this.reminder_type = reminder_type;
		this.reminder_mode = reminder_mode;
		this.reminder_date = reminder_date;
		this.is_failed = is_failed;
		this.error_message = error_message;
	}
	public Reminders() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
