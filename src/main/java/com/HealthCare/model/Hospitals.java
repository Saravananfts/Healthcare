package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="hospitals")
public class Hospitals {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String logo_url;
	private String theme_color;
	private String email;
	private String phone;
	private String address;
	private boolean isactive;
	private int user_id;
	private int organization_type_id;
	
	
	
	public int getOrganization_type_id() {
		return organization_type_id;
	}
	public void setOrganization_type_id(int organization_type_id) {
		this.organization_type_id = organization_type_id;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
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
	public String getLogo_url() {
		return logo_url;
	}
	public void setLogo_url(String logo_url) {
		this.logo_url = logo_url;
	}
	public String getTheme_color() {
		return theme_color;
	}
	public void setTheme_color(String theme_color) {
		this.theme_color = theme_color;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
	public Hospitals(int id, String name, String logo_url, String theme_color, String email, String phone,
			String address, boolean isactive, int user_id, int organization_type_id) {
		super();
		this.id = id;
		this.name = name;
		this.logo_url = logo_url;
		this.theme_color = theme_color;
		this.email = email;
		this.phone = phone;
		this.address = address;
		this.isactive = isactive;
		this.user_id = user_id;
		this.organization_type_id = organization_type_id;
	}
	public Hospitals() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
