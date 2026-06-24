package com.HealthCare.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.EntityData;
import com.HealthCare.model.Doctors;
import com.HealthCare.model.Radiologists;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.repository.NursesRepository;
import com.HealthCare.repository.PatientsRepository;
import com.HealthCare.repository.RadiologistsRepository;
import com.HealthCare.repository.ReceptionistRepository;
import com.HealthCare.repository.ScanAssistantsRepository;

@Service
public class FuntionalUtil {
	
	

	public FuntionalUtil() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Autowired
	HospitalsRepository hrepo;
	
	@Autowired
	DoctorsRepository drepo;
	
	@Autowired
	ReceptionistRepository rrepo;
	
	@Autowired
	NursesRepository nrepo;
	
	@Autowired 
	PatientsRepository prepo; 
	
	@Autowired
	RadiologistsRepository rrrepo;
	
	@Autowired
	ScanAssistantsRepository sarepo;
	
	
	public EntityData getHospitalIdDoctorIdByRoleUserId(String role,int user_id) {
		EntityData ed=new EntityData();
		try {
			
						
			if(role.contains("ROLE_CLINIC")) {
				
				ed.setHospital_id(hrepo.getHospitalIdByUserId(user_id));
				
			}else if(role.contains("ROLE_DOCTOR")) {
				
				System.out.println("user_id:"+user_id); 
				
				Doctors doc=drepo.getProfileRequestByUserId(user_id);
				ed.setHospital_id(doc.getHospitalId());
				ed.setDoctor_id(doc.getId());
				
			}else if(role.contains("ROLE_RECEPTION")) {
				
				ed.setHospital_id(rrepo.getProfileReceptionistByUserId(user_id).getHospitalId());
				
			}else if(role.contains("ROLE_NURSE")) {
				System.out.println("nurse_user_id:"+user_id); 
				
					ed.setHospital_id(nrepo.getProfileNursesByUserId(user_id).getHospitalId());
				
			}else if(role.contains("ROLE_PATIENT")){
				
				Integer patient_id=prepo.getPatientIdByUserId(user_id);
				
				ed.setHospital_id(prepo.getHospitalId(patient_id)); 
			}else if(role.contains("ROLE_SRAD")) {
				ed.setCenter_id(rrrepo.getCenterIdByUserId(user_id));
			}else if(role.contains("ROLE_RADASSIST")) {
				ed.setCenter_id(sarepo.getCenterIdByUserId(user_id));
			}
			
//			System.out.println("Hospital id:"+ed.getHospital_id()+ "Doctor_id:"+ed.getDoctor_id());
			
			
		} catch (Exception e) {
			System.out.println("exception at funtion util get hospital id:"+e.getMessage());
		}
		return ed;	
	}
	
	public EntityData getCenterIdByRoleUserId(String role,int user_id) {
		EntityData ed=new EntityData();
		try {
			
						
			if(role.contains("ROLE_SRAD")) {
				
				ed.setCenter_id(rrrepo.getCenterIdByUserId(user_id));
				
			}else if(role.contains("ROLE_RADASSIST")) {
				
				ed.setCenter_id(sarepo.getCenterIdByUserId(user_id));
				
			}
			
			
		} catch (Exception e) {
			System.out.println("exception at funtion util get center id:"+e.getMessage());
		}
		return ed;	
	}
	
}
