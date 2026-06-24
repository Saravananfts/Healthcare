package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "role_menus")
public class RoleMenus {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int hospital_id;
	private int role_id;
	private int menu_id;
	private boolean is_active;
	private String created_date;
	private int display_order;
	
	
	public int getDisplay_order() {
		return display_order;
	}
	public void setDisplay_order(int display_order) {
		this.display_order = display_order;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(int hospital_id) {
		this.hospital_id = hospital_id;
	}
	public int getRole_id() {
		return role_id;
	}
	public void setRole_id(int role_id) {
		this.role_id = role_id;
	}
	public int getMenu_id() {
		return menu_id;
	}
	public void setMenu_id(int menu_id) {
		this.menu_id = menu_id;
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
	
	public RoleMenus(int id, int hospital_id, int role_id, int menu_id, boolean is_active, String created_date,
			int display_order) {
		super();
		this.id = id;
		this.hospital_id = hospital_id;
		this.role_id = role_id;
		this.menu_id = menu_id;
		this.is_active = is_active;
		this.created_date = created_date;
		this.display_order = display_order;
	}
	public RoleMenus() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
