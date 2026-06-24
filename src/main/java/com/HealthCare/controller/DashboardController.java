package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.service.DashboardService;


@CrossOrigin(origins = "*", maxAge = 3600)  // Allowing all origins is risky. Consider restricting to trusted domains in production.
@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

	DashboardService dservice;
	
	public DashboardController(DashboardService dservice) {
		this.dservice=dservice;
	}
	
	@GetMapping("/getPatientCount")
	public Map<String, Object> getPatientCount(@RequestParam String role,int user_id,String filter_range) {
		return dservice.getDashboardPatientCount(filter_range, role, user_id);
	}
	
	@GetMapping("/getPatientList")
	public List<Map<String, Object>> getPatientList(@RequestParam String role,int user_id,String filter_range,String type) {
		return dservice.getTypeBasedPatientList(filter_range, type, role, user_id);
	}
	
	@GetMapping("/getRevenueCount")
	public Map<String, Object> getRevenueCount(@RequestParam String role,int user_id,String filter_range) {
		return dservice.getDashboardRevenueCount(filter_range, role, user_id);
	}
	 
	@GetMapping("/getRevenueList")
	public List<Map<String, Object>> getRevenueList(@RequestParam String role,int user_id,String filter_range,String type) {
		return dservice.getTypeBasedPaymentList(filter_range, type, role, user_id);
	}
	 
	@GetMapping("/getDoctorRevenue")
	public List<Map<String, Object>> getDoctorRevenue(@RequestParam String role,int user_id,String filter_range) {
		return dservice.getRevenueBasedDoctor(filter_range, role, user_id);
	}
	
	@GetMapping("/getRevenueByPaymentmode")
	public Map<String, Object> getRevenueByPaymentmode(@RequestParam String role,int user_id,String filter_range) {
		return dservice.getRevenueByPaymentMode(filter_range, role, user_id);
	}
	
	
	
	
	
	
	
	
	
	
}
