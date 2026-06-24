package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="specialization_master")
public class SpecializationMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String specialization_code;
	private String specialization_name;
	private String description;
	private boolean active;
	private String created_at;
	private String updated_at;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSpecialization_code() {
		return specialization_code;
	}
	public void setSpecialization_code(String specialization_code) {
		this.specialization_code = specialization_code;
	}
	public String getSpecialization_name() {
		return specialization_name;
	}
	public void setSpecialization_name(String specialization_name) {
		this.specialization_name = specialization_name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	public String getUpdated_at() {
		return updated_at;
	}
	public void setUpdated_at(String updated_at) {
		this.updated_at = updated_at;
	}
	public SpecializationMaster(int id, String specialization_code, String specialization_name, String description,
			boolean active, String created_at, String updated_at) {
		super();
		this.id = id;
		this.specialization_code = specialization_code;
		this.specialization_name = specialization_name;
		this.description = description;
		this.active = active;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}
	public SpecializationMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
