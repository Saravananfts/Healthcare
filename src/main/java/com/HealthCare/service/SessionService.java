package com.HealthCare.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.HealthCare.DTO.SessionDTO;

public interface SessionService {

	ResponseEntity<?> update(SessionDTO sdto);
	
	List<Map<String, Object>> getSessionsList(int user_id,int doctor_id);
	
	List<Map<String, Object>> getAppointmentSessions(String ap_date,int user_id,int doctor_id);
	
	List<Map<String, Object>> getAppointedPatients(String ap_date,int user_id,int doctor_id,String slot_start,String slot_end);
	
	List<Map<String, Object>> getCalendarAppointments(int user_id,String slot_start,String slot_end,int doctor_id);
	
}
