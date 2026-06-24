package com.HealthCare.service;

import java.util.List;
import java.util.Map;

public interface DashboardService {
	
	Map<String, Object> getDashboardPatientCount(String filter_range,String role,int user_id);
	
	List<Map<String, Object>> getTypeBasedPatientList(String filter_range,String filter_type,String role,int user_id);
	
	Map<String, Object> getDashboardRevenueCount(String filter_range,String role,int user_id);
	
	List<Map<String, Object>> getTypeBasedPaymentList(String filter_range,String filter_type,String role,int user_id);
	
	List<Map<String, Object>> getRevenueBasedDoctor(String filter_range,String role,int user_id);
	
	Map<String, Object> getRevenueByPaymentMode(String filter_range,String role,int user_id);
}
