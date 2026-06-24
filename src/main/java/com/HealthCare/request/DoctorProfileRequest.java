package com.HealthCare.request;

public class DoctorProfileRequest {
	
	private int user_id;
	private int hospital_id;
	private String first_name;
	private String last_name;
	private String phone;
	private String email;
	private int specialization_id;
	private int experience;
	private double consultation_fee;
	private int qualification_id;
	private String register_number;
	private String available_from;
	private String available_to;
	private String role;
	private boolean is_profile; 
	private boolean is_prepaid;
	private boolean inc_gst;
	private boolean is_active;
	private String gender;
	
	
	public boolean isInc_gst() {
		return inc_gst;
	}
	public void setInc_gst(boolean inc_gst) {
		this.inc_gst = inc_gst;
	}
	public boolean isIs_prepaid() {
		return is_prepaid;
	}
	public void setIs_prepaid(boolean is_prepaid) {
		this.is_prepaid = is_prepaid;
	}
	public boolean isIs_profile() {
		return is_profile;
	}
	public void setIs_profile(boolean is_profile) {
		this.is_profile = is_profile;
	}
	
	public boolean isIs_active() {
		return is_active;
	}
	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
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
	public int getSpecialization_id() {
		return specialization_id;
	}
	public void setSpecialization_id(int specialization_id) {
		this.specialization_id = specialization_id;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public double getConsultation_fee() {
		return consultation_fee;
	}
	public void setConsultation_fee(double consultation_fee) {
		this.consultation_fee = consultation_fee;
	}
	public int getQualification_id() {
		return qualification_id;
	}
	public void setQualification_id(int qualification_id) {
		this.qualification_id = qualification_id;
	}
	public String getRegister_number() {
		return register_number;
	}
	public void setRegister_number(String register_number) {
		this.register_number = register_number;
	}
	public String getAvailable_from() {
		return available_from;
	}
	public void setAvailable_from(String available_from) {
		this.available_from = available_from;
	}
	public String getAvailable_to() {
		return available_to;
	}
	public void setAvailable_to(String available_to) {
		this.available_to = available_to;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}

	public DoctorProfileRequest(int user_id, int hospital_id, String first_name, String last_name, String phone,
			String email, int specialization_id, int experience, double consultation_fee, int qualification_id,
			String register_number, String available_from, String available_to, String role, boolean is_profile,
			boolean is_prepaid, boolean inc_gst, boolean is_active, String gender) {
		super();
		this.user_id = user_id;
		this.hospital_id = hospital_id;
		this.first_name = first_name;
		this.last_name = last_name;
		this.phone = phone;
		this.email = email;
		this.specialization_id = specialization_id;
		this.experience = experience;
		this.consultation_fee = consultation_fee;
		this.qualification_id = qualification_id;
		this.register_number = register_number;
		this.available_from = available_from;
		this.available_to = available_to;
		this.role = role;
		this.is_profile = is_profile;
		this.is_prepaid = is_prepaid;
		this.inc_gst = inc_gst;
		this.is_active = is_active;
		this.gender = gender;
	}
	public DoctorProfileRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
