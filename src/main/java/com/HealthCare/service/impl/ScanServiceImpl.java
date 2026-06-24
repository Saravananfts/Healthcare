package com.HealthCare.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMethod;

import com.HealthCare.DTO.BillingDTO;
import com.HealthCare.DTO.EntityData;
import com.HealthCare.DTO.LabRequestDTO;
import com.HealthCare.DTO.MedicalImagesDTO;
import com.HealthCare.DTO.MedicalReportsDTO;
import com.HealthCare.DTO.ScanPricingDTO;
import com.HealthCare.DTO.StaffDTO;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.Doctors;
import com.HealthCare.model.ERole;
import com.HealthCare.model.Nurses;
import com.HealthCare.model.PaymentMode;
import com.HealthCare.model.Radiologists;
import com.HealthCare.model.Receptionist;
import com.HealthCare.model.Role;
import com.HealthCare.model.ScanAssistants;
import com.HealthCare.model.ScanCenterBilling;
import com.HealthCare.model.ScanCenters;
import com.HealthCare.model.ScanCentersPricing;
import com.HealthCare.model.ScanPricing;
import com.HealthCare.model.User;
import com.HealthCare.repository.MedicalRecordsRepository;
import com.HealthCare.repository.MedicalReportImagesRepository;
import com.HealthCare.repository.MedicalReportsRepository;
import com.HealthCare.repository.RadiologistsRepository;
import com.HealthCare.repository.RoleRepository;
import com.HealthCare.repository.ScanAssistantsRepository;
import com.HealthCare.repository.ScanCenterBillingRepository;
import com.HealthCare.repository.ScanCentersPricingRepository;
import com.HealthCare.repository.ScanCentersRepository;
import com.HealthCare.repository.ScanPricingRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.request.SignupRequest;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.EmailNotificationService;
import com.HealthCare.service.FuntionalUtil;
import com.HealthCare.service.ScanService;


@Service
public class ScanServiceImpl implements ScanService{

	@Autowired
	UserRepository urepo;
	
	@Autowired
	FuntionalUtil funcUtil;
	
	@Autowired
	ScanCentersRepository screpo;
	
	@Autowired
	ScanPricingRepository sprepo;
	
	@Autowired
	EmailNotificationService enser;
	
	@Autowired
	UserRepository userRepository; 
	 
	@Autowired 
	RoleRepository roleRepository;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	RadiologistsRepository rrrepo;
	
	@Autowired
	ScanAssistantsRepository sarepo;
	
	@Autowired
	ScanCentersPricingRepository scprepo;
	
	@Autowired
	MedicalReportsRepository mrrepo;
	
	@Autowired
	ScanCenterBillingRepository scbrepo;
	
	@Autowired
	MedicalReportImagesRepository mrirepo;

	@Autowired
	SimpMessagingTemplate messagingTemplate;
	
	private static final DateTimeFormatter OTP_DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	
	@Override
	public ResponseEntity<?> createCenters(LabRequestDTO request) {
		
		String role = urepo.getRoleNameByUserId(request.getUser_id());

		 EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		
		boolean exists = screpo.existsByHospitalIdAndCenterNameAndIsActive( ed.getHospital_id(),request.getLab_name(), true);  
	       
       if (exists) {return ResponseEntity.badRequest().body(new MessageResponse("Scan Center already created"));          
       }

		SignupRequest sobj=new SignupRequest();
		sobj.setUsername(request.getEmail());
		sobj.setPassword(request.getPhone());
		sobj.setEmail(request.getEmail());
		String responce=signup(sobj,"ROLE_SCAN");
		if(responce.contains("success")) {
       ScanCenters lab = new ScanCenters();

       lab.setHospitalId(ed.getHospital_id());
       lab.setCenterName(request.getLab_name());
       lab.setContact_person(request.getContact_person());
       lab.setPhone(request.getPhone());
       lab.setEmail(request.getEmail());
       lab.setAddress(request.getAddress());
       lab.setRating(request.getRating());
       lab.setNotes(request.getNotes());
       //lab.setIsActive(true);
       lab.setStatus("PENDING");
       lab.setIsActive(false);

       screpo.save(lab);

       return ResponseEntity.ok( new MessageResponse("Scan Center created successfully")
              
       );
		}else {
			return ResponseEntity.badRequest().body(new MessageResponse("Scan Center Not Created!"+responce));
		}
		
	}

