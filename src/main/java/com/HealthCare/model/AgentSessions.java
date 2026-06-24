package com.HealthCare.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="agent_sessions")
public class AgentSessions {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="hospital_id")
	private int hospitalId;
	@Column(name="user_id")
	private int userId;
	private int active_doctor_id;
	private int active_patient_id;
	private int active_medicine_id;
	private String conversation_state;
	private LocalDateTime updated_at;
	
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
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getActive_doctor_id() {
		return active_doctor_id;
	}
	public void setActive_doctor_id(int active_doctor_id) {
		this.active_doctor_id = active_doctor_id;
	}
	public int getActive_patient_id() {
		return active_patient_id;
	}
	public void setActive_patient_id(int active_patient_id) {
		this.active_patient_id = active_patient_id;
	}
	public int getActive_medicine_id() {
		return active_medicine_id;
	}
	public void setActive_medicine_id(int active_medicine_id) {
		this.active_medicine_id = active_medicine_id;
	}
	public String getConversation_state() {
		return conversation_state;
	}
	public void setConversation_state(String conversation_state) {
		this.conversation_state = conversation_state;
	}
	public LocalDateTime getUpdated_at() {
		return updated_at;
	}
	public void setUpdated_at(LocalDateTime updated_at) {
		this.updated_at = updated_at;
	}
	public AgentSessions() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
