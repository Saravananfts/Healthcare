package com.HealthCare.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.HospitalsDTO;
import com.HealthCare.DTO.StaffDTO;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.Doctors;
import com.HealthCare.model.ERole;
import com.HealthCare.model.Hospitals;
import com.HealthCare.model.Nurses;
import com.HealthCare.model.Radiologists;
import com.HealthCare.model.Receptionist;
import com.HealthCare.model.Role;
import com.HealthCare.model.ScanAssistants;
import com.HealthCare.model.Tokenist;
import com.HealthCare.model.User;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.repository.NursesRepository;
import com.HealthCare.repository.OrganizationTypeRepository;
import com.HealthCare.repository.ProcedurePricingRepository;
import com.HealthCare.repository.QualificationMasterRepository;
import com.HealthCare.repository.RadiologistsRepository;
import com.HealthCare.repository.ReceptionistRepository;
import com.HealthCare.repository.HospitalSpecializationsRepository;
import com.HealthCare.repository.RoleMenusRepository;
import com.HealthCare.repository.RoleRepository;
import com.HealthCare.repository.ScanAssistantsRepository;
import com.HealthCare.repository.SpecializationMasterRepository;
import com.HealthCare.repository.TokenistRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.request.DoctorProfileRequest;
import com.HealthCare.request.SignupRequest;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.FuntionalUtil;
import com.HealthCare.service.ProfileService;

@Service
public class ProfileServiceImpl implements ProfileService{
 
	@Autowired 
	DoctorsRepository doctorRepository;
	
	@Autowired
	ReceptionistRepository recepRepo; 
	
	@Autowired
	SpecializationMasterRepository smrepo;
	 
	@Autowired
	QualificationMasterRepository qmrepo;
	 
	@Autowired
	HospitalsRepository hrepo;
	
	@Autowired
	UserRepository userRepository; 
	 
	@Autowired 
	RoleRepository roleRepository;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	OrganizationTypeRepository orepo;
	
	@Autowired
	RoleMenusRepository rrepo;
	
	@Autowired
	FuntionalUtil funcUtil;
	
	@Autowired
	NursesRepository nurseRepo;
	
	@Autowired
	HospitalSpecializationsRepository hsrepo;

	@Autowired
	ProcedurePricingRepository pprepo;
	
	@Autowired
	RadiologistsRepository rrrepo;
	
	@Autowired
	ScanAssistantsRepository sarepo;
	
	@Autowired
	TokenistRepository tkoprepo;	

	@Autowired
	SimpMessagingTemplate messagingTemplate;
	
