package com.HealthCare.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.HealthCare.DTO.HospitalsDTO;
import com.HealthCare.DTO.StaffDTO;
import com.HealthCare.request.DoctorProfileRequest;

public interface ProfileService {

	ResponseEntity<?> createDoctorProfile(DoctorProfileRequest dpobj);
	
	ResponseEntity<?> createReceptionistProfile(DoctorProfileRequest dpobj);
	
	ResponseEntity<?> createTokenistProfile(DoctorProfileRequest dpobj);
	
	ResponseEntity<?> createHospitalProfile(HospitalsDTO hdto);
		
	ResponseEntity<?> editHospitalProfile(HospitalsDTO hdto);
 	
	DoctorProfileRequest getProfileByUserIdDoctor(Integer user_id,String role);
	 
	DoctorProfileRequest getProfileByUserIdReception(Integer user_id,String role);
	
	List<Map<String,Object>> getSpecializationList(int qualificationId);
	
	List<Map<String, Object>> getQualificationList(String role);
	//List<Map<String, Object>> getQualificationList(int specializationId);
	
	ResponseEntity<?> editDoctorProfile(DoctorProfileRequest dpobj);
	
	ResponseEntity<?> editReceptionProfile(DoctorProfileRequest dpobj);
	
	ResponseEntity<?> editTokenistProfile(DoctorProfileRequest dpobj);
	
	List<Map<String, Object>> getHospitals();
	
	List<Map<String, Object>> getHospitalsByUserId(Integer user_id);
	
	List<Map<String,Object>> getStaff(int user_id);
	
	List<Map<String,Object>> getCentersStaff(int center_id);
	
	ResponseEntity<?> createStaff(StaffDTO sdto);
	
	List<Map<String, Object>> getRoles();
	
	List<Map<String, Object>> getStaffRoles();
	
	List<Map<String, Object>> getDoctors(Integer user_id,Integer specialization_id);
	
	List<Map<String, Object>> getOrganizationType();

	ResponseEntity<?> createNursesProfile(DoctorProfileRequest npobj);

	ResponseEntity<?> editNursesProfile(DoctorProfileRequest n);

	DoctorProfileRequest getProfileByUserIdNurse(Integer user_id, String role);
	
	DoctorProfileRequest getProfileByUserIdNTokenist(Integer user_id, String role);

	List<Map<String, Object>> getHospitalSpecializations(int hospital_id);

	

	
	
	
		
}
