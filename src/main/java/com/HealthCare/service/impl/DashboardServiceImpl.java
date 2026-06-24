package com.HealthCare.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.EntityData;
import com.HealthCare.comm.DateRangeUtil;
import com.HealthCare.model.Doctors;
import com.HealthCare.repository.BillingRepository;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.repository.PatientsRepository;
import com.HealthCare.repository.ReceptionistRepository;
import com.HealthCare.service.DashboardService;
import com.HealthCare.service.FuntionalUtil; 
  
@Service
public class DashboardServiceImpl implements DashboardService{

	@Autowired
	HospitalsRepository hrepo;
	
	@Autowired
	DoctorsRepository drepo;
	
	@Autowired
	ReceptionistRepository rrepo;
	 
	@Autowired
	PatientsRepository prepo;
	
	@Autowired
	BillingRepository brepo;  
	
	@Autowired
	FuntionalUtil funcUtil;
	
	@Override
	public Map<String, Object> getDashboardPatientCount(String filter_range,String role,int user_id) {

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		String[] range = DateRangeUtil.getDateRange(filter_range); 

		String fromDate = range[0];
		String toDate   = range[1];
		
		return prepo.getDashboardPatientCount(fromDate, toDate, ed.getHospital_id(), ed.getDoctor_id());
		
	}

	@Override
	public List<Map<String, Object>> getTypeBasedPatientList(String filter_range, String filter_type, String role,
			int user_id) {
		
		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		String[] range = DateRangeUtil.getDateRange(filter_range);

		String fromDate = range[0];
		String toDate   = range[1];
		
		return prepo.getDashboardPatientList(fromDate, toDate, ed.getHospital_id(), ed.getDoctor_id(), filter_type);
		
	} 

	@Override
	public Map<String, Object> getDashboardRevenueCount(String filter_range, String role, int user_id) {
		
		System.out.println("role:"+role);
		
		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		String[] range = DateRangeUtil.getDateRange(filter_range);

		String fromDate = range[0];
		String toDate   = range[1];
		System.out.println("fromdate:"+fromDate+" todate:"+toDate);
		return brepo.getDashboardRevenueCount(fromDate, toDate, ed.getHospital_id(), ed.getDoctor_id());
	}
 
	@Override
	public List<Map<String, Object>> getTypeBasedPaymentList(String filter_range, String filter_type, String role,
			int user_id) {
		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		 		
		String[] range = DateRangeUtil.getDateRange(filter_range);

		String fromDate = range[0];
		String toDate   = range[1];
		
		System.out.println("from:"+fromDate+" to:"+toDate); 
		
		return brepo.getDashboardRevenueList(fromDate, toDate, ed.getHospital_id(), ed.getDoctor_id(),filter_type);
	}

	@Override
	public List<Map<String, Object>> getRevenueBasedDoctor(String filter_range, String role, int user_id) {
		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		String[] range = DateRangeUtil.getDateRange(filter_range);

		String fromDate = range[0];
		String toDate   = range[1];
		
		System.out.print("from:"+fromDate+" to:"+toDate);
		
		return brepo.getDashboardRevenueByDoctor(fromDate, toDate, ed.getHospital_id());
	}

	@Override
	public Map<String, Object> getRevenueByPaymentMode(String filter_range, String role, int user_id) {
		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		String[] range = DateRangeUtil.getDateRange(filter_range);

		String fromDate = range[0];
		String toDate   = range[1];
		
		return brepo.getRevenueByPaymentMode(fromDate, toDate, ed.getHospital_id());
		
	}

	
	
}