	@Override
	public ResponseEntity<?> createDoctorProfile(DoctorProfileRequest dpobj) {
		// TODO Auto-generated method stub
		
		System.out.print("new---------:"+dpobj.getEmail());
		
		if(doctorRepository.existsByEmail(dpobj.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The MailId is already in use!"));
		}
		
		if(doctorRepository.existsByPhone(dpobj.getPhone())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Contact Number is already in use!"));
		}
		
		if(doctorRepository.existsByRegistrationNumber(dpobj.getRegister_number())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Register Number is already in use!"));
		}
		
		String currentdatetime = Dateformat.getCurrentDatetime();
		Doctors dobj=new Doctors();
		
		dobj.setUserId(dpobj.getUser_id());
		dobj.setHospitalId(dpobj.getHospital_id());
		dobj.setFirst_name(dpobj.getFirst_name());
		dobj.setLast_name(dpobj.getLast_name());
		dobj.setPhone(dpobj.getPhone());
		dobj.setEmail(dpobj.getEmail());
		// Treat 0 as "not provided" to avoid FK violations (NULL is allowed in DB).
		dobj.setSpecialization_id(dpobj.getSpecialization_id() <= 0 ? null : dpobj.getSpecialization_id());
		dobj.setExperience(dpobj.getExperience());
		dobj.setConsultation_fee(dpobj.getConsultation_fee());
		// Treat 0 as "not provided" to avoid FK violations (NULL is allowed in DB).
		dobj.setQualification_id(dpobj.getQualification_id() <= 0 ? null : dpobj.getQualification_id());
		dobj.setRegistrationNumber(dpobj.getRegister_number());
		dobj.setAvailable_from(dpobj.getAvailable_from());
		dobj.setAvailable_to(dpobj.getAvailable_to());
		dobj.setCreated_at(currentdatetime);
		dobj.setUpdated_at(currentdatetime);
		dobj.setIs_profile(true);
		dobj.setIs_prepaid(dpobj.isIs_prepaid());
		dobj.setInc_gst(dpobj.isInc_gst());
		
		doctorRepository.save(dobj);
		
		return ResponseEntity.ok(new MessageResponse("Doctor profile updated successfully!"));

	}

	@Override
	public ResponseEntity<?> createReceptionistProfile(DoctorProfileRequest dpobj) {
		
		if(recepRepo.existsByEmail(dpobj.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The MailId is already in use!"));
		}
		
		if(recepRepo.existsByPhone(dpobj.getPhone())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Contact Number is already in use!"));
		} 
		 
		String currentdatetime = Dateformat.getCurrentDatetime();
		
		Receptionist robj=new Receptionist();
		
		robj.setUserId(dpobj.getUser_id()); 
		robj.setHospitalId(dpobj.getHospital_id());
		robj.setFirst_name(dpobj.getFirst_name());
		robj.setLast_name(dpobj.getLast_name());
		robj.setEmail(dpobj.getEmail());
		robj.setPhone(dpobj.getPhone());
//		robj.setDepartment("");
		robj.setCreated_at(currentdatetime);
		robj.setUpdated_at(currentdatetime);
		robj.setIs_profile(true);
		
		recepRepo.save(robj);
		
		return ResponseEntity.ok(new MessageResponse("Receptionist profile updated successfully!"));
	}
	
	@Override
	public ResponseEntity<?> createTokenistProfile(DoctorProfileRequest dpobj) {

	    if (tkoprepo.existsByEmail(dpobj.getEmail())) {
	        return ResponseEntity.badRequest()
	                .body(new MessageResponse("The MailId is already in use!"));
	    }

	    if (tkoprepo.existsByPhone(dpobj.getPhone())) {
	        return ResponseEntity.badRequest()
	                .body(new MessageResponse("The Contact Number is already in use!"));
	    }

	    String currentdatetime = Dateformat.getCurrentDatetime();

	    Tokenist tobj = new Tokenist();

	    tobj.setUserId(dpobj.getUser_id());
	    tobj.setHospitalId(dpobj.getHospital_id());
	    tobj.setFirst_name(dpobj.getFirst_name());
	    tobj.setLast_name(dpobj.getLast_name());
	    tobj.setEmail(dpobj.getEmail());
	    tobj.setPhone(dpobj.getPhone());
	    //tobj.setDepartment(dpobj.getDepartment());

	    tobj.setCreated_at(currentdatetime);
	    tobj.setUpdated_at(currentdatetime);
	    tobj.setIs_profile(true);

	    tkoprepo.save(tobj);

	    return ResponseEntity.ok(
	            new MessageResponse("Tokenist profile created successfully!")
	    );
	}

	@Override
	public DoctorProfileRequest getProfileByUserIdDoctor(Integer user_id,String role) {
		DoctorProfileRequest dobj=new DoctorProfileRequest();
		try {
			 
			Doctors d=doctorRepository.getProfileRequestByUserId(user_id);
			
			dobj.setUser_id(d.getUserId());
			dobj.setHospital_id(d.getHospitalId());
			dobj.setFirst_name(d.getFirst_name());
			dobj.setLast_name(d.getLast_name());
			dobj.setPhone(d.getPhone());
			dobj.setEmail(d.getEmail());
			dobj.setSpecialization_id(d.getSpecialization_id());
			dobj.setExperience(d.getExperience());
			dobj.setConsultation_fee(d.getConsultation_fee());
			dobj.setQualification_id(d.getQualification_id());
			dobj.setRegister_number(d.getRegistrationNumber());
			dobj.setAvailable_from(d.getAvailable_from());
			dobj.setAvailable_to(d.getAvailable_to());
			dobj.setIs_profile(d.isIs_profile());
			dobj.setRole(role);
			dobj.setIs_prepaid(d.isIs_prepaid());
			dobj.setInc_gst(d.isInc_gst());
			
		} catch (Exception e) {
			System.out.print("Exception at get profile Doctor:"+e.getMessage());
		}
		
		return dobj;
	}

	@Override
	public DoctorProfileRequest getProfileByUserIdReception(Integer user_id,String role) {
		DoctorProfileRequest robj=new DoctorProfileRequest();
		try {
			
			Receptionist r=recepRepo.getProfileReceptionistByUserId(user_id);
			
			robj.setUser_id(r.getUserId());
			robj.setHospital_id(r.getHospitalId());
			robj.setFirst_name(r.getFirst_name());
			robj.setLast_name(r.getLast_name());
			robj.setEmail(r.getEmail());
			robj.setPhone(r.getPhone());
			robj.setIs_profile(r.isIs_profile());
			robj.setRole(role);
			
		} catch (Exception e) {
			System.out.print("Exception at get profile Reception:"+e.getMessage());
		}
		
		return robj;
	}
	
	@Override
	public DoctorProfileRequest getProfileByUserIdNTokenist(Integer user_id,String role) {
		DoctorProfileRequest robj=new DoctorProfileRequest();
		try {
			
			Tokenist r=tkoprepo.getProfileTokenistByUserId(user_id);
			
			robj.setUser_id(r.getUserId());
			robj.setHospital_id(r.getHospitalId());
			robj.setFirst_name(r.getFirst_name());
			robj.setLast_name(r.getLast_name());
			robj.setEmail(r.getEmail());
			robj.setPhone(r.getPhone());
			robj.setIs_profile(r.isIs_profile());
			robj.setRole(role);
			
		} catch (Exception e) {
			System.out.print("Exception at get profile Reception:"+e.getMessage());
		}
		
		return robj;
	}

	@Override
	public List<Map<String, Object>> getSpecializationList(int qualificationId) {
		
		return smrepo.getSpecializationList(qualificationId);
		
	}

	@Override
	public List<Map<String, Object>> getQualificationList(String role) {
	    return qmrepo.getQualificationList(role);
	}
	
	/*@Override
	public List<Map<String, Object>> getQualificationList(int specializationId) {
	    return qmrepo.getQualificationList(specializationId);
	}*/

	@Override
	public ResponseEntity<?> editDoctorProfile(DoctorProfileRequest d) {

		doctorRepository.updateDoctorsProfileByUserId(d.getFirst_name(), d.getLast_name(), d.getPhone(), d.getSpecialization_id(),d.getExperience(),d.getConsultation_fee(),d.getQualification_id(), d.getRegister_number(), d.getAvailable_from(), d.getAvailable_to(),d.isIs_prepaid(),d.isInc_gst(),d.getUser_id());
		
		return ResponseEntity.ok(new MessageResponse("Doctor profile updated successfully!"));
	}

	@Override
	public ResponseEntity<?> editReceptionProfile(DoctorProfileRequest r) {
		
		Receptionist robj=new Receptionist();
				
		recepRepo.updateReceptionistProfile(r.getFirst_name(), r.getLast_name(), r.getPhone(), r.getUser_id());
		
		return ResponseEntity.ok(new MessageResponse("Receptionist profile updated successfully!"));
	}
	
	@Override
	public ResponseEntity<?> editTokenistProfile(DoctorProfileRequest r) {
		
		Tokenist robj=new Tokenist();
				
		tkoprepo.updateTokenistProfile(r.getFirst_name(), r.getLast_name(), r.getPhone(), r.getUser_id());
		
		return ResponseEntity.ok(new MessageResponse("Tokenist profile updated successfully!"));
	}

	@Override
	public ResponseEntity<?> createHospitalProfile(HospitalsDTO hdto) {
	
		if(hrepo.existsByPhone(hdto.getPhone())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Mobile Number Already Exist!"));
		}
		
		if(hrepo.existsByEmail(hdto.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Email Already Exist!"));
		}
		
		SignupRequest sobj=new SignupRequest();
		sobj.setUsername(hdto.getEmail());
		sobj.setPassword(hdto.getPhone());
		sobj.setEmail(hdto.getEmail());
		
		System.out.println("done------");
		
		String responce=signup(sobj,"ROLE_CLINIC");
		
		System.out.println("done---nxt---");
		
		if(responce.contains("success")) {
			
			int user_id=userRepository.getUserIdByEmail(hdto.getEmail());
			
			Hospitals h=new Hospitals();
			h.setUser_id(user_id);
			h.setName(hdto.getName());
			h.setPhone(hdto.getPhone());
			h.setEmail(hdto.getEmail());
			h.setAddress(hdto.getAddress());
			h.setOrganization_type_id(hdto.getOrganization_type_id());
			h.setIsactive(true);
			
			hrepo.save(h);

			// Save selected clinic specializations (multi-select)
			if (hdto.getSpecialization_ids() != null) {
				for (Integer specId : hdto.getSpecialization_ids()) {
					if (specId == null || specId <= 0) continue;
					try {
						hsrepo.insertIgnore(h.getId(), specId);
					} catch (Exception e) {
						System.out.println("Exception at hospital specializations:" + e.getMessage());
					}
				}
			}
			
			//add menus			
			Integer role_id=roleRepository.getRoleIdByRoleName("ROLE_CLINIC");
			try {
				//delete old list by hospital id and role id
				rrepo.deleteByHospitalIdRoleId(h.getId(), role_id);
				
				rrepo.syncRoleMenus(h.getId(), role_id);
			} catch (Exception e) {
				System.out.println("Exception at role menus:"+e.getMessage());
			}
			
			
			
			return ResponseEntity.ok(new MessageResponse("Hospital profile updated successfully!"));
		}else {
			return ResponseEntity.badRequest().body(new MessageResponse("Hospital Not Created!"+responce));
		}
		
	}

	@Override
	public ResponseEntity<?> editHospitalProfile(HospitalsDTO hdto) {
		
		hrepo.updateHospitalProfile(hdto.getName(), hdto.getAddress(), hdto.getPhone(), hdto.getEmail(),hdto.isIsactive(),hdto.getOrganization_type_id(), hdto.getId());
		// Get hospital to find linked user_id
	    Hospitals hospital = hrepo.findById(hdto.getId()).orElse(null);

	    if (hospital != null) { 
	   String encodedPassword = encoder.encode(hdto.getPhone()); 
	   userRepository.updateUser(hdto.getEmail(), hdto.getEmail(),encodedPassword, hdto.getPhone(),hospital.getUser_id());       
	    
	    
		// If specialization_ids are provided, replace hospital specializations
	    }if (hdto.getSpecialization_ids() != null) {
			try {
				hsrepo.deleteByHospitalId(hdto.getId());
				for (Integer specId : hdto.getSpecialization_ids()) {
					if (specId == null || specId <= 0) continue;
					hsrepo.insertIgnore(hdto.getId(), specId);
				}
			} catch (Exception e) {
				System.out.println("Exception at hospital specializations update:" + e.getMessage());
			}
		}

		if (!hdto.isIsactive()) {
			sendHospitalForceLogout(hdto.getId());
		}
		
		return ResponseEntity.ok(new MessageResponse("profile updated successfully!"));
		
	}

	private void sendHospitalForceLogout(Integer hospitalId) {
		Map<String, Object> payload = new HashMap<>();
		payload.put("type", "FORCE_LOGOUT");
		payload.put("hospital_id", hospitalId);
		payload.put("message", "Your hospital has been deactivated. Please login again.");

		List<Integer> userIds = hrepo.getUserIdsByHospitalId(hospitalId);
		if (userIds == null) {
			return;
		}
		for (Integer userId : new HashSet<>(userIds)) {
			if (userId != null) {
				messagingTemplate.convertAndSend("/topic/user/" + userId + "/session", payload);
			}
		}
	}

	@Override
	public List<Map<String, Object>> getHospitalSpecializations(int hospital_id) {
		try {
			return hsrepo.getSpecializationsByHospital(hospital_id);
		} catch (Exception e) {
			return java.util.Collections.emptyList();
		}
	}

	@Override
	public List<Map<String, Object>> getHospitals() {
		
		return hrepo.getHospitals();
		
	}

	@Override
	public List<Map<String, Object>> getStaff(int user_id) {
	 return hrepo.getStaffList(user_id);
	}

	@Override
	public ResponseEntity<?> createStaff(StaffDTO sdto) {
		
		//signup call
		SignupRequest sobj=new SignupRequest();
		sobj.setUsername(sdto.getEmail());
		sobj.setPassword(sdto.getPhone());
		sobj.setEmail(sdto.getEmail());
		
		
		String responce=signup(sobj,roleRepository.getRoleById(sdto.getRole_id()));
		
		if(responce.contains("success")) {
			
			String currentdatetime = Dateformat.getCurrentDatetime();
			//create staff
			int user_id=userRepository.getUserIdByEmail(sdto.getEmail());
			
			if(roleRepository.getRoleById(sdto.getRole_id()).contains("ROLE_DOCTOR")) {
				
				int hospital_id=userRepository.getHospitalIdByUserId(sdto.getHospital_id());
				
				Doctors dobj=new Doctors();
				
				dobj.setUserId(user_id);
				dobj.setHospitalId(hospital_id);
				dobj.setFirst_name(sdto.getFirst_name());
				dobj.setLast_name(sdto.getLast_name());
				dobj.setPhone(sdto.getPhone());
				dobj.setEmail(sdto.getEmail());
				dobj.setCreated_at(currentdatetime);
				dobj.setUpdated_at(currentdatetime);
				dobj.setIs_profile(true);
				dobj.setSpecialization_id(sdto.getSpecialization_id());
				dobj.setQualification_id(sdto.getQualification_id());
				dobj.setIs_prepaid(false);
				dobj.setInc_gst(false);
				
				doctorRepository.save(dobj);
				
				
				//add menus			
				Integer role_id=roleRepository.getRoleIdByRoleName("ROLE_DOCTOR");
				try {
					//delete old list by hospital id and role id
					rrepo.deleteByHospitalIdRoleId(hospital_id, role_id);
					
					rrepo.syncRoleMenus(hospital_id, role_id);
					
					
				} catch (Exception e) {
					System.out.println("Exception at role menus:"+e.getMessage());
				}
				
				try {
					//include procedure pricing if specialization is dentist
					String specalization_name=smrepo.getSpecializationName(sdto.getSpecialization_id());
					if(specalization_name.equalsIgnoreCase("Dental")) {
						pprepo.insertProcedurePricing(dobj.getId());
					}

				} catch (Exception e) {
					System.out.println("Exception at Pricing:"+e.getMessage());
				}
				
			}else if(roleRepository.getRoleById(sdto.getRole_id()).contains("ROLE_RECEPTION")) {
				
				Receptionist robj=new Receptionist();
				
				int hospital_id=userRepository.getHospitalIdByUserId(sdto.getHospital_id());
				
				robj.setUserId(user_id);
				robj.setHospitalId(hospital_id);
				robj.setFirst_name(sdto.getFirst_name());
				robj.setLast_name(sdto.getLast_name());
				robj.setEmail(sdto.getEmail());
				robj.setPhone(sdto.getPhone());
//				robj.setDepartment("");
				robj.setCreated_at(currentdatetime);
				robj.setUpdated_at(currentdatetime);
				robj.setIs_profile(true);
				
				recepRepo.save(robj);
			

				//add menus			
				Integer role_id=roleRepository.getRoleIdByRoleName("ROLE_RECEPTION");
				try {
					//delete old list by hospital id and role id
					rrepo.deleteByHospitalIdRoleId(hospital_id, role_id);
					
					rrepo.syncRoleMenus(hospital_id, role_id);
				} catch (Exception e) {
					System.out.println("Exception at role menus:"+e.getMessage());
				}
				
			}else if(roleRepository.getRoleById(sdto.getRole_id()).contains("ROLE_NURSE")) {
				
				 try {
				        Nurses nobj=new Nurses();
				        
						int hospital_id=userRepository.getHospitalIdByUserId(sdto.getHospital_id());
				        
				        nobj.setUserId(user_id);
				        nobj.setHospitalId(hospital_id);
				        nobj.setFirst_name(sdto.getFirst_name());
				        nobj.setLast_name(sdto.getLast_name());
//				        nobj.setGender(sdto.getGender());
				        nobj.setEmail(sdto.getEmail());
				        nobj.setPhone(sdto.getPhone());
				        nobj.setQualification_id(sdto.getQualification_id());
				        nobj.setCreated_at(currentdatetime);
				        nobj.setUpdated_at(currentdatetime);
				        nobj.setIs_profile(true);
				        nobj.setIs_active(true);

				        nurseRepo.save(nobj);
				        
				      //add menus			
						Integer role_id=roleRepository.getRoleIdByRoleName("ROLE_NURSE");
						try {
							//delete old list by hospital id and role id
							rrepo.deleteByHospitalIdRoleId(hospital_id, role_id);
							
							rrepo.syncRoleMenus(hospital_id, role_id);
						} catch (Exception e) {
							System.out.println("Exception at role menus:"+e.getMessage());
						}

				    } catch (Exception e) {
				        System.out.println("Nurse save error: " + e.getMessage());
				        e.printStackTrace();
				        return ResponseEntity.badRequest().body(new MessageResponse("Nurse save error: " + e.getMessage()));
				    }
			
			return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
		}else if(roleRepository.getRoleById(sdto.getRole_id()).contains("ROLE_SRAD")) {
			
			int hospital_id=userRepository.getHospitalIdByUserId(sdto.getHospital_id());
			
			Radiologists dobj=new Radiologists();
			
			dobj.setUserId(user_id);
			dobj.setScanCenterId(sdto.getHospital_id());
			dobj.setFirst_name(sdto.getFirst_name());
			dobj.setLast_name(sdto.getLast_name());
			dobj.setPhone(sdto.getPhone());
			dobj.setEmail(sdto.getEmail());
			dobj.setIs_profile(true);
			dobj.setSpecialization_id(sdto.getSpecialization_id());
			dobj.setQualification_id(sdto.getQualification_id());
			
			rrrepo.save(dobj);
			
		}
		else if(roleRepository.getRoleById(sdto.getRole_id()).contains("ROLE_RADASSIST")) {
			
			ScanAssistants robj=new ScanAssistants();
									
			robj.setUserId(user_id);
			robj.setScanCenterId(sdto.getHospital_id());
			robj.setFirst_name(sdto.getFirst_name());
			robj.setLast_name(sdto.getLast_name());
			robj.setEmail(sdto.getEmail());
			robj.setPhone(sdto.getPhone());
			robj.setIs_profile(true);
			
			sarepo.save(robj);
			
		}else if(roleRepository.getRoleById(sdto.getRole_id()).contains("ROLE_TOKENOP")) {
			
			Tokenist robj=new Tokenist();
									
			int hospital_id=userRepository.getHospitalIdByUserId(sdto.getHospital_id());
			robj.setUserId(user_id);
			robj.setHospitalId(hospital_id);
			robj.setFirst_name(sdto.getFirst_name());
			robj.setLast_name(sdto.getLast_name());
			robj.setEmail(sdto.getEmail());
			robj.setPhone(sdto.getPhone());
//			robj.setDepartment("");
			robj.setCreated_at(currentdatetime);
			robj.setUpdated_at(currentdatetime);
			robj.setIs_profile(true);
			
			tkoprepo.save(robj);
			//add menus			
			Integer role_id=roleRepository.getRoleIdByRoleName("ROLE_TOKENOP");
			try {
				//delete old list by hospital id and role id
				rrepo.deleteByHospitalIdRoleId(hospital_id, role_id);
				
				rrepo.syncRoleMenus(hospital_id, role_id);
			} catch (Exception e) {
				System.out.println("Exception at role menus:"+e.getMessage());
			}
		}else {
			
			return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
		}
			
	
	return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
		}else {
	return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
}

} 

				
	
	public String signup(SignupRequest signUpRequest,String role) {
		String responce="";
		
		// Check if email already exists
		if (userRepository.existsByEmail(signUpRequest.getEmail())) {
			responce="Error: Email is already in use!";
			return responce;
		}

		// Map roles from request
//		Set<String> strRoles = signUpRequest.getRole();
        
		Set<Role> roles = new HashSet<>();

		
			// Assign roles based on request
			
				System.out.print("role:"+role);

				switch (role) {

				case "ROLE_ADMIN":
					Role adminRole = (Role) roleRepository.findByRole(ERole.ROLE_ADMIN).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(adminRole);
					break;
				case "ROLE_DOCTOR":
					Role doctorRole = (Role) roleRepository.findByRole(ERole.ROLE_DOCTOR).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(doctorRole);
                    break;
				case "ROLE_NURSE":
					Role nurseRole = (Role) roleRepository.findByRole(ERole.ROLE_NURSE).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(nurseRole);
                    break;
				case "ROLE_CLINIC":
					Role clinicRole = (Role) roleRepository.findByRole(ERole.ROLE_CLINIC).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(clinicRole);
                    break;
				case "ROLE_SRAD":
					Role sradRole = (Role) roleRepository.findByRole(ERole.ROLE_SRAD).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(sradRole);
					break;
				case "ROLE_RADASSIST":
					Role radassitRole = (Role) roleRepository.findByRole(ERole.ROLE_RADASSIST).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(radassitRole);
					break;
			case "ROLE_TOKENOP":
					Role tokenistRole = (Role) roleRepository.findByRole(ERole.ROLE_TOKENOP).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(tokenistRole);
                    break;
                default:
                	
					Role userRole = (Role) roleRepository.findByRole(ERole.ROLE_RECEPTION).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(userRole);
				}
		

		// Create new user's account
		User user = new User(signUpRequest.getEmail(),encoder.encode(signUpRequest.getPassword()),signUpRequest.getUsername(),signUpRequest.getPassword());
		user.setRoles(roles);
		userRepository.save(user);
		
		responce="User registered successfully!";
		
		return responce;
		
	}

	@Override
	public List<Map<String, Object>> getRoles() {
		return roleRepository.getRoles();
	}
 
	@Override
	public List<Map<String, Object>> getDoctors(Integer user_id,Integer specialization_id) {
		
		Integer hospital_id=userRepository.getHospitalIdByUserId(user_id);
		if(specialization_id==0) {
			return doctorRepository.getDoctorsByHospitalId(hospital_id);
		}else {
			return doctorRepository.getDoctorsByHospitalId(hospital_id,specialization_id);
		}
		
		
	}

	@Override
	public List<Map<String, Object>> getHospitalsByUserId(Integer user_id) {
	
		Integer hospital_id=userRepository.getHospitalIdByUserId(user_id);
		
		return hrepo.getHospitalsById(hospital_id);
		
	}

	@Override
	public List<Map<String, Object>> getOrganizationType() {
		return orepo.getOrganizationTypes(); 
	}

	@Override
	public List<Map<String, Object>> getStaffRoles() {
		return roleRepository.getStaffRoles();
	}

	
	@Override
	public ResponseEntity<?> editNursesProfile(DoctorProfileRequest n) {
		String nursePhone = n.getPhone();
		nurseRepo.updateNurseProfile(n.getFirst_name(), n.getLast_name(), n.getGender(), nursePhone, n.getQualification_id(),n.isIs_active(), n.getUser_id());
		return ResponseEntity.ok(new MessageResponse("Nurse profile updated successfully!"));
	}
	
	@Override
	public ResponseEntity<?> createNursesProfile(DoctorProfileRequest npobj) {

		String nursePhone = npobj.getPhone();

		if (nurseRepo.existsByEmail(npobj.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("The MailId is already in use!"));
		}

		if (nursePhone != null && nurseRepo.existsByPhone(nursePhone)) {
			return ResponseEntity.badRequest().body(new MessageResponse("The Contact Number is already in use!"));
		}

		String currentdatetime = Dateformat.getCurrentDatetime();

		Nurses nobj = new Nurses();
		nobj.setUserId(npobj.getUser_id());
		nobj.setHospitalId(npobj.getHospital_id());
		nobj.setFirst_name(npobj.getFirst_name());
		nobj.setLast_name(npobj.getLast_name());
		nobj.setGender((npobj.getGender()));
		nobj.setPhone(nursePhone);
		nobj.setEmail(npobj.getEmail());
		// Treat 0 as "not provided" to avoid FK violations (NULL is allowed in DB).
		nobj.setQualification_id(npobj.getQualification_id() <= 0 ? null : npobj.getQualification_id());
		 /*nobj.setDepartment(npobj.getDepartment());
		 * nobj.setExperienceYears(npobj.getExperience_years());
		 * nobj.setShiftType(npobj.getShift_type());
		 * nobj.setPosition(npobj.getPosition()); 
		 */
		nobj.setCreated_at(currentdatetime);
		nobj.setUpdated_at(currentdatetime);
		nobj.setIs_profile(true);

		nurseRepo.save(nobj);
		return ResponseEntity.ok(new MessageResponse("Nurse profile updated successfully!"));
	}

	@Override
	public DoctorProfileRequest getProfileByUserIdNurse(Integer user_id, String role) {
		DoctorProfileRequest nobj = new DoctorProfileRequest();
		try {
			Nurses n = nurseRepo.getProfileByUserId(user_id);
			nobj.setUser_id(n.getUserId());
			nobj.setHospital_id(n.getHospitalId());
			nobj.setFirst_name(n.getFirst_name());
			nobj.setLast_name(n.getLast_name());
			nobj.setGender(n.getGender());
			nobj.setPhone(n.getPhone());
			nobj.setEmail(n.getEmail());
			nobj.setQualification_id(n.getQualification_id());
			 /*nobj.setDepartment(n.getDepartment());
			 * nobj.setExperience_years(n.getExperienceYears());
			 * nobj.setShift_type(n.getShiftType()); 
			 * nobj.setPosition(n.getPosition());
			 */
			nobj.setIs_active(n.isIs_active());
			nobj.setIs_profile(n.isIs_profile());
			nobj.setRole(role);
		} catch (Exception e) {
			System.out.print("Exception at get profile Nurse:" + e.getMessage());
		}
		return nobj;
	}

	@Override
	public List<Map<String, Object>> getCentersStaff(int center_id) {
		return hrepo.getCentersStaffList(center_id);
	}
			


}
