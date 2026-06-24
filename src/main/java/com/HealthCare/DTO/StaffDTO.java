package com.HealthCare.DTO;

import java.util.Set;

public class StaffDTO {
	
	private int id;
	private int user_id;
	private String user_name;
	private String password;
	private int role_id;
	private int hospital_id;
	private String first_name;
	private String last_name;
	private String email;
	private String phone;
	private String gender;
	private boolean isactive;
	private String role;
	private Integer specialization_id;
	private Integer qualification_id; 
	

	
	
	public StaffDTO(int id, int user_id, String user_name, String password, int role_id, int hospital_id,
			String first_name, String last_name, String email, String phone, String gender, boolean isactive, String role) {
		super();
		this.id = id;
		this.user_id = user_id;
		this.user_name = user_name;
		this.password = password;
		this.role_id = role_id;
		this.hospital_id = hospital_id;
		this.first_name = first_name;
		this.last_name = last_name;
		this.email = email;
		this.phone = phone;
		this.gender= gender;
		this.isactive = isactive;
		this.role = role;
	}
	
	
	
	public Integer getSpecialization_id() {
		return specialization_id;
	}



	public void setSpecialization_id(Integer specialization_id) {
		this.specialization_id = specialization_id;
	}



	public Integer getQualification_id() {
		return qualification_id;
	}



	public void setQualification_id(Integer qualification_id) {
		this.qualification_id = qualification_id;
	}



	public int getRole_id() {
		return role_id;
	}
	public void setRole_id(int role_id) {
		this.role_id = role_id;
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
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
    public String getGender() {
	    return gender;
    }
    public void setGender(String gender) {
	    this.gender = gender;
    }
	public boolean isIsactive() {
		return isactive;
	}
	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}
	
	public StaffDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
