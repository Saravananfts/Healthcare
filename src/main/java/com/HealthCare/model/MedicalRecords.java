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
@Table(name="medical_records")
public class MedicalRecords {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="patient_id")
	private int patientId;
	private int doctor_id;
	private String symptoms;
	private String diagnosis;
	private String prescription;
	private String visit_date;
	private boolean is_close; 
	private double height_cm;
	private double weight_kg;
	private int bp_systolic;
	private int bp_diastolic;
	private double sugar_level;
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private SugarType sugar_type;
	private String temp;
	private boolean isactive;
	private String appointment_time;
	private String created_at;	
	private int token;
	@Enumerated(EnumType.STRING)
	@Column(length = 20)
	private AppointmentStatus status;
	private String slot_start_time;
	private String slot_end_time;
	private int pulse_rate;
	private int spo2;
	private int respiratory_rate;
	private double bmi;
	
	
	public int getPulse_rate() {
		return pulse_rate;
	}
	public void setPulse_rate(int pulse_rate) {
		this.pulse_rate = pulse_rate;
	}
	public int getSpo2() {
		return spo2;
	}
	public void setSpo2(int spo2) {
		this.spo2 = spo2;
	}
	public int getRespiratory_rate() {
		return respiratory_rate;
	}
	public void setRespiratory_rate(int respiratory_rate) {
		this.respiratory_rate = respiratory_rate;
	}
	public double getBmi() {
		return bmi;
	}
	public void setBmi(double bmi) {
		this.bmi = bmi;
	}
	public String getSlot_start_time() {
		return slot_start_time;
	}
	public void setSlot_start_time(String slot_start_time) {
		this.slot_start_time = slot_start_time;
	}
	public String getSlot_end_time() {
		return slot_end_time;
	}
	public void setSlot_end_time(String slot_end_time) {
		this.slot_end_time = slot_end_time;
	}
	public AppointmentStatus getStatus() {
		return status;
	}
	public void setStatus(AppointmentStatus status) {
		this.status = status;
	}
	public int getToken() {
		return token;
	}
	public void setToken(int token) {
		this.token = token;
	}
	public boolean isIsactive() {
		return isactive;
	}
	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}
	public String getAppointment_time() {
		return appointment_time;
	}
	public void setAppointment_time(String appointment_time) {
		this.appointment_time = appointment_time;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	public SugarType getSugar_type() {
		return sugar_type;
	}
	public void setSugar_type(SugarType sugar_type) {
		this.sugar_type = sugar_type;
	}
	
	public MedicalRecords(int id, int patientId, int doctor_id, String symptoms, String diagnosis, String prescription,
			String visit_date, boolean is_close, double height_cm, double weight_kg, int bp_systolic, int bp_diastolic,
			double sugar_level, SugarType sugar_type, String temp) {
		super();
		this.id = id;
		this.patientId = patientId;
		this.doctor_id = doctor_id;
		this.symptoms = symptoms;
		this.diagnosis = diagnosis;
		this.prescription = prescription;
		this.visit_date = visit_date;
		this.is_close = is_close;
		this.height_cm = height_cm;
		this.weight_kg = weight_kg;
		this.bp_systolic = bp_systolic;
		this.bp_diastolic = bp_diastolic;
		this.sugar_level = sugar_level;
		this.sugar_type = sugar_type;
		this.temp = temp;
	}
	public String getTemp() {
		return temp;
	}
	public void setTemp(String temp) {
		this.temp = temp;
	}
	public double getHeight_cm() {
		return height_cm;
	}
	public void setHeight_cm(double height_cm) {
		this.height_cm = height_cm;
	}
	public double getWeight_kg() {
		return weight_kg;
	}
	public void setWeight_kg(double weight_kg) {
		this.weight_kg = weight_kg;
	}
	public int getBp_systolic() {
		return bp_systolic;
	}
	public void setBp_systolic(int bp_systolic) {
		this.bp_systolic = bp_systolic;
	}
	public int getBp_diastolic() {
		return bp_diastolic;
	}
	public void setBp_diastolic(int bp_diastolic) {
		this.bp_diastolic = bp_diastolic;
	}
	public double getSugar_level() {
		return sugar_level;
	}
	public void setSugar_level(double sugar_level) {
		this.sugar_level = sugar_level;
	}
	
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
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) {
		this.doctor_id = doctor_id;
	}
	
	public String getSymptoms() {
		return symptoms;
	}
	public void setSymptoms(String symptoms) {
		this.symptoms = symptoms;
	}
	public String getDiagnosis() {
		return diagnosis;
	}
	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}
	public String getPrescription() {
		return prescription;
	}
	public void setPrescription(String prescription) {
		this.prescription = prescription;
	}
	public String getVisit_date() {
		return visit_date;
	}
	public void setVisit_date(String visit_date) {
		this.visit_date = visit_date;
	}
	public boolean isIs_close() {
		return is_close;
	}
	public void setIs_close(boolean is_close) {
		this.is_close = is_close;
	}
	

	public MedicalRecords() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
