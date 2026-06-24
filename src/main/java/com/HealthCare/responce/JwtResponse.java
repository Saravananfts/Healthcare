package com.HealthCare.responce;

import java.util.List;
import java.util.Map;

public class JwtResponse {
	private String token;
	private String type = "Bearer";
	private Long id;
	private String username;
	private String email;
	private List<String> roles;
	private Integer is_profile;
	private String name;
	private Integer patient_id;
	private String hospital_name;
	private List<Map<String, Object>> specializations;
	

	public JwtResponse(String accessToken, Long id, String username, String email, List<String> roles,Integer is_profile,String name,Integer patient_id,String hospital_name,List<Map<String, Object>> specializations) {
		this.token = accessToken;
		this.id = id;
		this.username = username;
		this.email = email;
		this.roles = roles;
		this.is_profile=is_profile;
		this.name=name;
		this.patient_id=patient_id;
		this.hospital_name=hospital_name;
		this.specializations = specializations;
	}
	
	public List<Map<String, Object>> getSpecializations() {
		return specializations;
	}
	public void setSpecializations(List<Map<String, Object>> specializations) {
		this.specializations = specializations;
	}
	public String getHospital_name() {
		return hospital_name;
	}
	public void setHospital_name(String hospital_name) {
		this.hospital_name = hospital_name;
	}
	public Integer getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(Integer patient_id) {
		this.patient_id = patient_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getIs_profile() {
		return is_profile;
	}

	public void setIs_profile(Integer is_profile) {
		this.is_profile = is_profile;
	}

	public String getAccessToken() {
		return token;
	}

	public void setAccessToken(String accessToken) {
		this.token = accessToken;
	}

	public String getTokenType() {
		return type;
	}

	public void setTokenType(String tokenType) {
		this.type = tokenType;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public List<String> getRoles() {
		return roles;
	}

	
}
