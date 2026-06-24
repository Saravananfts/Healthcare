package com.HealthCare.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.HealthCare.DTO.MenuDTO;
import com.HealthCare.DTO.UserMenuDTO;

public interface MenuService {

	ResponseEntity<?> updateMenus(MenuDTO mobj);
	
	List<Map<String, Object>> getMasterMenus(Integer role_id);
	
	List<Map<String, Object>> getRoleMenus(int user_id,String role);
	
	List<Map<String, Object>> getUpdatedMenu(int role_id,int hospital_id);

	ResponseEntity<?> updateUserMenus(UserMenuDTO mobj);

	List<Map<String, Object>> getUserMenus(Integer user_id);

	List<Map<String, Object>> getUpdatedUserMenu(Integer user_id);
	
}
