package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="prescription_template")
public class PrescriptionTemplate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String template_name;
	private int doctor_id;
	private String description;
	private boolean is_active;
	private String created_date;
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
	public PrescriptionTemplate(int id, String template_name, int doctor_id, String description, boolean is_active,
			String created_date) {
		super();
		this.id = id;
		this.template_name = template_name;
		this.doctor_id = doctor_id;
		this.description = description;
		this.is_active = is_active;
		this.created_date = created_date;
	}
	public PrescriptionTemplate() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
