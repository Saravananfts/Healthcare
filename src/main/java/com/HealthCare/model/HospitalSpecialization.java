package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "hospital_specializations")
public class HospitalSpecialization {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private long hospital_id;
	private long specialization_id;
	private boolean is_active;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getHospital_id() {
		return hospital_id;
	}

	public void setHospital_id(long hospital_id) {
		this.hospital_id = hospital_id;
	}

	public long getSpecialization_id() {
		return specialization_id;
	}

	public void setSpecialization_id(long specialization_id) {
		this.specialization_id = specialization_id;
	}

	public boolean isIs_active() {
		return is_active;
	}

	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
}

