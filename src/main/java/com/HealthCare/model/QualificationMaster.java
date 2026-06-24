package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "qualification_master")
public class QualificationMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String qualification_code;
	private String qualification_name;
	private String qualification_type;
	private boolean active;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getQualification_code() {
		return qualification_code;
	}
	public void setQualification_code(String qualification_code) {
		this.qualification_code = qualification_code;
	}
	public String getQualification_name() {
		return qualification_name;
	}
	public void setQualification_name(String qualification_name) {
		this.qualification_name = qualification_name;
	}
	public String getQualification_type() {
		return qualification_type;
	}
	public void setQualification_type(String qualification_type) {
		this.qualification_type = qualification_type;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	public QualificationMaster(int id, String qualification_code, String qualification_name, String qualification_type,
			boolean active) {
		super();
		this.id = id;
		this.qualification_code = qualification_code;
		this.qualification_name = qualification_name;
		this.qualification_type = qualification_type;
		this.active = active;
	}
	public QualificationMaster() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
}