	public String signup(SignupRequest signUpRequest,String role) {
		String responce="";
		
		// Check if email already exists
		if (userRepository.existsByEmail(signUpRequest.getEmail())) {
			responce="Error: Email is already in use!";
			return responce;
		}

		Set<Role> roles = new HashSet<>();

				switch (role) {
				case "ROLE_SRAD":
					Role sradRole = (Role) roleRepository.findByRole(ERole.ROLE_SRAD).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(sradRole);
					break;
				case "ROLE_RADASSIST":
					Role radassitRole = (Role) roleRepository.findByRole(ERole.ROLE_RADASSIST).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(radassitRole);
					break;
				}
		

		// Create new user's account
		User user = new User(signUpRequest.getEmail(),encoder.encode(signUpRequest.getPassword()),signUpRequest.getUsername(),signUpRequest.getPassword());
		user.setRoles(roles);
		userRepository.save(user);
		
		responce="User registered successfully!";
		
		return responce;
		
	}
	

	@Override
	public List<Map<String, Object>> getScanCenters(int user_id) {

		List<Map<String, Object>> list = screpo.getScanCenters();
		if (list.size() == 0) {
			return Collections.emptyList();
		}
		return list;
	}
	
	@Override
	public List<Map<String, Object>> getActiveScanCenters(int user_id) {

		List<Map<String, Object>> list = screpo.getActiveScanCenters();
		if (list.size() == 0) {
			return Collections.emptyList();
		}
		return list;
	}
	


	/*@Override
	public ResponseEntity<?> updateCenter(LabRequestDTO request) {
		String role = urepo.getRoleNameByUserId(request.getUser_id());

	    EntityData ed =
	            funcUtil.getHospitalIdDoctorIdByRoleUserId(
	                    role,
	                    request.getUser_id());

	    if (ed == null) {
	        return ResponseEntity.badRequest()
	                .body(new MessageResponse("Hospital details not found"));
	    }

		ScanCenters optionalCenter = screpo.findByIdAndIsActive(request.getId(), true);
		if (optionalCenter == null || optionalCenter.getId() == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Scan Center not found"));
		}
		
		boolean duplicateExists = screpo.existsByHospitalIdAndCenterNameAndIsActive(ed.getHospital_id(),request.getLab_name(), true);
		if (duplicateExists && !optionalCenter.getCenterName().equalsIgnoreCase(request.getLab_name())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Scan Center already created"));
		}

		optionalCenter.setHospitalId(0);
		optionalCenter.setCenterName(request.getLab_name());
		optionalCenter.setContact_person(request.getContact_person());
		optionalCenter.setPhone(request.getPhone());
		optionalCenter.setEmail(request.getEmail());
		optionalCenter.setAddress(request.getAddress());
		optionalCenter.setRating(request.getRating());
		optionalCenter.setNotes(request.getNotes());

		screpo.save(optionalCenter);
		return ResponseEntity.ok(new MessageResponse("Scan Center updated successfully"));
	}*/
	
	@Override
	public ResponseEntity<?> updateCenter(LabRequestDTO request) {

	    String role = urepo.getRoleNameByUserId(request.getUser_id());
	    EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());        
	    if (ed == null) {
	    	return ResponseEntity.badRequest().body(new MessageResponse("Hospital details not found"));                 
	    }
	    ScanCenters center = screpo.findById(request.getId()).orElse(null);	    
	    if (center == null) {	
	    return ResponseEntity.badRequest().body(new MessageResponse("Scan Center not found"));            
	    }
	    boolean duplicateExists = screpo.existsByHospitalIdAndCenterNameAndIsActive(ed.getHospital_id(), request.getLab_name(), true);        
	    if (duplicateExists && !center.getCenterName().equalsIgnoreCase(request.getLab_name())) {   
	        return ResponseEntity.badRequest().body(new MessageResponse("Scan Center already created"));            
	    }

