package com.HealthCare.DTO;

import java.util.List;
import java.util.Map;

public class MenuDTO {

	private int hospital_id;
	private int role_id;
	private List<Map<String,Object>> menus;
	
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
	public List<Map<String, Object>> getMenus() {
		return menus;
	}
	public void setMenus(List<Map<String, Object>> menus) {
		this.menus = menus;
	}
	public MenuDTO(int hospital_id, int role_id, List<Map<String, Object>> menus) {
		super();
		this.hospital_id = hospital_id;
		this.role_id = role_id;
		this.menus = menus;
	}
	
	public MenuDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
