package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="patients")
public class Patients {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="hospital_id")
	private int hospitalId;
	
	@Column(name="first_name")
	private String fisrtName;
	
	@Column(name="last_name")
	private String lastName;
	private String gender;
	private String dob;
	private String phone;
	private String email;
	private String address;
	private String created_at;
	private int blood_group_id;
	private String emergency_contact;
	private String alternate_contact;
	private String health_id;
	private String existing_medical_conditions;
	private String current_medications;
	private String past_surgeries_hospitalizations;
	private String family_medical_history;
	private int user_id;
	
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

	public int getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getFisrtName() {
		return fisrtName;
	}

	public void setFisrtName(String fisrtName) {
		this.fisrtName = fisrtName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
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

	public String getAlternate_contact() {
		return alternate_contact;
	}

	public void setAlternate_contact(String alternate_contact) {
		this.alternate_contact = alternate_contact;
	}

	public String getHealth_id() {
		return health_id;
	}

	public void setHealth_id(String health_id) {
		this.health_id = health_id;
	}


	public Patients() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
