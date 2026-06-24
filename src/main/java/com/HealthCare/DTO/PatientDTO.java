package com.HealthCare.DTO;

import java.util.List;
import java.util.Map;

public class PatientDTO {

	private int id;
	private int hospital_id;
	private String first_name;
	private String last_name;
	private String gender;
	private String dob;
	private String phone; 
	private String email;
	private String address;
	private String created_at;
	private String symptoms; 
	private String role;
	private String status;
	private int user_id;
	private int doctor_id;
	private int mr_id;
	private String appointment_date;
	private String slot_start;
	private String slot_end;
	private int session_id;
	private boolean isdirect_booking;
	private int blood_group_id;
	private String emergency_contact;
	private String alt_phone;
	private String health_id;
	private String existing_medical_conditions;
	private String current_medications;
	private String past_surgeries_hospitalizations;
	private String family_medical_history;
	private List<Map<String, Object>> allergy_list;

	public List<Map<String, Object>> getAllergy_list() {
		return allergy_list;
	}

	public void setAllergy_list(List<Map<String, Object>> allergy_list) {
		this.allergy_list = allergy_list;
	}

	public String getExisting_medical_conditions() {
		return existing_medical_conditions;
	}

	public void setExisting_medical_conditions(String existing_medical_conditions) {
		this.existing_medical_conditions = existing_medical_conditions;
	}

	public String getCurrent_medications() {
		return current_medications;
	}

	public void setCurrent_medications(String current_medications) {
		this.current_medications = current_medications;
	}

	public String getPast_surgeries_hospitalizations() {
		return past_surgeries_hospitalizations;
	}

	public void setPast_surgeries_hospitalizations(String past_surgeries_hospitalizations) {
		this.past_surgeries_hospitalizations = past_surgeries_hospitalizations;
	}

	public String getFamily_medical_history() {
		return family_medical_history;
	}

	public void setFamily_medical_history(String family_medical_history) {
		this.family_medical_history = family_medical_history;
	}

	public String getAlt_phone() {
		return alt_phone;
	}

	public void setAlt_phone(String alt_phone) {
		this.alt_phone = alt_phone;
	}

	public int getBlood_group_id() {
		return blood_group_id;
	}

	public void setBlood_group_id(int blood_group_id) {
		this.blood_group_id = blood_group_id;
	}

	public String getEmergency_contact() {
		return emergency_contact;
	}

	public void setEmergency_contact(String emergency_contact) {
		this.emergency_contact = emergency_contact;
	}

	public String getHealth_id() {
		return health_id;
	}

	public void setHealth_id(String health_id) {
		this.health_id = health_id;
	}

	public boolean isIsdirect_booking() {
		return isdirect_booking;
	}

	public void setIsdirect_booking(boolean isdirect_booking) {
		this.isdirect_booking = isdirect_booking;
	}

	public int getSession_id() {
		return session_id;
	}

	public void setSession_id(int session_id) {
		this.session_id = session_id;
	}

	public String getSlot_start() {
		return slot_start;
	}

	public void setSlot_start(String slot_start) {
		this.slot_start = slot_start;
	}

	public String getSlot_end() {
		return slot_end;
	}

	public void setSlot_end(String slot_end) {
		this.slot_end = slot_end;
	}

	public String getAppointment_date() {
		return appointment_date;
	}

	public void setAppointment_date(String appointment_date) {
		this.appointment_date = appointment_date;
	}

	public PatientDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getMr_id() {
		return mr_id;
	}
	public void setMr_id(int mr_id) {
		this.mr_id = mr_id;
	}
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) {
		this.doctor_id = doctor_id;
	}
	public String isStatus() {
		return status;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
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
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getLast_name() {
		return last_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}

	public String getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(String symptoms) {
		this.symptoms = symptoms;
	}
	
	
	
}
