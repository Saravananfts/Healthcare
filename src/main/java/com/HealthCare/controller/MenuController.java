package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.MenuDTO;
import com.HealthCare.DTO.UserMenuDTO;
import com.HealthCare.service.MenuService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;

 

@CrossOrigin(origins = "*", maxAge = 3600)  // Allowing all origins is risky. Consider restricting to trusted domains in production.
@RestController
@RequestMapping("/api/v1/menu")
public class MenuController {

	MenuService mservice;
	
	public MenuController(MenuService mservice) {
		this.mservice=mservice;
	}
	 
	@PostMapping("/update")
	public ResponseEntity<?> updateMenus(@RequestBody MenuDTO mobj) {
		return mservice.updateMenus(mobj);
	}
	
	@GetMapping("/getMasterMenus")
	public List<Map<String, Object>> getMasterMenus(@Valid @RequestParam Integer role_id) {
		return mservice.getMasterMenus(role_id);
	}
	
	@GetMapping("/getRoleMenu")
	public List<Map<String, Object>> getRoleMenu(@Valid @RequestParam String role,Integer user_id) {
		return mservice.getRoleMenus(user_id, role);
	}
	
	@GetMapping("/getUpdatedMenu")
	public List<Map<String, Object>> getUpdatedMenu(@Valid @RequestParam int role_id,int hospital_id) {
		return mservice.getUpdatedMenu(role_id, hospital_id);
	}
	
	@PostMapping("/updateUserMenu")
	public ResponseEntity<?> updateUserMenu( @RequestBody UserMenuDTO mobj) {
	    return mservice.updateUserMenus(mobj);
	}
	
	@GetMapping("/getUserMenu")
	public List<Map<String,Object>> getUserMenu( @RequestParam Integer user_id) {	       
	    return mservice.getUserMenus(user_id);
	}
	@GetMapping("/getUpdatedUserMenu")
	public List<Map<String,Object>> getUpdatedUserMenu(@RequestParam Integer user_id) {	        
	    return mservice.getUpdatedUserMenu(user_id);
	}
	
	
	
	
	
}
