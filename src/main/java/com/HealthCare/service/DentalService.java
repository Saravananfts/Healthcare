package com.HealthCare.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.HealthCare.DTO.DentalProcedureDTO;
import com.HealthCare.DTO.EncounterDTO;
import com.HealthCare.DTO.PricingDTO;

public interface DentalService {

	List<Map<String, Object>> getProcedures(int user_id);

	ResponseEntity<?> createProcedure(DentalProcedureDTO dto);

	ResponseEntity<?> getTeeth(int patient_id);

	ResponseEntity<?> recordToothProcedure(EncounterDTO dto);
	
	List<Map<String, Object>> getAllProcedures(int patient_id);
	
	List<Map<String, Object>> getTeethProcedures(int patient_id,int teeth_id);

	List<Map<String, Object>> getProcedureHistory(int patient_id,int encounter_id);
	
	Map<String, Object> getEncounterObj(int patient_id,int encounter_id);
	
	List<Map<String, Object>> getEncounters(int patient_id);
	
	List<Map<String, Object>> getPricing(int user_id,String role);
	
	ResponseEntity<?> updatePricing(PricingDTO pdto);
	
    ResponseEntity<?> updateProcedure(int id, int patient_id, String status,
            String planned_date, String completed_date);
    
    List<Map<String, Object>> getEncounterDetailsListByPatientId(int patientId);
}
