package com.HealthCare.DTO;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.HealthCare.model.AppointmentMode;

public class SessionDTO {

	private int id;
	private int user_id;
	private int hospital_id;
	private int doctor_id;
	private String session_name;
	private String appointment_mode;
	private String session_start;
	private String session_end;
	private int slot_duration_minutes;
	private int max_patients;
	private boolean is_active;
	private String created_at;
	
	
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) {
		this.doctor_id = doctor_id;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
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
	public String getAppointment_mode() {
		return appointment_mode;
	}
	public void setAppointment_mode(String appointment_mode) {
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
	public SessionDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
