package com.HealthCare.DTO;

public class MedicalRecordsDTO {
	private int id;
	private int user_id;
	private int patient_id;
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
	private String sugar_type;
	private String temperature;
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
	public String getTemperature() {
		return temperature;
	}
	public void setTemperature(String temperature) {
		this.temperature = temperature;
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
	public String getSugar_type() {
		return sugar_type;
	}
	public void setSugar_type(String sugar_type) {
		this.sugar_type = sugar_type;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(int patient_id) {
		this.patient_id = patient_id;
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
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	
	
	public MedicalRecordsDTO(int id, int patient_id, int doctor_id, String symptoms, String diagnosis,
			String prescription, String visit_date, boolean is_close, double height_cm, double weight_kg,
			int bp_systolic, int bp_diastolic, double sugar_level, String sugar_type, String temperature) {
		super();
		this.id = id;
		this.patient_id = patient_id;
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
		this.temperature = temperature;
	}
	public MedicalRecordsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
