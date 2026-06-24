package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.SessionDTO;
import com.HealthCare.service.SessionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "*", maxAge = 3600)  // Allowing all origins is risky. Consider restricting to trusted domains in production.
@RestController
@RequestMapping("/api/v1/session")
public class SessionController {
	
	SessionService sservice;
	
	public SessionController(SessionService sservice) {
		super();
		this.sservice=sservice;
	}
	
	@PostMapping("/update")
	public ResponseEntity<?> updateSession(@RequestBody SessionDTO sdto) {
		//TODO: process POST request
		return sservice.update(sdto);
	}
	
	@GetMapping("/getSessions")
	public List<Map<String, Object>> getSessionList(@RequestParam Integer user_id,Integer doctor_id) {
		return sservice.getSessionsList(user_id,doctor_id);
	}
	
	@GetMapping("/getAppointments")
	public List<Map<String, Object>> getAppointments(@RequestParam Integer user_id,String ap_date,Integer doctor_id) {
		return sservice.getAppointmentSessions(ap_date,user_id,doctor_id);
	}
	
	@GetMapping("/getAppointedPatients")
	public List<Map<String, Object>> getAppointedPatients(@RequestParam Integer user_id,String ap_date,Integer doctor_id,String slot_start,String slot_end) {
		return sservice.getAppointedPatients(ap_date, user_id, doctor_id,slot_start,slot_end);
	}
	
	@GetMapping("/calendarAppointments")
	public List<Map<String, Object>> getCalendarAppointments(@RequestParam Integer user_id, @RequestParam String start_date, @RequestParam String end_date, @RequestParam Integer doctor_id) {
		    return sservice.getCalendarAppointments(user_id, start_date, end_date, doctor_id); 
	}
	
	
	
}
