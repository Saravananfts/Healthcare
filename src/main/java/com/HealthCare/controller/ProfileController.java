package com.HealthCare.controller;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.http.HttpHeaders; 
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.HospitalsDTO;
import com.HealthCare.DTO.InquiryDTO;
import com.HealthCare.DTO.StaffDTO;
import com.HealthCare.request.DoctorProfileRequest;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.ProfileService;

import lombok.Getter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@CrossOrigin(origins = "*", maxAge = 3600)  // Allowing all origins is risky. Consider restricting to trusted domains in production.
@RestController
@RequestMapping("/api/v1/profile") 
public class ProfileController {
	
	ProfileService pservice;

	public ProfileController(ProfileService pservice) {
		super();
		this.pservice=pservice; 
	}

	@PostMapping("/createHospital")
	public ResponseEntity<?> createHospital(@Valid @RequestBody HospitalsDTO hdto){
		return pservice.createHospitalProfile(hdto);
	}
	
	@PostMapping("editHospital")
	public ResponseEntity<?> editHospital(@Valid @RequestBody HospitalsDTO hdto){
		return pservice.editHospitalProfile(hdto);
	}
	 
	@PostMapping("/createStaff")
	public ResponseEntity<?> createStaff(@Valid @RequestBody StaffDTO sdto){
		return pservice.createStaff(sdto);
	}
	
	@GetMapping("/getRoles")
	public List<Map<String, Object>> getRoles(@RequestParam String role) {
		return pservice.getRoles();
	}
	
	@GetMapping("/getStaffRoles")
	public List<Map<String, Object>> getStaffRoles(@RequestParam String role) {
		return pservice.getStaffRoles(); 
	}
	
	
	@PostMapping("/create")
	public ResponseEntity<?> createProfile(@Valid @RequestBody DoctorProfileRequest dpr){
		try {
			
			if(dpr.isIs_profile()==true) {
				System.out.println("edit:"+dpr.getRole());
				
				if(dpr.getRole().contains("ROLE_DOCTOR")){
					return pservice.editDoctorProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_RECEPTION")){
					return pservice.editReceptionProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_NURSE")){
					return pservice.editNursesProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_CLINIC")){
					// Allow admin to edit doctor profile (e.g., consultation_fee)
					return pservice.editDoctorProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_TOKENOP")) {
					return pservice.editTokenistProfile(dpr);
				
	
				}
			}else {
				System.out.println("create:"+dpr.getRole());
				
				if(dpr.getRole().contains("ROLE_DOCTOR")){
					return pservice.createDoctorProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_RECEPTION")){
					return pservice.createReceptionistProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_NURSE")){
					return pservice.createNursesProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_TOKENOP")) {
					return pservice.createTokenistProfile(dpr);
				}else if(dpr.getRole().contains("ROLE_ADMIN")){
					
				}
			}
			
			return ResponseEntity.ok(new MessageResponse("profile updation terminated!"));
		} catch (Exception e) {
			System.out.print("exception at create profile:"+e.getMessage());
		}
		return null;
		
	}
	
	
	
	@PostMapping("/edit")
	public String postMethodName(@RequestBody String entity) {
		//TODO: process POST request
		
		return entity;
	}
	
	@GetMapping("/getSpecializationList")
	public List<Map<String,Object>> getSpecializationList(@RequestParam int qualificationId) {
		return pservice.getSpecializationList(qualificationId);
	}

	@GetMapping("/getHospitalSpecializations")
	public List<Map<String, Object>> getHospitalSpecializations(@RequestParam int hospital_id) {
		return pservice.getHospitalSpecializations(hospital_id);
	}
	
	@GetMapping("/getHospitals")
	public List<Map<String,Object>> getHospitals(@RequestParam String role,Integer user_id) {
	
		if(role.contains("ROLE_ADMIN")) {
			return pservice.getHospitals();
		}else {
			return pservice.getHospitalsByUserId(user_id);
		}
		
	}
	
	@GetMapping("/getStaffList")
	public List<Map<String,Object>> getDoctors(@RequestParam String role,Integer user_id) {
		if(role.contains("ROLE_ADMIN")) {
			return pservice.getStaff(user_id);
		}
		return null;
	}
	
	@GetMapping("/getCentersStaff")
	public List<Map<String,Object>> getCentersStaff(@RequestParam int center_id) {
		return pservice.getCentersStaff(center_id);
	}
	
	
	
	@GetMapping("/getQualificationList")
	public List<Map<String,Object>> getQualificationList(@Valid @RequestParam("role") String role) {
		return pservice.getQualificationList(role);
	}
	
	/*@GetMapping("/getQualificationList")
	public List<Map<String,Object>> getQualificationList( @RequestParam int specializationId) {	       
	    return pservice.getQualificationList(specializationId);
	}*/
	
	
	
	@GetMapping("/getProfile")
	public DoctorProfileRequest getProfileByEmailRole(@Valid @RequestParam("user_id") Integer user_id,@Valid @RequestParam("role") String role) {
		
		DoctorProfileRequest dobj=new DoctorProfileRequest();
		try {
			
			if(role.contains("ROLE_DOCTOR")){
				return pservice.getProfileByUserIdDoctor(user_id,role);
			}else if(role.contains("ROLE_RECEPTION")){
				return pservice.getProfileByUserIdReception(user_id,role);
			}else if(role.contains("ROLE_NURSE")){
				return pservice.getProfileByUserIdNurse(user_id,role);
			}else if(role.contains("ROLE_TOKENOP")){
				return pservice.getProfileByUserIdNTokenist(user_id,role);	
			}else if(role.contains("ROLE_ADMIN")){
//				
			}else if(role.contains("ROLE_CLINIC")){
				// Allow admin to fetch doctor profile by user_id
				return pservice.getProfileByUserIdDoctor(user_id,role);
			}
			
			
		} catch (Exception e) {
			System.out.print("Exception at getProfile:"+e.getMessage());
		}
		
		return dobj;
	}
	
	@GetMapping("/getDoctors")
	public List<Map<String, Object>> getDoctorsByHospital(@Valid @RequestParam String role,Integer user_id,Integer specialization_id) {
			return pservice.getDoctors(user_id,specialization_id);
	}
	 
	@GetMapping("/getOrganizationType")
	public List<Map<String, Object>> getOrganizationType() {
		return pservice.getOrganizationType();
	} 
	
	
//	@PostMapping("/book")
//	public ResponseEntity<?> book(@RequestBody InquiryDTO iobj) {
//		//TODO: process POST request
//		
//		return iobj;
//	}
	
	
	
	
	
	
}
