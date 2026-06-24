package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.TemplateDTO;
import com.HealthCare.service.TemplateService;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@CrossOrigin(origins = "*", maxAge = 3600)  // Allowing all origins is risky. Consider restricting to trusted domains in production.
@RestController
@RequestMapping("/api/v1/template")
public class TemplateController {
   
	TemplateService tservice;
	
	public TemplateController(TemplateService tservice) {
		super();
		this.tservice=tservice;
		
	}
	 
	@PostMapping("/create")
	public ResponseEntity<?> createTemplate(@RequestBody TemplateDTO tdto) {
		System.out.print("create");
		return tservice.createTemplate(tdto);
	} 
	
	@PostMapping("/update")
	public ResponseEntity<?> updateTemplate(@RequestBody TemplateDTO tdto) {
		return tservice.updateTemplate(tdto);
	}
	
	@GetMapping("/getTemplates")
	public List<Map<String, Object>> getTemplateList(@RequestParam int user_id) {
		return tservice.getTemplate(user_id);
	} 
	
	@GetMapping("/getActiveTemplates")
	public List<Map<String, Object>> getActiveTemplateList(@RequestParam int user_id) {
		return tservice.getActiveTemplateList(user_id);
	}
	
	@GetMapping("/getMedicines")
	public List<Map<String, Object>> getMedicines(@RequestParam int template_id) {
		return tservice.getMedications(template_id);
	}
	
	
	
	
}
