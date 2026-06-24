package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="prescriptions")
public class Prescriptions {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="patient_id")
	private int patientId;
	@Column(name="doctor_id")
	private int doctorId;
	private String diagnosis;
	private String advice;
	private String prescription_date;
	private String created_at;
	@Column(name="mr_id")
	private int mrId;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	public int getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}
	public String getDiagnosis() {
		return diagnosis;
	}
	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}
	public String getAdvice() {
		return advice;
	}
	public void setAdvice(String advice) {
		this.advice = advice;
	}
	public String getPrescription_date() {
		return prescription_date;
	}
	public void setPrescription_date(String prescription_date) {
		this.prescription_date = prescription_date;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	
	
	public int getMrId() {
		return mrId;
	}
	public void setMrId(int mrId) {
		this.mrId = mrId;
	}
	public Prescriptions(int id, int patientId, int doctorId, String diagnosis, String advice, String prescription_date,
			String created_at, int mr_id) {
		super();
		this.id = id;
		this.patientId = patientId;
		this.doctorId = doctorId;
		this.diagnosis = diagnosis;
		this.advice = advice;
		this.prescription_date = prescription_date;
		this.created_at = created_at;
		this.mrId = mr_id;
	}
	public Prescriptions() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
