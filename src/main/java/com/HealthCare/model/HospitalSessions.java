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
@Table(name="hospital_sessions")
public class HospitalSessions {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int hospital_id;
	private String session_name;
	
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private AppointmentMode appointment_mode;
	private String session_start;
	private String session_end;
	private int slot_duration_minutes;
	private int max_patients;
	private boolean is_active;
	private String created_at;
	private int doctor_id;
	
	
	
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) {
		this.doctor_id = doctor_id;
	}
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
	public String getSession_name() {
		return session_name;
	}
	public void setSession_name(String session_name) {
		this.session_name = session_name;
	}
	public AppointmentMode getAppointment_mode() {
		return appointment_mode;
	}
	public void setAppointment_mode(AppointmentMode appointment_mode) {
		this.appointment_mode = appointment_mode;
	}
	public String getSession_start() {
		return session_start;
	}
	public void setSession_start(String session_start) {
		this.session_start = session_start;
	}
	public String getSession_end() {
		return session_end;
	}
	public void setSession_end(String session_end) {
		this.session_end = session_end;
	}
	public int getSlot_duration_minutes() {
		return slot_duration_minutes;
	}
	public void setSlot_duration_minutes(int slot_duration_minutes) {
		this.slot_duration_minutes = slot_duration_minutes;
	}
	public int getMax_patients() {
		return max_patients;
	}
	public void setMax_patients(int max_patients) {
		this.max_patients = max_patients;
	}
	public boolean isIs_active() {
		return is_active;
	}
	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	public HospitalSessions() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