	    center.setHospitalId(ed.getHospital_id());
	    center.setCenterName(request.getLab_name());
	    center.setContact_person(request.getContact_person());
	    center.setPhone(request.getPhone());
	    center.setEmail(request.getEmail());
	    center.setAddress(request.getAddress());
	    center.setRating(request.getRating());
	    center.setNotes(request.getNotes());

	    // Status from UI
	    if ("ACTIVE".equalsIgnoreCase(request.getStatus())) {
	        center.setStatus("ACTIVE");
	        center.setIsActive(true);
	     // Activate all staff
	        rrrepo.activeEmployeeByScanCenterId(center.getId());
	        sarepo.activeEmployeeByScanCenterId(center.getId());
	        
	    } else if ("DEACTIVE".equalsIgnoreCase(request.getStatus())) {
	        center.setStatus("DEACTIVE");
	        center.setIsActive(false);
	        // Deactivate all staff
	        rrrepo.deactiveEmployeeByScanCenterId(center.getId());
	        sarepo.deactiveEmployeeByScanCenterId(center.getId());
	        
	    }

	    screpo.save(center);
	    if ("DEACTIVE".equalsIgnoreCase(request.getStatus())) {
	        sendScanCenterForceLogout(center.getId());
	    }

	    return ResponseEntity.ok(
	            new MessageResponse("Scan Center updated successfully"));
	}

	private void sendScanCenterForceLogout(Integer centerId) {
	    Map<String, Object> payload = new HashMap<>();
	    payload.put("type", "FORCE_LOGOUT");
	    payload.put("center_id", centerId);
	    payload.put("message", "Your scan center has been deactivated. Please login again.");
	    messagingTemplate.convertAndSend("/topic/scan-center/" + centerId + "/session", payload);

	    Set<Integer> userIds = new HashSet<>();
	    List<Integer> radiologistUserIds = rrrepo.getUserIdsByScanCenterId(centerId);
	    List<Integer> assistantUserIds = sarepo.getUserIdsByScanCenterId(centerId);
	    if (radiologistUserIds != null) {
	        userIds.addAll(radiologistUserIds);
	    }
	    if (assistantUserIds != null) {
	        userIds.addAll(assistantUserIds);
	    }
	    for (Integer userId : userIds) {
	        messagingTemplate.convertAndSend("/topic/user/" + userId + "/session", payload);
	    }
	}


	/*@Override
	public ResponseEntity<?> deactivateCenter(int id) {

	    Optional<ScanCenters> optionalCenter = screpo.findById(id);

	    if (!optionalCenter.isPresent()) {
	        return ResponseEntity.badRequest()
	                .body(new MessageResponse("Scan Center not found"));
	    }

	    ScanCenters center = optionalCenter.get();

	    // If center is still pending, permanently delete it
	    if ("PENDING".equalsIgnoreCase(center.getStatus())) {
	        screpo.deleteById(id);
	        return ResponseEntity.ok(
	                new MessageResponse("Pending Scan Center deleted successfully"));
	    }

	    // If center is active, soft delete it
	    center.setIsActive(false);
	    center.setStatus("INACTIVE");
	    screpo.save(center);

	    return ResponseEntity.ok(
	            new MessageResponse("Scan Center deactivated successfully"));
	}*/


	@Override
	public ResponseEntity<?> setScanPricing(ScanPricingDTO request) {

		String role = urepo.getRoleNameByUserId(request.getUser_id());
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());

		int dup = sprepo.countActiveDuplicate(ed.getHospital_id(), request.getScan_center_id(),
				request.getReport_category_id(), request.getReport_type_id());
		if (dup > 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Scan already exists"));
		}
		ScanPricing sp = new ScanPricing();
		sp.setHospital_id(ed.getHospital_id());
		sp.setScan_center_id(request.getScan_center_id());
		sp.setReport_category_id(request.getReport_category_id());
		sp.setReport_type_id(request.getReport_type_id());
		sp.setMargin_percent(request.getMargin_percent());
		sp.setEstimated_time(request.getEstimated_time());
		sp.setActive(true);

		try {
			sprepo.save(sp);
		} catch (DataIntegrityViolationException e) {
			return ResponseEntity.badRequest().body(new MessageResponse("Invalid scan margin"));
		}

		return ResponseEntity.ok(new MessageResponse("Scan Margin Created Successfully"));
	}


	@Override
	public ResponseEntity<?> updateScanPricing(ScanPricingDTO request) {

	    String role = urepo.getRoleNameByUserId(request.getUser_id());
	    EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role,request.getUser_id());
		  
	    ScanPricing sp = sprepo.findByIdAndIsActive(request.getId(), true);
	                    
	    if (sp == null) {
	    	return ResponseEntity.badRequest().body(new MessageResponse("Scan not found"));
	    }

	    sp.setHospital_id(ed.getHospital_id());
		sp.setScan_center_id(request.getScan_center_id());
		sp.setReport_category_id(request.getReport_category_id());
		sp.setReport_type_id(request.getReport_type_id());
		sp.setMargin_percent(request.getMargin_percent());
	    sp.setEstimated_time(request.getEstimated_time());
		sp.setActive(true);

	    try {
	    	sprepo.save(sp);
	    } catch (DataIntegrityViolationException e) {
	    	return ResponseEntity.badRequest().body(new MessageResponse("Invalid scan margin"));
	    }

	    return ResponseEntity.ok(
	            new MessageResponse("Scan Margin updated successfully")
	    );
	}


	@Override
	public List<Map<String, Object>> getScanPricing(int user_id) {
		String role = urepo.getRoleNameByUserId(user_id);
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

		List<Map<String, Object>> list = sprepo.getScanPricing(ed.getHospital_id());
		if (list.size() == 0) {
			return Collections.emptyList();
		}
		return list;
	}


	@Override
	public ResponseEntity<?> deactivateScanPricing(int id) {
		ScanPricing sp = sprepo.findByIdAndIsActive(id, true);
		if (sp == null || sp.getId() == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Scan pricing not found"));
		}

		sp.setActive(false);
		sprepo.save(sp);
		return ResponseEntity.ok(new MessageResponse("Scan pricing deactivated successfully"));
	}


	@Override
	public List<Map<String, Object>> getScanOrders(int user_id,Integer center_id) {
		
		String role = urepo.getRoleNameByUserId(user_id);
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

		List<Map<String, Object>> list = null;
		try {
			if(ed.getCenter_id()==0) {
				list = sprepo.getMedicalReportsDetailed(ed.getHospital_id());
//				List<Map<String, Object>> list = mrrepo.getScanOrdersByHospitalId(ed.getHospital_id());
				if (list.size() == 0) {
					return Collections.emptyList();
				}
			}else {
				list = sprepo.getMedicalReportsDetailedByCenterId(ed.getCenter_id());
//				List<Map<String, Object>> list = mrrepo.getScanOrdersByHospitalId(ed.getHospital_id());
				if (list.size() == 0) {
					return Collections.emptyList();
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		return list;
	}


	@Override
	public List<Map<String, Object>> getCenterWiseOrders(int user_id) {
		String role = urepo.getRoleNameByUserId(user_id);
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

		List<Map<String, Object>> list = sprepo.getScanCenterDashboard(ed.getHospital_id());
		if (list.size() == 0) {
			return Collections.emptyList();
		}
		return list;
	}
	@Override
	public Map<String, Object> getScanMarginPrice(int center_id) {

	    Map<String, Object> response = new HashMap<>();
	    response.put("center_id", center_id);

	    Map<String, Object> summary =
	            sprepo.getScanMarginPriceSummary(
	                    center_id);

	    List<Map<String, Object>> orders =
	            sprepo.getScanMarginPriceDetails(
	                    center_id);

	    response.put("summary",
	            summary == null ? Collections.emptyMap() : summary);

	    response.put("orders",
	            orders == null ? Collections.emptyList() : orders);

	    return response;
	}

	@Override
	public ResponseEntity<?> updatePayment(int user_id,int id) {
//		String role = urepo.getRoleNameByUserId(user_id);
//		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

	 sprepo.updateMedicalReportPaymentStatus(id);
	 return ResponseEntity.ok(new MessageResponse("Payment Received successfully"));
		
	}


	@Override
	public ResponseEntity<?> sendOtp(int user_id, int center_id) {
			 ScanCenters center = screpo.findById(center_id).orElse(null);
			 
			// Allow OTP only for PENDING or INACTIVE
			 if (!("PENDING".equalsIgnoreCase(center.getStatus())
			         || "INACTIVE".equalsIgnoreCase(center.getStatus()))) {

			     return ResponseEntity.badRequest()
			             .body(new MessageResponse(
			                     "OTP can be sent only for PENDING or INACTIVE Scan Centers"));
			 }

			 String otp = generateOtp6();
			 center.setOtpCode(otp);
			 center.setOtpExpiry(LocalDateTime.now().plusMinutes(10).format(OTP_DTF));
			 center.setStatus("PENDING");
			 center.setIsActive(false);

		       screpo.save(center);
		
		try {
	     	   String htmlTemplate = "<div style=\"font-family:Arial,sans-serif; padding:30px; max-width:600px; margin:auto;\">"
	     			   + "<p>Dear <b>Sir/Madam</b>,</p>"
	     			   + "<p>Thank you for registering your <b>Scan/Lab</b> with <b style=\"color:#2c3e50;\">RHealth</b>.</p>"
	     			   + "<p>Please use the OTP below to <b>verify and activate</b> your Laboratory:</p>"
	     			   + "<div style=\"text-align:center; margin:30px 0; background:#f0fff4; padding:20px; border-radius:10px; border:2px dashed #27ae60;\">"
	     			   + "<p style=\"margin:0; color:#555; font-size:14px;\">Your One-Time Password (OTP)</p>"
	     			   + "<h1 style=\"color:#27ae60; letter-spacing:10px; font-size:48px; margin:10px 0;\">%s</h1>"
	     			   + "<p style=\"margin:0; color:#e74c3c; font-size:13px;\"><b>⏰ Valid for 10 minutes only</b></p>"
	     			   + "</div>"
	     			   + "<p style=\"background:#fff3cd; padding:12px; border-left:4px solid #f0ad4e; border-radius:4px;\">"
	     			   + "⚠️ <b>Do not share this OTP with anyone.</b> RHealth will never ask for your OTP."
	     			   + "</p>"
	     			   + "<br/>"
	     			   + "<p>Thank you,</p>"
	     			   + "<p><b style=\"color:#2c3e50;\">RHealth Support Team</b></p>"
	     			   + "<hr style=\"border:0.5px solid #ccc; margin-top:20px;\"/>"
	     			   + "<p style=\"font-size:12px; color:#999;\">📧 This is an auto-generated email. Please do not reply to this email.</p>"
	     			   + "</div>";
	     	   String htmlBody = String.format(htmlTemplate, otp);

	     	   enser.sendSimpleEmail(htmlBody, "Scan OTP Verification", center.getEmail());
	        } catch (Exception e) {
	     	   System.out.println("Exception at send lab otp: " + e.getMessage());
	        }
	
	return ResponseEntity.ok(new MessageResponse("OTP Send successfully"));
	}

	private String generateOtp6() {
		int otp = 100000 + new Random().nextInt(900000);
		return String.valueOf(otp);
	}

	@Override
	public ResponseEntity<?> verifyLabOtp(int user_id, int center_id, String otp) {
		 ScanCenters center = screpo.findById(center_id).orElse(null);

		    if (!"PENDING".equalsIgnoreCase(center.getStatus())) {
		        return ResponseEntity.badRequest().body(new MessageResponse("Scan Center already verified"));
		    }

		    if (center.getOtpExpiry() != null) {
		        LocalDateTime exp = LocalDateTime.parse(center.getOtpExpiry(), OTP_DTF);
		        if (LocalDateTime.now().isAfter(exp)) {
		            return ResponseEntity.badRequest().body(new MessageResponse("OTP expired"));
		        }
		    }

		    if (!center.getOtpCode().trim().equals(otp.trim())) {
		        return ResponseEntity.badRequest().body(new MessageResponse("Invalid OTP"));
		    }

		    center.setStatus("ACTIVE");
		    center.setIsActive(true);
		    center.setOtpCode(null);
		    center.setOtpExpiry(null);
		    screpo.save(center);

		    return ResponseEntity.ok(new MessageResponse("Scan Center verified and activated successfully"));
	}

	@Override
	public ResponseEntity<?> createStaff(StaffDTO sdto) {

	    SignupRequest sobj = new SignupRequest();
	    sobj.setUsername(sdto.getEmail());
	    sobj.setPassword(sdto.getPhone());
	    sobj.setEmail(sdto.getEmail());

	    String responce = signup(sobj, roleRepository.getRoleById(sdto.getRole_id()));

	    if (responce.contains("success")) {

	        String currentdatetime = Dateformat.getCurrentDatetime();
	        int user_id = userRepository.getUserIdByEmail(sdto.getEmail());
	        String role = roleRepository.getRoleById(sdto.getRole_id());

	        if (role.contains("ROLE_SRAD")) {

	            Radiologists dobj = new Radiologists();

	            dobj.setUserId(user_id);
	            dobj.setScanCenterId(sdto.getHospital_id());
	            dobj.setFirst_name(sdto.getFirst_name());
	            dobj.setLast_name(sdto.getLast_name());
	            dobj.setPhone(sdto.getPhone());
	            dobj.setEmail(sdto.getEmail());
	            dobj.setSpecialization_id(sdto.getSpecialization_id());
	            dobj.setQualification_id(sdto.getQualification_id());
	            dobj.setIs_profile(true);
	            dobj.setIsactive(true);

	            rrrepo.save(dobj);

	        } else if (role.contains("ROLE_RADASSIST")) {

	            ScanAssistants robj = new ScanAssistants();

	            robj.setUserId(user_id);
	            robj.setScanCenterId(sdto.getHospital_id());
	            robj.setFirst_name(sdto.getFirst_name());
	            robj.setLast_name(sdto.getLast_name());
	            robj.setEmail(sdto.getEmail());
	            robj.setPhone(sdto.getPhone());
	            robj.setIs_profile(true);
	            
	            sarepo.save(robj);
	        }

	    } else {
	        return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
	    }

	    return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
	}

	@Override
	public List<Map<String, Object>> getCentersOrders(int center_id) {
		return null;
	}

	@Override
	public ResponseEntity<?> createScanCPricing(ScanPricingDTO request) {
		
		String role = urepo.getRoleNameByUserId(request.getUser_id());
		EntityData ed = funcUtil.getCenterIdByRoleUserId(role, request.getUser_id());
		
		int dup = scprepo.countActiveDuplicate(ed.getCenter_id(),
				request.getReport_category_id(), request.getReport_type_id());
		if (dup > 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Scan already exists"));
		}
		
		double total_price =request.getBase_price() + (request.getBase_price() * request.getGst_percent() / 100);
		ScanCentersPricing sp = new ScanCentersPricing();
		sp.setScan_center_id(ed.getCenter_id());
		sp.setReport_category_id(request.getReport_category_id());
		sp.setReport_type_id(request.getReport_type_id());
		sp.setBase_price(request.getBase_price());
		sp.setGst_percent(request.getGst_percent());
		sp.setEstimated_time(request.getEstimated_time());
		sp.setTotal_price(total_price);
		sp.setActive(true);

		try {
			scprepo.save(sp);
		} catch (DataIntegrityViolationException e) {
			return ResponseEntity.badRequest().body(new MessageResponse("Invalid scan pricing"));
		}

		return ResponseEntity.ok(new MessageResponse("Scan Pricing Added Successfully"));
	}

	@Override
	public ResponseEntity<?> updateScanCPricing(ScanPricingDTO request) {
		
		    ScanCentersPricing sp = scprepo.findByIdAndIsActive(request.getId(), true);
		                    
		    if (sp == null) {
		    	return ResponseEntity.badRequest().body(new MessageResponse("Scan not found"));
		    }
			double total_price =request.getBase_price() + (request.getBase_price() * request.getGst_percent() / 100);
			sp.setScan_center_id(request.getScan_center_id());
			sp.setReport_category_id(request.getReport_category_id());
			sp.setReport_type_id(request.getReport_type_id());
			sp.setBase_price(request.getBase_price());
			sp.setGst_percent(request.getGst_percent());
			sp.setEstimated_time(request.getEstimated_time());
			sp.setTotal_price(total_price);
			sp.setActive(true);

		    try {
		    	scprepo.save(sp);
		    } catch (DataIntegrityViolationException e) {
		    	return ResponseEntity.badRequest().body(new MessageResponse("Invalid scan pricing"));
		    }

		    return ResponseEntity.ok(
		            new MessageResponse("Scan Pricing updated successfully")
		    );
	}

	@Override
	public List<Map<String, Object>> getScanCPricing(int user_id) {
		String role = urepo.getRoleNameByUserId(user_id);
		EntityData ed = funcUtil.getCenterIdByRoleUserId(role, user_id);

		List<Map<String, Object>> list = scprepo.getScanPricing(ed.getCenter_id());
		if (list.size() == 0) {
			return Collections.emptyList();
		}
		return list;
	}

	@Override
	public ResponseEntity<?> deleteScanCPricing(int id) {
		ScanCentersPricing sp = scprepo.findByIdAndIsActive(id, true);
		if (sp == null || sp.getId() == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Scan pricing not found"));
		}

		sp.setActive(false);
		scprepo.save(sp);
		return ResponseEntity.ok(new MessageResponse("Scan pricing deleted successfully"));
	}

	@Override
	public Map<String, Object> getBillingData(int user_id) {

	    Map<String, Object> response = new HashMap<>();

	    try {

	        String role = urepo.getRoleNameByUserId(user_id);

	        EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

	        if (ed == null || ed.getCenter_id() <= 0) {

	            response.put("summary", Collections.emptyMap());
	            response.put("billings", Collections.emptyList());

	            return response;
	        }

	        System.out.println("center_id : " + ed.getCenter_id());

	        Map<String, Object> summary =
	                scbrepo.getBillingSummary(ed.getCenter_id());

	        List<Map<String, Object>> billings =
	                scbrepo.getBillingList(ed.getCenter_id());

	        response.put(
	                "summary",
	                summary == null ? Collections.emptyMap() : summary
	        );

	        response.put(
	                "billings",
	                billings == null ? Collections.emptyList() : billings
	        );

	    } catch (Exception e) {

	        e.printStackTrace();

	        response.put("summary", Collections.emptyMap());
	        response.put("billings", Collections.emptyList());
	        response.put("message", "Failed to fetch billing data");
	    }

	    return response;
	}

	@Override
	public ResponseEntity<?> makePayment(BillingDTO req) {
		try {
	        if (req == null || req.getId() <= 0 || req.getAmount() <= 0) {
	            return ResponseEntity.badRequest().body("billing_id and amount are required");
	        }
	        Optional<ScanCenterBilling> optional = scbrepo.findById(req.getId());
	        if (!optional.isPresent()) {
	            return ResponseEntity.badRequest().body("Billing not found");
	        }
	        ScanCenterBilling bill = optional.get();
	        double paid =  bill.getPaid_amount(); 
	        double total =  bill.getTotal_amount(); 
	        double newPaid = Math.min(paid + req.getAmount(), total);
	        double balance = total - newPaid;
	        bill.setPaid_amount(newPaid);
	        bill.setBalance_amount(balance);
	        bill.setStatus(balance <= 0 ? "PAID" : "PARTIAL");
	        bill.setUpdated_at(Dateformat.getCurrentDatetime());
	        bill.setPayment_mode(PaymentMode.valueOf(req.getPayment_mode()));
	        scbrepo.save(bill);
//	        return ResponseEntity.ok(bill);
	        
			return ResponseEntity.ok(new MessageResponse("Payment done successfully"));
	    } catch (Exception e) {
	        return ResponseEntity.internalServerError().body(e.getMessage());
	    }
	}

	@Override
	public ResponseEntity<?> refundPayment(BillingDTO dto) {
		  try {
		        if (dto.getId() <= 0 || dto.getAmount() <= 0) {
		            return ResponseEntity.badRequest().body("billing_id and amount are required");
		        }
		        Optional<ScanCenterBilling> optional = scbrepo.findById(dto.getId());
		        if (!optional.isPresent()) {
		            return ResponseEntity.badRequest().body("Billing not found");
		        }
		        ScanCenterBilling bill = optional.get();
		        double paid =  bill.getPaid_amount();
		        double total = bill.getTotal_amount();
		        if (dto.getAmount() > paid) {
		            return ResponseEntity.badRequest().body("Refund exceeds paid amount");
		        }
		        double newPaid = Math.max(paid - dto.getAmount(), 0d);
		        double balance = total - newPaid;
		        bill.setPaid_amount(newPaid);
		        bill.setBalance_amount(balance);
		        if (newPaid <= 0) {
		            bill.setStatus("PENDING");
		        } else if (balance > 0) {
		            bill.setStatus("PARTIAL");
		        } else {
		            bill.setStatus("PAID");
		        }
		        bill.setUpdated_at(Dateformat.getCurrentDatetime());
		        scbrepo.save(bill);
		        return ResponseEntity.ok(bill);
		    } catch (Exception e) {
		        return ResponseEntity.internalServerError().body(e.getMessage());
		    }
	}

	@Override
	public List<Map<String, Object>> generateReport(int user_id, int report_id) {

	    List<Map<String, Object>> list = scprepo.generateReport(report_id);

	    if (list.size() == 0) {
	        return Collections.emptyList();
	    }

	    List<Map<String, Object>> finalList = new ArrayList<>();

	    for (Map<String, Object> obj : list) {

	        // create modifiable map
	        Map<String, Object> response = new HashMap<>(obj);

	        List<Map<String, Object>> img_list = mrirepo.getImages(report_id);

	        response.put("images", img_list);

	        finalList.add(response);
	    }

	    return finalList;
	}

	@Override
	public List<Map<String, Object>> getRImages(int user_id, int report_id) {
		 List<Map<String, Object>> list = mrirepo.getImages(report_id);

		    if (list.size() == 0) {
		        return Collections.emptyList();
		    }

		    return list;
	}

	@Override
	public ResponseEntity<?> updateRImages(List<MedicalImagesDTO> images) {
		if (images == null || images.isEmpty()) {
			return ResponseEntity.badRequest().body("Billing not found");
	    }

	    Integer reportId = images.get(0).getReport_id();

	    // incoming image ids
	    List<Integer> incomingIds = images.stream() 
	            .map(MedicalImagesDTO::getId)
	            .collect(Collectors.toList());

	    // existing active image ids
	    List<Integer> existingIds =
	            mrirepo.getImageIds(reportId);

	    // detect deleted images
	    List<Integer> deletedIds = existingIds.stream()
	            .filter(id -> !incomingIds.contains(id))
	            .collect(Collectors.toList());

	    
	    System.out.println("delete list:"+deletedIds.size());
	    
	    // update sequence based on list order
	    int sequence = 1;

	    for (MedicalImagesDTO img : images) {

	        mrirepo.updateSequence(sequence, img.getId());

	        sequence++;
	    }

	    // delete removed images
	    if (!deletedIds.isEmpty()) {
	        mrirepo.deleteImages(deletedIds);
	    }
	    
	    return ResponseEntity.ok(new MessageResponse("Orders updated successfully"));
	}

	@Override
	public ResponseEntity<?> updateImpression(MedicalReportsDTO request) {
		mrrepo.updateReport(request.getUser_id(), request.getImpression(), request.getNotes(), request.getReport_id());
	
		return ResponseEntity.ok(new MessageResponse("Impressions updated successfully"));
	}
	
	@Override
	public List<Map<String, Object>> patientScanReports(
	        int user_id,
	        int patient_id) {

	    String role = urepo.getRoleNameByUserId(user_id);

	    EntityData ed =
	            funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

	    return scprepo.patientScanReports(
	            patient_id,
	            ed.getHospital_id());
	}
	

}
