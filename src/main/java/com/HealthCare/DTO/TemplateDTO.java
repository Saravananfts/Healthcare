package com.HealthCare.DTO;

import java.util.List;
import java.util.Map;

public class TemplateDTO {

	private int id;
	private String template_name;
	private int doctor_id;
	private String description;
	private boolean is_active;
	private String created_date;
	private int user_id;
	
	private List<Map<String,Object>> medications;
	
	
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public List<Map<String, Object>> getMedications() {
		return medications;
	}
	public void setMedications(List<Map<String, Object>> medications) {
		this.medications = medications;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTemplate_name() {
		return template_name;
	}
	public void setTemplate_name(String template_name) {
		this.template_name = template_name;
	}
	public int getDoctor_id() {
		return doctor_id;
	}
	public void setDoctor_id(int doctor_id) {
		this.doctor_id = doctor_id;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public boolean isIs_active() {
		return is_active;
	}
	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
	public String getCreated_date() {
		return created_date;
	}
	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}
	
	
	
	public TemplateDTO(int id, String template_name, int doctor_id, String description, boolean is_active,
			String created_date, int user_id, List<Map<String, Object>> medications) {
		super();
		this.id = id;
		this.template_name = template_name;
		this.doctor_id = doctor_id;
		this.description = description;
		this.is_active = is_active;
		this.created_date = created_date;
		this.user_id = user_id;
		this.medications = medications;
	}
	
	public TemplateDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
