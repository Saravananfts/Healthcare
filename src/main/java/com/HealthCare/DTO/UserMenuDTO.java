package com.HealthCare.DTO;

import java.util.List;
import java.util.Map;

public class UserMenuDTO {
	
	private Integer user_id;

    private List<Map<String,Object>> menus;

	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}

	public List<Map<String, Object>> getMenus() {
		return menus;
	}

	public void setMenus(List<Map<String, Object>> menus) {
		this.menus = menus;
	}

	public UserMenuDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

}
