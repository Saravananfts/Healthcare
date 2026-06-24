package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.DentalProcedureDTO;
import com.HealthCare.DTO.EncounterDTO;
import com.HealthCare.DTO.PricingDTO;
import com.HealthCare.service.DentalService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/dental")
public class DentalController {

	private final DentalService dentalService;

	public DentalController(DentalService dentalService) {
		this.dentalService = dentalService;
	}

	// Procedures master
	@GetMapping("/procedures")
	public List<Map<String, Object>> getProcedures(@RequestParam int user_id) {
		return dentalService.getProcedures(user_id);
	}

	@PostMapping("/procedures/create")
	public ResponseEntity<?> createProcedure(@Valid @RequestBody DentalProcedureDTO dto) {
		return dentalService.createProcedure(dto);
	}

	@GetMapping("/teeth")
	public ResponseEntity<?> getTeeth(@RequestParam int patient_id) {
		return dentalService.getTeeth(patient_id);
	}

	// Procedure records
	@PostMapping("/recordProcedure")
	public ResponseEntity<?> recordToothProcedure(@Valid @RequestBody EncounterDTO dto) {
		return dentalService.recordToothProcedure(dto);
	}
	
	@GetMapping("/getAllProcedures")
	public List<Map<String, Object>> getAllProcedures(@RequestParam int patient_id) {
		return dentalService.getAllProcedures(patient_id);
	}
	
	@GetMapping("/getTeethProcedures")
	public List<Map<String, Object>> getTeethProcedures(@RequestParam int patient_id,@RequestParam int teeth_id) {
		return dentalService.getTeethProcedures(patient_id, teeth_id);
	}
		
	@GetMapping("/getEncounterObj")
	public Map<String, Object> getEncounterObj(@RequestParam int encounter_id,@RequestParam int patient_id) {
		return dentalService.getEncounterObj(patient_id,encounter_id);
	}
	
	@GetMapping("/getEncounters")
	public List<Map<String, Object>> getEncounters(@RequestParam int patient_id){
		return dentalService.getEncounters(patient_id);
	}

	@GetMapping("/getPatientProcedures")
	public List<Map<String, Object>> getProcedureHistory(@RequestParam int encounter_id, @RequestParam int patient_id) {
		return dentalService.getProcedureHistory(patient_id,encounter_id);
	}
	
	@GetMapping("/getPricing")
	public List<Map<String, Object>> getPricing(@RequestParam int user_id,@RequestParam String role){
		return dentalService.getPricing(user_id,role);
	}
	
	@PostMapping("/updatePricing")
	public ResponseEntity<?> updatePricing(@RequestBody PricingDTO pdto) {
		return dentalService.updatePricing(pdto);
	}
	
	@PostMapping("/updateProcedure") 
	public ResponseEntity<?> updateProcedure(@RequestParam int id,
	        @RequestParam int patient_id, 
	        @RequestParam String status,
	        @RequestParam(required = false) String planned_date,
	        @RequestParam(required = false) String completed_date) {
		//TODO: process POST request
		
		return dentalService.updateProcedure(id, patient_id, status, planned_date, completed_date);
	}
	
	@GetMapping("/getAllPatientEncounters")
	public List<Map<String, Object>> getEncounterDetailsListByPatientId(@RequestParam int patient_id) {
		return dentalService.getEncounterDetailsListByPatientId(patient_id);
	}
	
}
