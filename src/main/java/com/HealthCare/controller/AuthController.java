package com.HealthCare.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import com.HealthCare.model.ERole;
import com.HealthCare.model.Radiologists;
import com.HealthCare.model.Role;
import com.HealthCare.model.User;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.HospitalSpecializationsRepository;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.repository.NursesRepository;
import com.HealthCare.repository.PatientsRepository;
import com.HealthCare.repository.RadiologistsRepository;
import com.HealthCare.repository.ReceptionistRepository;
import com.HealthCare.repository.RoleRepository;
import com.HealthCare.repository.ScanAssistantsRepository;
import com.HealthCare.repository.ScanCentersRepository;
import com.HealthCare.repository.TokenistRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.request.LoginRequest;
import com.HealthCare.request.SignupRequest;
import com.HealthCare.responce.JwtResponse;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.security.jwt.JwtUtils;
import com.HealthCare.security.service.UserDetailsImpl;

@CrossOrigin(origins = "*", maxAge = 3600) // Allowing all origins is risky. Consider restricting to trusted domains in
											// production.
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	 
	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	UserRepository userRepository;

	@Autowired
	RoleRepository roleRepository;

	@Autowired
	PasswordEncoder encoder;

	@Autowired
	DoctorsRepository drrepo;

	@Autowired
	ReceptionistRepository rrepo;
	
	@Autowired
	NursesRepository nrepo;

	@Autowired
	HospitalsRepository hrepo;
	
	@Autowired
	PatientsRepository prepo;

	@Autowired
	JwtUtils jwtUtils;
	
	@Autowired
	HospitalSpecializationsRepository hsrepo;
	
	@Autowired
	RadiologistsRepository rrrepo;
	
	@Autowired
	ScanAssistantsRepository sarepo;

	@Autowired
	ScanCentersRepository screpo;
	
	@Autowired
	TokenistRepository tkoprepo;
	
	private final RestTemplate restTemplate = new RestTemplate();


	@PostMapping("/signin")
	public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest,
			HttpServletRequest servrequest) {

		// Capture client IP address for logging
		String remoteAddress = servrequest.getRemoteAddr();

		// Authenticate using Spring Security
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

		// Store authentication in security context
		SecurityContextHolder.getContext().setAuthentication(authentication);

		// Generate JWT token for authenticated user
		String jwt = jwtUtils.generateJwtToken(authentication);

		// Extract logged-in user details
		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

		// Fetch roles of the user
		List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
				.collect(Collectors.toList());

		Integer is_profile = 0;
		String hospital_name=userRepository.getHospitalNameByUserId(userDetails.getId());

		// get profile details by role
		System.out.println("1---:" + roles);

		System.out.println("id---:" + userDetails.getId()); 
		System.out.println("role---:" + roles);

		String name = "";
		Integer isActive = 1;
		Integer patient_id=0;
		List<Map<String, Object>> specializations = new ArrayList<>();

		if (roles.contains("ROLE_DOCTOR")) {
			try {
				is_profile = drrepo.isProfileUpdated(userDetails.getId());

				isActive = drrepo.isDoctorActive(userDetails.getId());

				name = drrepo.getProfileByUserId(userDetails.getId());
				specializations = drrepo.getDoctorSpecializationByUserId(userDetails.getId().intValue());
			} catch (Exception e) {
				System.out.println("role exception:" + e.getMessage());
			}

		} else if (roles.contains("ROLE_RECEPTION")) {
			is_profile = rrepo.isProfileUpdated(userDetails.getId());
			
			name = rrepo.getProfileByUserId(userDetails.getId());
			
		} else if (roles.contains("ROLE_TOKENOP")) {
			is_profile = tkoprepo.isProfileUpdated(userDetails.getId());
			
			name = tkoprepo.getProfileByUserId(userDetails.getId());
			
		}else if (roles.contains("ROLE_NURSE")) {
		    try {
		        is_profile = nrepo.isProfileUpdated(userDetails.getId());
		        isActive = nrepo.isNurseActive(userDetails.getId());
		        name = nrepo.getProfileNameByUserId(userDetails.getId());
		        if (name == null || name.trim().isEmpty()) {
		            name = userDetails.getUsername();
		        }
		    } catch (Exception e) {
		        System.out.println("role exception:" + e.getMessage());
		    }
		} else if (roles.contains("ROLE_CLINIC")) {

			name = hrepo.getProfileByUserId(userDetails.getId());
			isActive = hrepo.isHospitalActive(userDetails.getId());
			is_profile = 1;
			Integer hospitalId = hrepo.getHospitalIdByUserId(userDetails.getId().intValue());
			if (hospitalId != null) {
				specializations = hsrepo.getSpecializationsByHospital(hospitalId.intValue());
			} else {
				specializations = new ArrayList<>();
			}
		} else if(roles.contains("ROLE_PATIENT")){
			isActive = 1;
			is_profile = 1;
			name= prepo.getProfileByUserId(userDetails.getId());
			
			patient_id=prepo.getPatientIdByUserId(userDetails.getId());
		} else if(roles.contains("ROLE_SRAD")) {
			
			Radiologists radiologist = rrrepo.findByUserId(userDetails.getId().intValue());
			isActive = radiologist != null && radiologist.isIsactive() ?  1 : 0;
			is_profile = 1;
			
			name = rrrepo.getProfileByUserId(userDetails.getId());
		}else if(roles.contains("ROLE_RADASSIST")) {
			isActive = 1;
			is_profile = 1;
			
			name = sarepo.getProfileByUserId(userDetails.getId());
		}

		Integer scanCenterActive = screpo.findScanCenterActiveFlagByUsername(loginRequest.getUsername());
		if (scanCenterActive != null && scanCenterActive == 0) {
			isActive = 0;
		}

		Integer hospitalActive = hrepo.findHospitalActiveFlagByUsername(loginRequest.getUsername());
		if (hospitalActive != null && hospitalActive == 0) {
			isActive = 0;
		}

		if (isActive == null || isActive == 0) {
			
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new MessageResponse("Access denied! Your account is inactive. Please contact admin."));
		}


		if (roles.size() > 0) {
			return ResponseEntity.ok(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(),
					userDetails.getEmail(), roles, is_profile, name,patient_id,hospital_name,specializations));
		}

		return ResponseEntity.badRequest().body(new MessageResponse("Login failed!"));
	}


	
	//signup by healthid
