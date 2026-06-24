package com.HealthCare.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.HealthCare.DTO.TemplateDTO;

public interface TemplateService {
	
	ResponseEntity<?> createTemplate(TemplateDTO tdto);
	
	ResponseEntity<?> updateTemplate(TemplateDTO tdto);
	
	List<Map<String, Object>> getTemplate(int user_id);
	
	List<Map<String, Object>> getActiveTemplateList(int user_id);
	
	List<Map<String, Object>> getMedications(int template_id);
	
	
}
