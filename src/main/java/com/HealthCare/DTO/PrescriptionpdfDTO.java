package com.HealthCare.DTO;

public class PrescriptionpdfDTO {

		private int mr_id;
	    private String hospital_name;
	    private String doctor_name;
	    private String specialization_name;
	    private String patient_name;
	    private String doctor_contact;
	    private String symptoms;
	    private String treatment_plan;
	    private String diagnosis;
		public int getMr_id() {
			return mr_id;
		}
		public void setMr_id(int mr_id) {
			this.mr_id = mr_id;
		}
		public String getHospital_name() {
			return hospital_name;
		}
		public void setHospital_name(String hospital_name) {
			this.hospital_name = hospital_name;
		}
		public String getDoctor_name() {
			return doctor_name;
		}
		public void setDoctor_name(String doctor_name) {
			this.doctor_name = doctor_name;
		}
		public String getSpecialization_name() {
			return specialization_name;
		}
		public void setSpecialization_name(String specialization_name) {
			this.specialization_name = specialization_name;
		}
		public String getPatient_name() {
			return patient_name;
		}
		public void setPatient_name(String patient_name) {
			this.patient_name = patient_name;
		}
		public String getDoctor_contact() {
			return doctor_contact;
		}
		public void setDoctor_contact(String doctor_contact) {
			this.doctor_contact = doctor_contact;
		}
		public String getSymptoms() {
			return symptoms;
		}
		public void setSymptoms(String symptoms) {
			this.symptoms = symptoms;
		}
		public String getTreatment_plan() {
			return treatment_plan;
		}
		public void setTreatment_plan(String treatment_plan) {
			this.treatment_plan = treatment_plan;
		}
		public String getDiagnosis() {
			return diagnosis;
		}
		public void setDiagnosis(String diagnosis) {
			this.diagnosis = diagnosis;
		}
		public PrescriptionpdfDTO(int mr_id, String hospital_name, String doctor_name, String specialization_name,
				String patient_name, String doctor_contact, String symptoms, String treatment_plan, String diagnosis) {
			super();
			this.mr_id = mr_id;
			this.hospital_name = hospital_name;
			this.doctor_name = doctor_name;
			this.specialization_name = specialization_name;
			this.patient_name = patient_name;
			this.doctor_contact = doctor_contact;
			this.symptoms = symptoms;
			this.treatment_plan = treatment_plan;
			this.diagnosis = diagnosis;
		}
		
		public PrescriptionpdfDTO() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	
}
