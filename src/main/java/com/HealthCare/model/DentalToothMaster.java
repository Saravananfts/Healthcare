package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "dental_teeth_master")
public class DentalToothMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "tooth_no")
	private String tooth_no;

	@Column(name = "name")
	private String name;

	// DB column is image_url (older code used image_path).
	@Column(name = "image_url")
	private String image_url;

	@Column(name = "is_active")
	private boolean is_active;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTooth_no() {
		return tooth_no;
	}

	public void setTooth_no(String tooth_no) {
		this.tooth_no = tooth_no;
	}

	public String getImage_url() {
		return image_url;
	}

	public void setImage_url(String image_url) {
		this.image_url = image_url;
	}

	public boolean isIs_active() {
		return is_active;
	}

	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
}
