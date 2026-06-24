package com.HealthCare.DTO;

import java.util.List;

public class HospitalsDTO {
	private int id;
	private String name;
//	private String logo_url;
//	private String theme_color;
	private String address;
	private String phone;
	private String email;
	private String role;
	private boolean isactive;
	private int organization_type_id;
	private List<Integer> specialization_ids;
	
	
	
	public int getOrganization_type_id() {
		return organization_type_id;
	}
	public void setOrganization_type_id(int organization_type_id) {
		this.organization_type_id = organization_type_id;
	}
	public List<Integer> getSpecialization_ids() {
		return specialization_ids;
	}
	public void setSpecialization_ids(List<Integer> specialization_ids) {
		this.specialization_ids = specialization_ids;
	}
	public boolean isIsactive() {
		return isactive;
	}
	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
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
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	
	public HospitalsDTO(int id, String name, String address, String phone, String email, String role, boolean isactive,
			int organization_type_id) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.phone = phone;
		this.email = email;
		this.role = role;
		this.isactive = isactive;
		this.organization_type_id = organization_type_id;
	}
	public HospitalsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