//	@PostMapping("/signinPatient")
//	public ResponseEntity<?> authenticatePatient(@Valid @RequestParam String health_id,
//			HttpServletRequest servrequest) {
//
//		// Capture client IP address for logging
//		String remoteAddress = servrequest.getRemoteAddr();
//
//			
//			//check health id is exist
//			if((prepo.isHealthIdExist(health_id))>0) {
//				
//				//check is password set for this healthid
//				if((prepo.isPasswordSet(health_id))>0) {
//					
//					// Authenticate using Spring Security
//					Authentication authentication = authenticationManager.authenticate(
//							new UsernamePasswordAuthenticationToken(health_id, health_id));
//
//					// Store authentication in security context
//					SecurityContextHolder.getContext().setAuthentication(authentication);
//
//					// Generate JWT token for authenticated user
//					String jwt = jwtUtils.generateJwtToken(authentication);
//
//					// Extract logged-in user details
//					UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
//
//					// Fetch roles of the user
//					List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
//							.collect(Collectors.toList());
//
//					Integer is_profile = 0;
//
//					// get profile details by role
//					System.out.println("1---:" + roles);
//
//					System.out.println("id---:" + userDetails.getId()); 
//					System.out.println("role---:" + roles);
//
//					String name = "";
//					Integer isActive = 1;
//					
//					return ResponseEntity.ok(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(),
//							userDetails.getEmail(), roles, is_profile, name));
//					
//				}else {
//					String otp = String.valueOf((int) ((Math.random() * 900000) + 100000));
//					
//					//send mobile otp
////					String result = sendSms(mobileno);
////					System.out.println("result:" + result);
////					return ResponseEntity.status(HttpStatus.OK).body(otp);
//					
//					//send email otp
//					String result =sendSimpleEmail("buvaneshwaris@ridsys.in", "Email OTP", "OTP IS:"+otp);
//					
//					if(result.contains("Success")) {
//						return ResponseEntity.ok(new MessageResponse("OTP:"+otp));
//					}else {
//						return ResponseEntity.badRequest().body("Error:"+result);
//					}
//				}
//				
//				
//			}else {
//				return ResponseEntity.badRequest().body("Health ID not exisit");
//			}	
//	}
//	
//	//verify otp
//	@PostMapping("/verifyOTP")
//	public ResponseEntity<?> verifyOTP(@Valid @RequestParam String otp,
//			HttpServletRequest servrequest) {
//
//		// Capture client IP address for logging
//		String remoteAddress = servrequest.getRemoteAddr();
//
//		
//			//check health id is exist
//			if((prepo.isHealthIdExist(health_id))>0) {
//				String otp = String.valueOf((int) ((Math.random() * 900000) + 100000));
//				
//				//send mobile otp
////				String result = sendSms(mobileno);
////				System.out.println("result:" + result);
////				return ResponseEntity.status(HttpStatus.OK).body(otp);
//				
//				//send email otp
//				String result =sendSimpleEmail("buvaneshwaris@ridsys.in", "Email OTP", "OTP IS:"+otp);
//				
//				if(result.contains("Success")) {
//					return ResponseEntity.ok(new MessageResponse("OTP:"+otp));
//				}else {
//					return ResponseEntity.badRequest().body("Error:"+result);
//				}
//			}else {
//				return ResponseEntity.badRequest().body("Health ID not exisit");
//			}	
//	}
	
	

	
	@PostMapping("/signup")
	public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest,
			HttpServletRequest servrequest) {

		// Check if email already exists
		if (userRepository.existsByEmail(signUpRequest.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
		}

		// Map roles from request
		Set<String> strRoles = signUpRequest.getRole();

		Set<Role> roles = new HashSet<>();

		if (strRoles == null) {
			// Default role USER
			Role userRole = (Role) roleRepository.findByRole(ERole.ROLE_RECEPTION)
					.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
			roles.add(userRole);
		} else {
			// Assign roles based on request

			strRoles.forEach(role -> {
				System.out.print("role:" + role);

				switch (role) {

				case "ROLE_ADMIN":
					Role adminRole = (Role) roleRepository.findByRole(ERole.ROLE_ADMIN)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(adminRole);
					break;
				case "ROLE_DOCTOR":
					Role doctorRole = (Role) roleRepository.findByRole(ERole.ROLE_DOCTOR)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(doctorRole);
					break;
				case "ROLE_NURSE":
					Role nurseRole = (Role) roleRepository.findByRole(ERole.ROLE_NURSE)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(nurseRole);
					break;
				case "ROLE_CLINIC":
					Role clinicRole = (Role) roleRepository.findByRole(ERole.ROLE_CLINIC)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(clinicRole);
					break;
				case "ROLE_TOKENOP":
					Role tokenistRole = (Role) roleRepository.findByRole(ERole.ROLE_CLINIC)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(tokenistRole);
					break;
				default:

					Role userRole = (Role) roleRepository.findByRole(ERole.ROLE_RECEPTION)
							.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
					roles.add(userRole);
				}
			});
		}

		// Create new user's account
		User user = new User(signUpRequest.getEmail(), encoder.encode(signUpRequest.getPassword()),
				signUpRequest.getUsername(), signUpRequest.getPassword());
		user.setRoles(roles);
		userRepository.save(user);

		return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
	}

	@PostMapping("/resetPassword")
	public ResponseEntity<?> resetPassword(@RequestParam String email, String password) {

		userRepository.resetPassword(encoder.encode(password), password, email);

		return ResponseEntity.ok(new MessageResponse("Password Updated successfully!"));
	}
	 
	public String sendSms(String mobileNo) {
		String sender = "MRDSYS";
		String priority = "ndnd";
		String stype = "normal";
		String message = "Testing message";
		String user = "mrrtech";
		String pass = "123456";
		String username = "test";

		try {
			String encodedMessage = URLEncoder.encode(message, StandardCharsets.UTF_8.toString());

			String url = String.format(
					"http://bhashsms.com/api/sendmsg.php?user=%s&pass=%s&sender=%s&phone=%s&text=%s&priority=%s&stype=%s",
					user, pass, sender, mobileNo, encodedMessage, priority, stype);

			// Make HTTP GET request
			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

			// Log and return
			System.out.println("SMS API response: " + response.getBody());
			return username;

		} catch (Exception e) {
			System.out.println("Exception while sending SMS: " + e.getMessage());
			return null;
		}
	}
	
	public String sendSimpleEmail(String toEmail, String subject, String body) {
		try {

			
			final String user = "no-reply.rnet@ridsys.in";//change accordingly
			final String pass = "mkIBXbjrT&;J";
 
	        Properties props = new Properties();
	        props.put("mail.smtp.host", "mail.ridsys.in");//change accordingly
	        props.put("mail.smtp.auth", "true");
	        props.put("mail.smtp.port", "587");
	        Session session = Session.getInstance(props,
	                new javax.mail.Authenticator() {
	            protected PasswordAuthentication getPasswordAuthentication() {
	                return new PasswordAuthentication(user, pass);
	            }
	        });
	       
	            MimeMessage message = new MimeMessage(session);
	            message.setFrom(new InternetAddress(user));
	            message.setSubject(subject);
	            message.setText(body);
	            message.addHeader("MIME-Version", "1.0\\r\\n");
	            message.addHeader("Content-Type", "text/html");
	            message.addHeader("charset=", "ISO-8859-1\\r\\n");
	            
	         message.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
	         Transport.send(message);

			return "Mail Sent Successfully, Our Team Will Contact You Soon";
		}catch(Exception e) {
			System.out.println("Exception at sendSimpleEmail : "+e.getMessage());
			return e.getMessage();
		}

	}


}
