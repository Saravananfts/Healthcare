package com.HealthCare.service.impl;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import com.HealthCare.DTO.AllergiesDTO;
import com.HealthCare.DTO.BillingDTO;
import com.HealthCare.DTO.EntityData;
import com.HealthCare.DTO.MedicalRecordsDTO;
import com.HealthCare.DTO.MedicalReportsDTO;
import com.HealthCare.DTO.NotificationDTO;
import com.HealthCare.DTO.PDFHeader;
import com.HealthCare.DTO.PatientDTO;
import com.HealthCare.DTO.PrescriptonDTO;
import com.HealthCare.comm.ClinicalAlert;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.comm.FileStorageUtil;
import com.HealthCare.comm.RequestUtil;
import com.HealthCare.comm.VitalLogicService;
import com.HealthCare.model.ActivityLogs;
import com.HealthCare.model.ActivityType;
import com.HealthCare.model.AllergyType;
import com.HealthCare.model.AppConstants;
import com.HealthCare.model.AppointmentStatus;
import com.HealthCare.model.Appointments;
import com.HealthCare.model.Billing;
import com.HealthCare.model.BillingCancellations;
import com.HealthCare.model.BillingRefunds;
import com.HealthCare.model.Doctors;
import com.HealthCare.model.ERole;
import com.HealthCare.model.FStatus;
import com.HealthCare.model.MedicalRecords;
import com.HealthCare.model.MedicalReport;
import com.HealthCare.model.MedicalReportImages;
import com.HealthCare.model.MedicineMaster;
import com.HealthCare.model.MedicineTaper;
import com.HealthCare.model.MedicineTiming;
import com.HealthCare.model.PatientAllergies;
import com.HealthCare.model.PatientFollowups;
import com.HealthCare.model.PatientNotificationSettings;
import com.HealthCare.model.Patients;
import com.HealthCare.model.PaymentMode;
import com.HealthCare.model.PrescriptionMedicines;
import com.HealthCare.model.Prescriptions;
import com.HealthCare.model.ReminderType;
import com.HealthCare.model.ReminderUnit;
import com.HealthCare.model.Role;
import com.HealthCare.model.ScanCenterBilling;
import com.HealthCare.model.Severity;
import com.HealthCare.model.User;
import com.HealthCare.repository.ActivityLogsRepository;
import com.HealthCare.repository.BillingCancellationsRepository;
import com.HealthCare.repository.BillingRefundsRepository;
import com.HealthCare.repository.BillingRepository;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.repository.MasterBloodGroupsRepository;
import com.HealthCare.repository.MedicalRecordsRepository;
import com.HealthCare.repository.MedicalReportImagesRepository;
import com.HealthCare.repository.MedicalReportsRepository;
import com.HealthCare.repository.MedicineMasterRepository;
import com.HealthCare.repository.MedicineTaperRepository;
import com.HealthCare.repository.PatientAllergiesRepository;
import com.HealthCare.repository.PatientFollowupsRepository;
import com.HealthCare.repository.PatientNotificationSettingsRepository;
import com.HealthCare.repository.PatientsRepository;
import com.HealthCare.repository.PrescriptionMedicinesRepository;
import com.HealthCare.repository.PrescriptionsRepository;
import com.HealthCare.repository.ReceptionistRepository;
import com.HealthCare.repository.RoleRepository;
import com.HealthCare.repository.ScanCenterBillingRepository;
import com.HealthCare.repository.ScanPricingRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.request.SignupRequest;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.FuntionalUtil;
import com.HealthCare.service.PatientService;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
 
@Service 
public class PatientServiceImpl implements PatientService{
 
	@Autowired
	PatientsRepository prep;
	
	@Autowired
	MedicalRecordsRepository mrrepo;   
	
	@Autowired 
	DoctorsRepository drepo;
	 
	@Autowired
	PrescriptionsRepository prrepo;
	
	@Autowired
	MedicineMasterRepository mmrepo;
	
	@Autowired
	PrescriptionMedicinesRepository pmrrepo;
	
	@Autowired
	BillingRepository brepo;
	
	@Autowired
	UserRepository urepo;
		
	@Autowired
	MedicalReportsRepository mrr;
	
	@Autowired
	HospitalsRepository hrepo;
	
	@Autowired 
	ReceptionistRepository rrepo;
	
	@Autowired
	BillingRefundsRepository brr; 
	
	@Autowired
	BillingCancellationsRepository bcr;

	@Autowired
	PatientFollowupsRepository pfr;
	
	@Autowired
	ActivityLogsRepository arepo;
	
	@Autowired
	MasterBloodGroupsRepository mbgrepo;
	
	@Autowired
	PatientAllergiesRepository parepo;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	RoleRepository roleRepository;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	PatientNotificationSettingsRepository pnrepo;
	
	@Autowired
	FuntionalUtil funcUtil;
	
	@Autowired
	MedicineTaperRepository mtaper;
	
	@Autowired
	ScanCenterBillingRepository scbrepo;

	@Autowired
	ScanPricingRepository scanPricingRepository;
	
	@Autowired
	MedicalReportImagesRepository mrirepo;
	
	public String generateUHID(int hospital_id) {

		String prefix = "UH";
        int year = LocalDate.now().getYear();

        // Get last running number of this month
        Integer lastNo = prep.findLastUHIDofYear(prefix+year, hospital_id);

        int nextNo = (lastNo == null) ? 1 : lastNo + 1;

        // Format as YYYYMM-00001
//        return  prefix+year+ "-" + String.format("%07d", nextNo);
        return  prefix+year+ "-" + nextNo;
    }
	
	@Override
	public ResponseEntity<?> createPatient(PatientDTO pobj,String ipAddress,String deviceInfo) {
		
//		pobj.setIsdirect_booking(true);
		
		String currentdatetime = Dateformat.getCurrentDatetime();
		
		if(prep.existsByFisrtName(pobj.getFirst_name())) {
			if(prep.existsByLastName(pobj.getLast_name())) {
				if(prep.existsByPhone(pobj.getPhone())) {
					return ResponseEntity.badRequest().body(new MessageResponse("Patient already available!"));
				}
			}else {
				if(prep.existsByPhone(pobj.getPhone())) {
					return ResponseEntity.badRequest().body(new MessageResponse("Patient already available!"));
				}
			}
		}
		
		Integer hospital_id=urepo.getHospitalIdByUserId(pobj.getUser_id());
		String health_id=generateUHID(hospital_id);
		int user_id=0; 
		
		try {
			if (pobj.getEmail() != null && !pobj.getEmail().trim().isEmpty()) {
			if(prep.existsByEmail(pobj.getEmail())) {
				return ResponseEntity.badRequest().body(new MessageResponse("Email Already Exist"));
			} 
			 
			//insert in user table email id as username and health id as password  
			//signup call
			SignupRequest sobj=new SignupRequest();
			sobj.setUsername(pobj.getEmail());
			sobj.setPassword(health_id);
			sobj.setEmail(pobj.getEmail());
			
			
			String responce=signup(sobj);
			
			if(responce.contains("success")) {
				user_id=userRepository.getUserIdByEmail(pobj.getEmail());

			}else {
				return ResponseEntity.badRequest().body(new MessageResponse(responce));
			} 
			}else {
				
			}
			
		} catch (Exception e) {
			System.out.println("email id not exist:"+e.getMessage());
		}
				
		Patients p=new Patients();
		p.setUser_id(user_id);
		p.setFisrtName(pobj.getFirst_name());
		p.setLastName(pobj.getLast_name());
		p.setGender(pobj.getGender());
		p.setDob(pobj.getDob());
		p.setPhone(pobj.getPhone());
		p.setEmail(pobj.getEmail());
		p.setAddress(pobj.getAddress());
		p.setCreated_at(currentdatetime);
		p.setBlood_group_id(pobj.getBlood_group_id());
		p.setAlternate_contact(pobj.getAlt_phone());
		p.setEmergency_contact(pobj.getEmergency_contact());
		p.setHealth_id(generateUHID(hospital_id));
		
		
		try {
			p.setExisting_medical_conditions(pobj.getExisting_medical_conditions());
			p.setCurrent_medications(pobj.getCurrent_medications());
			p.setPast_surgeries_hospitalizations(pobj.getPast_surgeries_hospitalizations());
			p.setFamily_medical_history(pobj.getFamily_medical_history());
		} catch (Exception e) {
			System.out.println("error at medical history:"+e.getMessage());
		}
	
		
		p.setHospitalId(hospital_id);
		prep.save(p);
				
		try {
			//get allergy list
			if (pobj.getAllergy_list() != null) {
				for (Map<String, Object> allergy : pobj.getAllergy_list()) {
				
					PatientAllergies pa=new PatientAllergies();
					pa.setPatient_id(p.getId());
					pa.setAllergy_on((String)allergy.get("allergy_on"));
					pa.setAllergy_type(AllergyType.valueOf((String)allergy.get("allergy_type")));
					pa.setReaction((String)allergy.get("reaction"));
					pa.setSeverity(Severity.valueOf((String)allergy.get("severity")));
					
					parepo.save(pa);
				}
			}
		} catch (Exception e) {
			System.out.println("error at allergy history:"+e.getMessage());
		}
		    
		//check if prepaid or postpaid
		Integer isprepaid = null;
		try {
			if (pobj.getDoctor_id() > 0) {
				isprepaid = drepo.isPrepaid(pobj.getDoctor_id());
			}
		} catch (Exception e) {
			System.out.println("error at isprepaid:"+e.getMessage());
		}
			if(isprepaid != null && isprepaid==0) {
				
				if(pobj.isIsdirect_booking()) {										
					
					MedicalRecords mr=new MedicalRecords();
					//store symptoms in medical records by getting patient id
					if(mrrepo.isBooked(pobj.getAppointment_date(), pobj.getSlot_start(), pobj.getSlot_end(),pobj.getSession_id(),hospital_id)==0) {
						return ResponseEntity.badRequest().body(new MessageResponse("Booking is Closed!"));
					}else {
						//check already appointment added today
						if(mrrepo.isAppointmentAdded(pobj.getId(),pobj.getAppointment_date())==0) {
							
							try {
								
								//get token 
								Integer token=mrrepo.getToken(pobj.getAppointment_date(), pobj.getSlot_start(), pobj.getSlot_end(),hospital_id,pobj.getDoctor_id());
								
								mr.setDoctor_id(pobj.getDoctor_id());								
								mr.setPatientId(p.getId());
								mr.setSymptoms(pobj.getSymptoms());
								mr.setVisit_date(pobj.getAppointment_date());
								mr.setIs_close(false);
								mr.setCreated_at(currentdatetime);
								mr.setAppointment_time(pobj.getAppointment_date()+" "+pobj.getSlot_start());
								mr.setIsactive(true);
								mr.setToken(token+1);
								mr.setStatus(AppointmentStatus.CONFIRMED);
								mr.setSlot_start_time(pobj.getSlot_start());
								mr.setSlot_end_time(pobj.getSlot_end());
								
								
								mrrepo.save(mr);
								
								
								//add activity log
							    updateActivity(p.getId(), mr.getId(), "PATIENT_CREATED", "Patient Created:"+pobj.getFirst_name()+" "+pobj.getLast_name(), pobj.getUser_id(), ipAddress, deviceInfo);
								 
							    updateActivity(p.getId(), mr.getId(), "APPOINTMENT_CREATED", "Confirmed @:"+pobj.getAppointment_date()+" "+pobj.getSlot_start(), pobj.getUser_id(), ipAddress, deviceInfo);
							    
								
							} catch (Exception e) {
								System.out.println("Exception:"+e.getMessage());
								return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
							}
														
							//add entry in prescription for doctor update
							try {
								Prescriptions pr=new Prescriptions();
								pr.setDoctorId(mr.getDoctor_id());
								pr.setPatientId(p.getId());
								pr.setPrescription_date(new Dateformat().getCurrentDate());
								pr.setCreated_at(currentdatetime);
								pr.setMrId(mr.getId());
								
								prrepo.save(pr);
								
							} catch (Exception e) {
								// TODO: handle exception
							}
							
							try {
							//get doctor consultation fee
							double amount=drepo.getAmount(pobj.getDoctor_id());
							
							Billing b=new Billing();
							b.setMrId(mr.getId());
							b.setPatient_id(p.getId());
							b.setAmount(amount);							
							b.setBilling_date(Dateformat.getCurrentDate());
							b.setIs_paid(false);
									
							double tax=AppConstants.TAX;
							
							b.setBilling_no(generateBillingNo(hospital_id));
							b.setTax((amount)*(AppConstants.TAX/100));
							b.setTotal_amount(amount+b.getTax());
							
							brepo.save(b);
							
							
							//add activity log for Billing created
						    updateActivity(p.getId(), mr.getId(), "BILLING_CREATED", "Billing added for payment", pobj.getUser_id(), ipAddress, deviceInfo);

							
							}
							catch (Exception e) {
								System.out.println("Billing create Error :"+e.getMessage());
							}
							
							
							
							return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));

						}else {
							return ResponseEntity.badRequest().body(new MessageResponse("Appointment Already Added Today!"));
						}
						}
				}else {
					
					MedicalRecords mr=new MedicalRecords();
					if(mrrepo.isBooked(pobj.getAppointment_date(), pobj.getSlot_start(), pobj.getSlot_end(),pobj.getSession_id(),hospital_id)==0) {
						return ResponseEntity.badRequest().body(new MessageResponse("Booking is Closed!"));
					}else {
						System.out.println("start booking:"+pobj.getDoctor_id());
						//check already appointment added today
						if(mrrepo.isAppointmentAdded(pobj.getId(),pobj.getAppointment_date())==0) {
							//put log in appointment table with status booked means hold
							try {
						
								mr.setDoctor_id(pobj.getDoctor_id());					
								mr.setPatientId(p.getId());
								mr.setSymptoms(pobj.getSymptoms());
								mr.setVisit_date(pobj.getAppointment_date());
								mr.setIs_close(false);
								mr.setCreated_at(currentdatetime);
								mr.setAppointment_time(pobj.getAppointment_date()+" "+pobj.getSlot_start());
								mr.setIsactive(true);
								mr.setToken(0);
								mr.setStatus(AppointmentStatus.HOLD);		
								mr.setSlot_start_time(pobj.getSlot_start());
								mr.setSlot_end_time(pobj.getSlot_end());
								
								mrrepo.save(mr);	
							} catch (Exception e) {
								System.out.println("Exception:"+e.getMessage());
								return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
							}
							
							//add activity log
						    updateActivity(p.getId(), mr.getId(), "PATIENT_CREATED", "Patient Created:"+pobj.getFirst_name()+" "+pobj.getLast_name(), pobj.getUser_id(), ipAddress, deviceInfo);
							 
						    updateActivity(p.getId(), mr.getId(), "APPOINTMENT_CREATED", "Confirmed @:"+pobj.getAppointment_date()+" "+pobj.getSlot_start(), pobj.getUser_id(), ipAddress, deviceInfo);
						    
							
							try {
								Prescriptions pr=new Prescriptions();
								pr.setDoctorId(mr.getDoctor_id());
								pr.setPatientId(p.getId());
								pr.setPrescription_date(new Dateformat().getCurrentDate());
								pr.setCreated_at(currentdatetime);
								pr.setMrId(mr.getId());
								
								prrepo.save(pr);
								
							} catch (Exception e) {
								// TODO: handle exception
							}
							
							try {
							//get doctor consultation fee
							double amount=drepo.getAmount(pobj.getDoctor_id());
							
							Billing b=new Billing();
							b.setMrId(mr.getId());
							b.setPatient_id(p.getId());
							b.setAmount(amount);							
							b.setBilling_date(Dateformat.getCurrentDate());
							b.setIs_paid(false);
									
							double tax=AppConstants.TAX;
							
							b.setBilling_no(generateBillingNo(hospital_id));
							b.setTax((amount)*(AppConstants.TAX/100));
							b.setTotal_amount(amount+b.getTax());
							
							brepo.save(b);
							
							//add activity log for Billing created
							updateActivity(p.getId(), mr.getId(), "BILLING_CREATED","doctor consultation fee Billing Created",pobj.getUser_id(), ipAddress, deviceInfo);
						    
							}
							catch (Exception e) {
								System.out.println("Exception :"+e.getMessage());
							}
							
							return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));
						}else {
							return ResponseEntity.badRequest().body(new MessageResponse("Appointment Already Added Today!"));
						}	
						}
				}
	} else {
		MedicalRecords mr=new MedicalRecords();
		if(mrrepo.isBooked(pobj.getAppointment_date(), pobj.getSlot_start(), pobj.getSlot_end(),pobj.getSession_id(),hospital_id)==0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Booking is Closed!"));
		}else {
			System.out.println("start booking:"+pobj.getDoctor_id());
			//check already appointment added today
			if(mrrepo.isAppointmentAdded(pobj.getId(),pobj.getAppointment_date())==0) {
				//put log in appointment table with status booked means hold
				try {
			
					mr.setDoctor_id(pobj.getDoctor_id());					
					mr.setPatientId(p.getId());
					mr.setSymptoms(pobj.getSymptoms());
					mr.setVisit_date(pobj.getAppointment_date());
					mr.setIs_close(false);
					mr.setCreated_at(currentdatetime);
					mr.setAppointment_time(pobj.getAppointment_date()+" "+pobj.getSlot_start());
					mr.setIsactive(true);
					mr.setToken(0);
					mr.setStatus(AppointmentStatus.HOLD);	
					mr.setSlot_start_time(pobj.getSlot_start());
					mr.setSlot_end_time(pobj.getSlot_end());
					
					mrrepo.save(mr);	
				} catch (Exception e) {
					System.out.println("Exception:"+e.getMessage());
					return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
				}
				
				try {
					Prescriptions pr=new Prescriptions();
					pr.setDoctorId(mr.getDoctor_id());
					pr.setPatientId(p.getId());
					pr.setPrescription_date(new Dateformat().getCurrentDate());
					pr.setCreated_at(currentdatetime);
					pr.setMrId(mr.getId());
					
					prrepo.save(pr);
					
				} catch (Exception e) {
					// TODO: handle exception
				}
				
				//get doctor consultation fee
				double amount=drepo.getAmount(pobj.getDoctor_id());
				
				Billing b=new Billing();
				b.setMrId(mr.getId());
				b.setPatient_id(p.getId());
				b.setAmount(amount);							
				b.setBilling_date(Dateformat.getCurrentDate());
				b.setIs_paid(false);
						
				double tax=AppConstants.TAX;
				
				b.setBilling_no(generateBillingNo(hospital_id));
				b.setTax((amount)*(AppConstants.TAX/100)); 
				b.setTotal_amount(amount+b.getTax());
				
				brepo.save(b);
				
				//add activity log
			    updateActivity(p.getId(), mr.getId(), "PATIENT_CREATED", "Patient Created:"+pobj.getFirst_name()+" "+pobj.getLast_name(), pobj.getUser_id(), ipAddress, deviceInfo);
				 
			    updateActivity(p.getId(), mr.getId(), "APPOINTMENT_CREATED", "Confirmed @:"+pobj.getAppointment_date()+" "+pobj.getSlot_start(), pobj.getUser_id(), ipAddress, deviceInfo);
				
				//add activity log for Billing created
				updateActivity(p.getId(), mr.getId(), "BILLING_CREATED","doctor consultation fee Billing Created",pobj.getUser_id(), ipAddress, deviceInfo);
				
				return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));
			}else {
				return ResponseEntity.badRequest().body(new MessageResponse("Appointment Already Added Today!"));
			}	
			}
	
	}
	}
	
	public String signup(SignupRequest signUpRequest) {
		String responce="";
		
		// Check if email already exists
		if (userRepository.existsByEmail(signUpRequest.getEmail())) {
			responce="Error: Email is already in use!";
			return responce;
		}

		Set<Role> roles = new HashSet<>();

		Role patientrole = (Role) roleRepository.findByRole(ERole.ROLE_PATIENT).orElseThrow(() -> new RuntimeException("Error: Role is not found."));
		roles.add(patientrole);
		
		// Create new user's account
		User user = new User(signUpRequest.getEmail(),encoder.encode(signUpRequest.getPassword()),signUpRequest.getUsername(),signUpRequest.getPassword());
		user.setRoles(roles);
		userRepository.save(user);
		
		responce="User registered successfully!";
		
		return responce;
		
	}
	
	public void updateActivity(int patient_id,int mr_id,String type,String message,int user_id,String ip_address,String device_info) {
		try {
			
			ActivityLogs log = new ActivityLogs();
		    log.setPatient_id(patient_id);
		    log.setMedical_record_id(mr_id);
		    log.setActivity_type(ActivityType.valueOf(type));
		    log.setActivity_message(message);
		    log.setPerformed_by(user_id);
		    log.setRole(urepo.getRoleNameByUserId(user_id));
		    log.setIp_address(ip_address);
		    log.setDevice_info(device_info);
		    arepo.save(log);
			
		} catch (Exception e) {
			System.out.println("Exception at updateAcitity:"+e.getMessage());
		}
	}
	
	@Override
	public List<Map<String, Object>> getAllPatients(String role,int user_id) {
		List<Map<String, Object>> mlist=new ArrayList<>();
		System.out.println("before");
		try {
			
			EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
			 
			List<Map<String, Object>> list = mrrepo.getMedicalRecordsList(ed.getHospital_id(),ed.getDoctor_id());
			
			for (Map<String, Object> map : list) {
				
				Map<String, Object> mm=new HashMap<>(map);
				
				Map<String, Object> vitals=new HashMap<>();
				vitals.put("bpm", 0);
				vitals.put("temp", 0);
				vitals.put("bp", 0);
				vitals.put("sugar", 0);
				
				List<Map<String, Object>> medications=new ArrayList<>();
				
				mm.put("medications",medications);
				mm.put("vitals", vitals);
				mlist.add(mm);
				
			}
			

			System.out.println("List size = " + mlist.size());

			if (mlist.isEmpty()) {
			    System.out.println("No records found");
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		

		// TODO Auto-generated method stub
//		List<PatientVisitDTO> list_patient=mrrepo.getMedicalRecordsList();
//		System.out.println("size:"+list_patient.size());
		return mlist;
	}
	
	

	@Override
	public ResponseEntity<?> setPrescriptions(PrescriptonDTO probj,String ipAddress,String deviceInfo) {
		 
		try {
			
			//update 
			Integer user_id=prrepo.getDoctorUserIdByMrId(probj.getMr_id());
			
			//get hospital_id by patient_id
			Integer hospital_id=prep.getHospitalId(probj.getPatient_id());
			if(probj.getMedications().size()==0) {
				//add test to be order
				try {
					
					for (Map<String, Object> p : probj.getReports()) {
						
						int report_type_id=Integer.parseInt(p.get("report_type_id").toString());
						
						//check test already ordered
						if(mrr.isTestOrderedAlready(probj.getPatient_id(), report_type_id)>0) {
							System.out.print("Test Already Ordered");
						}else {
							MedicalReport mobj = new MedicalReport();
							
							   
						    int center_id=0;
							int service_id=0;
							double base_price=0;
							double margin_price=0;
							try {
								
								
								center_id=Integer.parseInt(p.get("center_id").toString());
																
								service_id=Integer.parseInt(p.get("service_id").toString());
															
								base_price=Double.parseDouble(p.get("base_price").toString());
								margin_price=calculateScanMarginPrice(hospital_id, center_id, report_type_id, base_price);
								
								mobj.setCenter_id(center_id);
								mobj.setService_id(service_id);
								mobj.setBase_price(base_price);
								mobj.setMargin_price(margin_price);
								
								
								
							} catch (Exception e) {
								System.out.println("Exception at margin params get:"+e.getMessage());
							}
							
						    mobj.setReportTypeId(report_type_id);
						    mobj.setMrId(probj.getMr_id());
						    mobj.setPatientId(probj.getPatient_id());
						    mrr.save(mobj);
						    try {   	
					    		if(center_id>0) {
					    			MedicalReport savedReport = mrr.save(mobj);
								    autoCreateScanCenterBilling(savedReport);
					    		}							    	    
						} catch (Exception e) {
							// TODO: handle exception
						}
						}
					}
					
				} catch (Exception e) {
					System.out.println("Exception at Test to be order:"+e.getMessage());
				}
				
				//update medical records
		    	mrrepo.updateMedicalRecordsById(probj.getDiagnosis(), probj.getAdvice(), probj.getMr_id());
		    	//insert into followup
		    	try {
		    		if(probj.getFollowup_date()!=null) {
		    			
		    			//check having followup for that mr_id
		    			if(pfr.isFollowupAdded(probj.getMr_id())<=0) {
		    				PatientFollowups pf=new PatientFollowups();
					    	pf.setMedical_record_id(probj.getMr_id());
					    	pf.setPatient_id(probj.getPatient_id());
					    	pf.setFollowup_date(probj.getFollowup_date());
					    	pf.setNotes("SOS");
					    	pf.setStatus(FStatus.PENDING);
					    	pf.setCreated_at(Dateformat.getCurrentDatetime());	
					    	pfr.save(pf);
		    			}else {
		    				pfr.updateFollowupDate(probj.getFollowup_date(), probj.getMr_id());
		    			}
				    	
				    	//add activity log for insert into followup
				    	
				    	updateActivity(probj.getPatient_id(), probj.getMr_id(),"FOLLOWUP_STATUS_CHANGED" , "Followup confirmed on "+probj.getFollowup_date(), user_id, ipAddress, deviceInfo);
				    	
			    	}
				} catch (Exception e) {
					System.out.print("Exception at followup:"+e.getMessage());
				}
		    	
		    	return ResponseEntity.ok(new MessageResponse("Test/Report Added successfully!"));
		    	
			}else {

				
				//check is prescription is updated already
				if(prrepo.isPrecrptionClosed(probj.getMr_id())>0) {
							
					//update prescriptions
					try {
						prrepo.updatePrescriptionByMRId(probj.getDiagnosis(), probj.getAdvice(), probj.getMr_id());
					} catch (Exception e) {
						System.out.print("Exception at PRESCRIPTIONS:"+e.getMessage());
					}

					
					for (Map<String, Object> p : probj.getMedications()) {
					    MedicineMaster mobj = new MedicineMaster();
					    
					    String medicine_name=new RequestUtil().getString(p.get("name").toString());
					    String dosage=new RequestUtil().getString(p.get("dosage").toString());
					    String timing=new RequestUtil().getString(p.get("timing").toString());
					    int duration=new RequestUtil().getInteger(p.get("duration").toString());
					    String frequency=new RequestUtil().getString(p.get("frequency")).toString();
					    int is_taper=new RequestUtil().getInteger(p.get("is_taper").toString());
					    int prescription_medicine_id=new RequestUtil().getInteger(p.get("prescription_medicine_id").toString());
					    
					    
					    mobj.setMedicineName(medicine_name);
					    mobj.setStrength(dosage);

					    try {
						    mobj.setHospitalId(hospital_id);
						} catch (Exception e) {
						}

						//insert into medicine_master
					    MedicineMaster m=new MedicineMaster();
					    try {
					    	try {
//					    		  if(mmrepo.existsByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id)) {			    
					    			if(mmrepo.isMedicineExist(mobj.getMedicineName(), hospital_id)>0) {
					    			  MedicineMaster mi=mmrepo.getMedicineByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id);
					    			  m.setId(mi.getId());
					    			  m.setStrength(mobj.getStrength());
					    		  }else {
							    		m=mmrepo.save(mobj); 
					    		  }			    	
							} catch (Exception e) {
								System.out.println("Exception at save:"+e.getMessage());
							}
					    	
					    	
					    	//check if already medicine
					    	if(pmrrepo.isAvilableByPrescriptionId(m.getId(),prrepo.getIdByMrId(probj.getMr_id()))>0) {
					    	
					    		//update
					    		pmrrepo.updateMedicineByPrescriptionId(m.getStrength(),timing, duration, frequency, m.getId(), prrepo.getIdByMrId(probj.getMr_id()));
					    		
					    		
					    		//update taper
						    	try {
						    	  	//check if taper exist
									if(is_taper>0) {
										
										Object taperObj = p.get("taper");

							            if (taperObj != null && taperObj instanceof List) {

							                List<Map<String, Object>> taperList =
							                        (List<Map<String, Object>>) taperObj;

							                for (Map<String, Object> taper : taperList) {

							                	MedicineTaper mto=new RequestUtil().getTapper(taper);

							                     //check the same object already available
							                	 if(mtaper.isTaperExist(mto.getId())>0) {
							                		 
							                		 mtaper.updateMedicineByPrescriptionId(mto.getDosage(), mto.getTiming(), mto.getDays(), mto.getFrequency(), mto.getId());
							                		 
							                	 }else {
							                         // 🔹 Insert into taper table					                     
								                     MedicineTaper mt=new MedicineTaper();
								                     mt.setPrescription_medicine_id(prescription_medicine_id);
								                     mt.setSequence_order(mto.getSequence_order());
								                     mt.setDosage(mto.getDosage());
								                     mt.setDays(mto.getDays());
								                     mt.setFrequency(mto.getFrequency());
								                     mt.setTiming(mto.getTiming());
								                     mtaper.save(mto); 
							                	 }
							                	
							   
							                }
							            }
										
									}
						    		
						    		
						    		
								} catch (Exception e) {
									System.out.println("Exception at medicine taper:"+e.getMessage());
								}
						    	
					    		
					    	}else {
					    		//insert into prescription_medicines
						    	PrescriptionMedicines pm=new PrescriptionMedicines();
						    	try {
						    		pm.setPrescription_id(prrepo.getIdByMrId(probj.getMr_id()));
								} catch (Exception e) {
									System.out.println("Exception at mrrid:"+e.getMessage());
								}
						    	
						    	pm.setMedicine_id(m.getId()); 
						    	pm.setDosage(m.getStrength());
						    	pm.setTiming(MedicineTiming.valueOf(timing));
						    	pm.setFrequency(frequency);
						    	pm.setDuration_days(duration);
						    	pm.setInstructions(probj.getAdvice());
						    	
						    	pmrrepo.save(pm);	
						    	
						    	
						    	
						    	//check if taper exist
						    	try {
						    		if(is_taper>0) {
						    		Object taperObj = p.get("taper");

						            if (taperObj != null && taperObj instanceof List) {

						                List<Map<String, Object>> taperList =
						                        (List<Map<String, Object>>) taperObj;

						                for (Map<String, Object> taper : taperList) {

						                	MedicineTaper mto=new RequestUtil().getTapper(taper);

						                     // 🔹 Insert into taper table					                     
						                     MedicineTaper mt=new MedicineTaper();
						                     mt.setPrescription_medicine_id(pm.getId());
						                     mt.setSequence_order(mto.getSequence_order());
						                     mt.setDosage(mto.getDosage());
						                     mt.setDays(mto.getDays());
						                     mt.setFrequency(mto.getFrequency());
						                     mt.setTiming(mto.getTiming());
						                     mtaper.save(mt);
						                }
						            }
						    		}
						    		
								} catch (Exception e) {
									System.out.println("Exception at medicine taper:"+e.getMessage());
								}
						    	
					    	}
					    		
					    	
					    	
					    	
						} catch (Exception e) {
							System.out.println("Exception at medicine:"+e.getMessage());
						}
					    
					}
			    	updateActivity(probj.getPatient_id(), probj.getMr_id(), "PRESCRIPTION_ADDED", "Prescrption updated", user_id, ipAddress, deviceInfo);

					//add test to be order
					try {
						
						for (Map<String, Object> p : probj.getReports()) {
							
							int report_type_id=Integer.parseInt(p.get("report_type_id").toString());
							
							
							
							//check test already ordered
							if(mrr.isTestOrderedAlready(probj.getPatient_id(), report_type_id)>0) {
								System.out.print("Test Already Ordered");
							}else {
								MedicalReport mobj = new MedicalReport();
							    mobj.setReportTypeId(report_type_id);
							    mobj.setMrId(probj.getMr_id());
							    mobj.setPatientId(probj.getPatient_id());
							    
							    int center_id=0;
								int service_id=0;
								double base_price=0;
								double margin_price=0;
								try {
									
									
									center_id=Integer.parseInt(p.get("center_id").toString());
									
									System.out.println("center_id:"+center_id);
									
									service_id=Integer.parseInt(p.get("service_id").toString());
									
									System.out.println("service_id:"+service_id);
									
									base_price=Double.parseDouble(p.get("base_price").toString());
									margin_price=calculateScanMarginPrice(hospital_id, center_id, report_type_id, base_price);
									
									mobj.setCenter_id(center_id);
									mobj.setService_id(service_id);
									mobj.setBase_price(base_price);
									mobj.setMargin_price(margin_price);
									
								} catch (Exception e) {
									System.out.println("Exception at margin params get:"+e.getMessage());
								}
							    
							    mrr.save(mobj);
							    try {   	
						    		if(center_id>0) {
						    			MedicalReport savedReport = mrr.save(mobj);
									    autoCreateScanCenterBilling(savedReport);
						    		}							    	    
							} catch (Exception e) {
								// TODO: handle exception
							}
							}
						}
						
					} catch (Exception e) {
						System.out.println("Exception at Test to be order:"+e.getMessage());
					}
					
					//update medical records
			    	mrrepo.updateMedicalRecordsById(probj.getDiagnosis(), probj.getAdvice(), probj.getMr_id());
			    	//insert into followup
			    	try {
			    		if(probj.getFollowup_date()!=null) {
			    			
			    			//check having followup for that mr_id
			    			if(pfr.isFollowupAdded(probj.getMr_id())<=0) {
			    				PatientFollowups pf=new PatientFollowups();
						    	pf.setMedical_record_id(probj.getMr_id());
						    	pf.setPatient_id(probj.getPatient_id());
						    	pf.setFollowup_date(probj.getFollowup_date());
						    	pf.setNotes("SOS");
						    	pf.setStatus(FStatus.PENDING);
						    	pf.setCreated_at(Dateformat.getCurrentDatetime());	
						    	pfr.save(pf);
			    			}else {
			    				pfr.updateFollowupDate(probj.getFollowup_date(), probj.getMr_id());
			    			}
					    	
					    	//add activity log for insert into followup
					    	
					    	updateActivity(probj.getPatient_id(), probj.getMr_id(),"FOLLOWUP_STATUS_CHANGED" , "Followup confirmed on "+probj.getFollowup_date(), user_id, ipAddress, deviceInfo);
					    	
				    	}
					} catch (Exception e) {
						System.out.print("Exception at followup:"+e.getMessage());
					}
					
					return ResponseEntity.ok().body(new MessageResponse("Prescription Updated!")); 
				}else {
					
					//update prescriptions
					try {
						prrepo.updatePrescriptionByMRId(probj.getDiagnosis(), probj.getAdvice(), probj.getMr_id()); 
					} catch (Exception e) {
						System.out.print("Exception at PRESCRIPTIONS:"+e.getMessage());
					}

					
					for (Map<String, Object> p : probj.getMedications()) {
						
						 	String medicine_name=new RequestUtil().getString(p.get("name").toString());
						    String dosage=new RequestUtil().getString(p.get("dosage").toString());
						    String timing=new RequestUtil().getString(p.get("timing").toString());
						    int duration=new RequestUtil().getInteger(p.get("duration").toString());
						    String frequency=new RequestUtil().getString(p.get("frequency")).toString();
						
					    MedicineMaster mobj = new MedicineMaster();
					    mobj.setMedicineName(medicine_name);
					    mobj.setStrength(dosage);
					    try {
						    mobj.setHospitalId(hospital_id);
						} catch (Exception e) {
						}

						//insert into medicine_master
					    MedicineMaster m=new MedicineMaster();
					    try {
					    	try {
//					    		  if(mmrepo.existsByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id)) {			    
					    			if(mmrepo.isMedicineExist(mobj.getMedicineName(), hospital_id)>0) {
					    			  System.out.println("if medicine name::"+mobj.getMedicineName()+" hospital_id:"+hospital_id);
					    			  MedicineMaster mi=mmrepo.getMedicineByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id);
					    			  m.setId(mi.getId());
					    			  m.setStrength(mobj.getStrength());
					    		  }else {
					    				System.out.println("emedicine name::"+mobj.getMedicineName()+" hospital_id:"+hospital_id);
							    		m=mmrepo.save(mobj); 
					    		  }			    	
							} catch (Exception e) {
								System.out.println("Exception at save:"+e.getMessage());
							}
					    					    	
					    	//insert into prescription_medicines
					    	PrescriptionMedicines pm=new PrescriptionMedicines();
					    	try {
					    		pm.setPrescription_id(prrepo.getIdByMrId(probj.getMr_id()));
							} catch (Exception e) {
								System.out.println("Exception at mrrid:"+e.getMessage());
							}
					    	
					    	pm.setMedicine_id(m.getId()); 
					    	pm.setDosage(m.getStrength());
//					    	pm.setFrequency_per_day(((String)p.get("frequency")));
					    	pm.setTiming(MedicineTiming.valueOf(timing));
					    	pm.setFrequency(frequency);
					    	pm.setDuration_days(duration);
					    	pm.setInstructions(probj.getAdvice());
					    	
					    	pmrrepo.save(pm);	
					    	
					    	//check if taper exist
					    	try { 
								
					    		Object taperObj = p.get("taper");

					            if (taperObj != null && taperObj instanceof List) {

					                List<Map<String, Object>> taperList =
					                        (List<Map<String, Object>>) taperObj;

					                for (Map<String, Object> taper : taperList) {

					                	MedicineTaper mto=new RequestUtil().getTapper(taper);

					                     // 🔹 Insert into taper table					                     
					                     MedicineTaper mt=new MedicineTaper();
					                     mt.setPrescription_medicine_id(pm.getId());
					                     mt.setSequence_order(mto.getSequence_order());
					                     mt.setDosage(mto.getDosage());
					                     mt.setDays(mto.getDays()); 
					                     mt.setFrequency(mto.getFrequency());
					                     mt.setTiming(mto.getTiming());
					                     mtaper.save(mt);
					                }
					            }
					    		
					    		
							} catch (Exception e) {
								System.out.println("Exception at medicine taper:"+e.getMessage());
							}
					    	
				    	
					    	
					    	updateActivity(probj.getPatient_id(), probj.getMr_id(), "PRESCRIPTION_ADDED", "Prescrption updated", user_id, ipAddress, deviceInfo);
					    	
					    	
						} catch (Exception e) {
							System.out.println("Exception at medicine:"+e.getMessage());
						}
					    
					}
					
					//add test to be order
					try {
						
						for (Map<String, Object> p : probj.getReports()) {
							
							int report_type_id=Integer.parseInt(p.get("report_type_id").toString());
							
							//check test already ordered
							if(mrr.isTestOrderedAlready(probj.getPatient_id(), report_type_id)>0) {
								System.out.print("Test Already Ordered");
							}else {
								MedicalReport mobj = new MedicalReport();
							    mobj.setReportTypeId(report_type_id);
							    mobj.setMrId(probj.getMr_id());
							    mobj.setPatientId(probj.getPatient_id());
							    
							    int center_id=0;
								int service_id=0;
								double base_price=0;
								double margin_price=0;
								try {
									
									center_id=Integer.parseInt(p.get("center_id").toString());
									
									System.out.println("center_id:"+center_id);
									
									service_id=Integer.parseInt(p.get("service_id").toString());
									
									System.out.println("service_id:"+service_id);
									
									base_price=Double.parseDouble(p.get("base_price").toString());
									margin_price=calculateScanMarginPrice(hospital_id, center_id, report_type_id, base_price);
									
									mobj.setCenter_id(center_id);
									mobj.setService_id(service_id);
									mobj.setBase_price(base_price);
									mobj.setMargin_price(margin_price);
									
								} catch (Exception e) {
									System.out.println("Exception at margin params get:"+e.getMessage());
								}
							    
							    mrr.save(mobj);
							    try {   	
							    		if(center_id>0) {
							    			MedicalReport savedReport = mrr.save(mobj);
										    autoCreateScanCenterBilling(savedReport);
							    		}							    	    
								} catch (Exception e) {
									// TODO: handle exception
								}
							   
							}
						}
						
					} catch (Exception e) {
						System.out.println("Exception at Test to be order:"+e.getMessage());
					}
					
					//update medical records
			    	mrrepo.updateMedicalRecordsById(probj.getDiagnosis(), probj.getAdvice(), probj.getMr_id());
			    	//insert into followup
			    	try {
			    		if(probj.getFollowup_date()!=null) {
			    			
			    			//check having followup for that mr_id
			    			if(pfr.isFollowupAdded(probj.getMr_id())<=0) {
			    				PatientFollowups pf=new PatientFollowups();
						    	pf.setMedical_record_id(probj.getMr_id());
						    	pf.setPatient_id(probj.getPatient_id());
						    	pf.setFollowup_date(probj.getFollowup_date());
						    	pf.setNotes("SOS");
						    	pf.setStatus(FStatus.PENDING);
						    	pf.setCreated_at(Dateformat.getCurrentDatetime());	
						    	pfr.save(pf);
			    			}else {
			    				pfr.updateFollowupDate(probj.getFollowup_date(), probj.getMr_id());
			    			}
					    	
					    	//add activity log for insert into followup
					    	
					    	updateActivity(probj.getPatient_id(), probj.getMr_id(),"FOLLOWUP_STATUS_CHANGED" , "Followup confirmed on "+probj.getFollowup_date(), user_id, ipAddress, deviceInfo);
					    	
				    	}
					} catch (Exception e) {
						System.out.print("Exception at followup:"+e.getMessage());
					}
			    	

					
					return ResponseEntity.ok(new MessageResponse("Prescription Added successfully!"));
				}
			}
			
			
			
		} catch (Exception e) {
			System.out.println("Exception at set prescription:"+e.getMessage());
		}
		
		return null;
	}
	
	

	@Override
	public ByteArrayInputStream generatePrescriptionPdf(int mr_id) {
		
		Map<String,Object> pm=prrepo.getPrescriptionByMrId(mr_id);
		
		 try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

	            Document document = new Document(PageSize.A5, 40, 40, 40, 40);
	            PdfWriter.getInstance(document, baos);
	            document.open();

	            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
	            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
	            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10);

	            // Hospital Header
	            Paragraph title = new Paragraph(pm.get("hospital_name")+"\n", titleFont);
	            title.setAlignment(Element.ALIGN_CENTER);
	            document.add(title);

	            Paragraph sub = new Paragraph("Complete Family Health Care\n\n", normalFont);
	            sub.setAlignment(Element.ALIGN_CENTER);
	            document.add(sub);

	            // Doctor Details
	            document.add(new Paragraph("Dr."+pm.get("doctor_name")+" , "+pm.get("qualification_code")+" ("+pm.get("specialization_name")+")", headerFont));
	            document.add(new Paragraph("Reg No: TNMC/12345", normalFont));
	            document.add(new Paragraph("Phone: +91 "+pm.get("doctor_contact")+" | "+pm.get("email")+"\n\n", normalFont));

	            // Patient Info
	            document.add(new Paragraph("Patient Name : "+pm.get("patient_name"), normalFont));
	            document.add(new Paragraph("Health ID : "+pm.get("health_id"), normalFont));
	            document.add(new Paragraph("Age / Gender : "+pm.get("age")+" / "+pm.get("gender"), normalFont));
	            document.add(new Paragraph("Date : " + LocalDate.now() + "\n\n", normalFont));

	            // Diagnosis
	            document.add(new Paragraph("Diagnosis", headerFont));
	            document.add(new Paragraph(""+pm.get("diagnosis")+"\n\n", normalFont));

	            // Medicine Table
//	            PdfPTable table = new PdfPTable(5);
	            PdfPTable table = new PdfPTable(4);
	            table.setWidthPercentage(100);
//	            table.setWidths(new int[]{3, 2, 2, 3, 2});
	            table.setWidths(new int[]{3, 2, 3, 2});

	            List<Map<String,Object>> mlist=mmrepo.getMedicineRecords(mr_id);
	            
	            addHeader(table, "Medicine");
	            addHeader(table, "Dosage");
	            addHeader(table, "Frequency");
//	            addHeader(table, "Timing");
	            addHeader(table, "Duration");
	            
	            for(int i=0;i<mlist.size();i++) {
	            	
	            	Map<String,Object> m=mlist.get(i);
	            	
	            	addCell(table, m.get("medicine_name").toString());
	            	addCell(table, m.get("dosage").toString());
		            addCell(table, m.get("frequency").toString());
//		            addCell(table, m.get("timing").toString());
		            addCell(table, m.get("duration_days").toString()+" Days");
	            	
	            }
	            
	            

	            document.add(table);

	            // Advice
	            document.add(new Paragraph("\nAdvice", headerFont));
	            document.add(new Paragraph(
	                    "• "+pm.get("prescription")+"\n" ,
	                    normalFont));
	            try {
	            	 String followup_date=prrepo.getFollowupDate(mr_id);
	 	            if(followup_date!=null) {
	 	            	 //followup
	 		            document.add(new Paragraph("\nNext Followup", headerFont));
	 		            document.add(new Paragraph(
	 		            		 "• "+followup_date+"\n" ,
	 			                    normalFont));
	 	            }else {
	 	            	 //followup
	 		            document.add(new Paragraph("\nNext Followup", headerFont));
	 		            document.add(new Paragraph(
	 		                    "• Seen on Symptoms",normalFont));
	 	            }
				} catch (Exception e) {
					System.out.println("exception at followup prescription:"+e.getMessage());
				}
	           
	           
	            
	            // Signature
	            Paragraph sign = new Paragraph("Doctor Signature\nDr. "+pm.get("doctor_name"), normalFont);
	            sign.setAlignment(Element.ALIGN_RIGHT);
	            document.add(sign);

	            document.close();
	            return new ByteArrayInputStream(baos.toByteArray());
 
	        } catch (Exception e) {
	            throw new RuntimeException("Error generating PDF", e);
	        }
		
	}
	
	private void addHeader(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text));
        cell.setBackgroundColor(Color.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }

    private void addCell(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }

	@Override
	public ResponseEntity<?> payBilling(BillingDTO bobj,String ipAddress,String deviceInfo) {
		
		Integer doctor_id=0;
		Integer hospital_id=0;
		
		System.out.println("Mr id:"+bobj.getMr_id());
		
		doctor_id=brepo.getDoctorIdByMrId(bobj.getMr_id());
		
		System.out.println("doctor id:"+doctor_id);
		
		hospital_id=drepo.getHospitalIdById(doctor_id);
		
		System.out.println("hospital id:"+hospital_id);

		//check inc_gst
		if(drepo.inc_gst(doctor_id)==0) {
			//without gst
			if(brepo.isPaidByMrId(bobj.getMr_id())>0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Payment Already Done!"));
			}else {
				
				if(bobj.getAmount()!=0) {
					double tax=0;

					brepo.updateBilling(bobj.getAmount(),bobj.getPayment_mode(),generateBillingNo(hospital_id),tax, bobj.getAmount()+tax, bobj.getMr_id());
					
					//add activity log for Payment Updated
					updateActivity(bobj.getPatient_id(), bobj.getMr_id(),"PAYMENT_UPDATED" ,"Payment done Rs:"+bobj.getAmount()+tax, bobj.getUser_id(), ipAddress, deviceInfo);
					
				    
				}else {
					return ResponseEntity.badRequest().body(new MessageResponse("Payment Not Done!"));
				}
				
			
				
				return ResponseEntity.ok(new MessageResponse("Paid Successfully!"));
			}
			
		}else {
			//with gst
			
			if(brepo.isPaidByMrId(bobj.getMr_id())>0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Payment Already Done!"));
			}else {
				
				if(bobj.getAmount()!=0) {
					double tax=	(bobj.getAmount())*(AppConstants.TAX/100);

					brepo.updateBilling(bobj.getAmount(),bobj.getPayment_mode(),generateBillingNo(hospital_id),tax, bobj.getAmount()+tax, bobj.getMr_id());
					//add activity log for Payment Updated
					updateActivity(bobj.getPatient_id(), bobj.getMr_id(),"PAYMENT_UPDATED" ,"Payment done Rs:"+bobj.getAmount()+tax, bobj.getUser_id(), ipAddress, deviceInfo);
				}else {
					return ResponseEntity.badRequest().body(new MessageResponse("Payment Not Done!"));
				}
				return ResponseEntity.ok(new MessageResponse("Paid Successfully!"));
			}
		}
		
		
				
	
	}
	
	public String generateBillingNo(int hospital_id) {

        // Current YYYYMM
        String yearMonth = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMM"));

        // Get last running number of this month
        Integer lastNo = brepo.findLastBillNoOfMonth(yearMonth,hospital_id);

        int nextNo = (lastNo == null) ? 1 : lastNo + 1;

        // Format as YYYYMM-00001
        return yearMonth + "-" + String.format("%05d", nextNo);
    }

	@Override
	public ByteArrayInputStream generateBill(int mr_id) {

		Map<String,Object> bill=brepo.getBillingInfoByMrId(mr_id);
	        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
	        	
	        	Document document = new Document(PageSize.A4);
	            PdfWriter.getInstance(document, baos);

	            document.open(); 

	            // Font Styles
	            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.BLACK);
	            Font subHeaderFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.DARK_GRAY);

	            // Header
	            Paragraph title = new Paragraph(bill.get("hospital_name").toString(), headerFont);
	            title.setAlignment(Element.ALIGN_CENTER);
	            document.add(title);

	            document.add(new Paragraph(" ")); // Spacer

	            // Patient & Bill Info
	            document.add(new Paragraph("Patient Name: " + bill.get("patient_name").toString()));
	            document.add(new Paragraph("Health ID: " + bill.get("health_id").toString()));
	            document.add(new Paragraph(((Integer.parseInt(bill.get("is_refund").toString())>0) ? "Credit Note No: " : "Invoice No: ") + bill.get("billing_no").toString()));
	            if ((Integer.parseInt(bill.get("is_refund").toString())>0)) {
	                document.add(new Paragraph("Original Invoice Ref: " + bill.get("billing_no").toString())); // The missing refund column/detail
	                document.add(new Paragraph("Refund Status: PROCESSED", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.BLUE)));
	            }
	            document.add(new Paragraph("Date: "+bill.get("billing_date").toString()));
	            document.add(new Paragraph(" ")); 

	            // Billing Table (6 Columns)
	            PdfPTable table = new PdfPTable(5);
	            table.setWidthPercentage(100);
	            table.setWidths(new float[]{3.0f, 1.5f, 1.0f, 1.5f, 1.5f});

	            // Table Headers
	            String[] headers = {"Description", "Price", "GST %", "GST Amt", "Total"};
	            for (String header : headers) {
	                PdfPCell cell = new PdfPCell(new Phrase(header, subHeaderFont));
	                cell.setBackgroundColor(Color.LIGHT_GRAY);
	                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	                table.addCell(cell);
	            }

	            // Bill Data Row
	            table.addCell(Boolean.parseBoolean(bill.get("is_refund").toString()) ? "Refund: Consultation Fee" : "Doctor Consultation Fee");
	            table.addCell(bill.get("amount").toString());
	            	            
	            if(Integer.parseInt(bill.get("inc_gst").toString())>0) { 
		            table.addCell(AppConstants.TAX_Percentage);    // GST is 0
		            table.addCell(bill.get("tax").toString());  // GST Amt is 0
		            table.addCell(bill.get("total_amount").toString());

		            document.add(table);

		            // Grand Total Section
		            Paragraph total = new Paragraph("\nGrand Total: "+bill.get("total_amount").toString(), subHeaderFont);
		            total.setAlignment(Element.ALIGN_RIGHT);
		            document.add(total);
	            }else {
		            table.addCell("0%");    // GST is 0
		            table.addCell("0.00");  // GST Amt is 0
		            table.addCell(bill.get("amount").toString());

		            document.add(table);

		            // Grand Total Section
		            Paragraph total = new Paragraph("\nGrand Total: "+bill.get("amount").toString(), subHeaderFont);
		            total.setAlignment(Element.ALIGN_RIGHT);
		            document.add(total);
	            }

	            // Statutory Note
	            document.add(new Paragraph("\n\nNote: As per Govt Notification, health services are exempt from GST (0%)."));

	            document.close();
	            return new ByteArrayInputStream(baos.toByteArray());

	        } catch (Exception e) {
	            throw new RuntimeException("Error generating bill PDF", e);
	        }
	    }

		private void addRow(PdfPTable table, String label, String value) {
        table.addCell(new PdfPCell(new Phrase(label)));
        table.addCell(new PdfPCell(new Phrase(value)));
		}

		    private void addCell(PdfPTable table, String text, Font font) {
		        table.addCell(new PdfPCell(new Phrase(text, font)));
		    }

			@Override
			public ByteArrayInputStream getPatientHistoryPDF(String from_date, String to_date) {
				
			    try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

		            Document document = new Document(PageSize.A4, 40, 40, 40, 40);
		            PdfWriter.getInstance(document, baos);
		            document.open();
		            
		            PDFHeader.addHeader(document, from_date, to_date);

		            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
		            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
		            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
			        Font reportFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);

		          
		            List<Map<String,Object>> patients=prep.getPatientHistoryforPDF(from_date, to_date);
		            
		            
		         // ---------------- REPORT NAME ----------------
			        Paragraph reportTitle = new Paragraph("\nPatient History Report\n", reportFont);
			        reportTitle.setAlignment(Element.ALIGN_CENTER);
			        document.add(reportTitle);
		            
		            // Loop patients (MASTER ROWS)
		            for (Map<String, Object> patient : patients) {

		                // ---------------- PATIENT HEADER ----------------
		                PdfPTable patientTable = new PdfPTable(4);
		                patientTable.setWidthPercentage(100);
		                patientTable.setSpacingBefore(10);
		                patientTable.setWidths(new int[]{3, 1, 2, 3});

		                addCell(patientTable, "Name", headerFont);
		                addCell(patientTable, patient.get("patient_name").toString(), normalFont);
		                addCell(patientTable, "Age", headerFont);
		                addCell(patientTable, patient.get("age").toString(), normalFont);

		                addCell(patientTable, "Gender", headerFont);
		                addCell(patientTable, patient.get("gender").toString(), normalFont);
		                addCell(patientTable, "Phone", headerFont);
		                addCell(patientTable, patient.get("phone").toString(), normalFont);

		                addCell(patientTable, "Diagnosis", headerFont);
		                PdfPCell diag = new PdfPCell(new Phrase(patient.get("diagnosis").toString(), normalFont));
		                diag.setColspan(3);
		                patientTable.addCell(diag);

		                document.add(patientTable);

		                // ---------------- MEDICINE SUB TABLE ----------------
		                PdfPTable medTable = new PdfPTable(5);
		                medTable.setWidthPercentage(95);
		                medTable.setSpacingBefore(5);
		                medTable.setWidths(new int[]{3, 2, 2, 2, 2});

		                addHeader(medTable, "Medicine");
		                addHeader(medTable, "Dosage");
		                addHeader(medTable, "Frequency");
		                addHeader(medTable, "Duration");
		                addHeader(medTable, "Timing");
		                
		                
		                List<Map<String,Object>> mlist=mmrepo.getMedicineRecords(Integer.parseInt(patient.get("mr_id").toString()));

		                
		                for (Map<String,Object> med : mlist) {
		                    medTable.addCell(med.get("medicine_name").toString());
		                    
		                    medTable.addCell(med.get("dosage").toString());
		                    
		                    medTable.addCell(med.get("frequency").toString());
		                    medTable.addCell(med.get("duration_days").toString()+" Days");
		                    medTable.addCell(med.get("timing").toString());
		                                 
		                }
//		                System.out.print("medicine list0----:");
		                document.add(medTable);
		                document.add(new Paragraph("\n"));
		            }

		            document.close();
		            return new ByteArrayInputStream(baos.toByteArray());

		        } catch (Exception e) {
		            throw new RuntimeException("Failed to generate patient history PDF", e);
		        }
			}

			@Override
			public List<Map<String, Object>> getAllPatientsByUserId(int user_id) {
				
			
				List<Map<String, Object>> mlist=new ArrayList<>();
//				System.out.println("before");
				try {
					List<Map<String, Object>> list = mrrepo.getMedicalRecordsListByUserId(user_id);
					
					for (Map<String, Object> map : list) {
						
						Map<String, Object> mm=new HashMap<>(map);
						
						Map<String, Object> vitals=new HashMap<>();
						vitals.put("bpm", 0);
						vitals.put("temp", 0);
						vitals.put("bp", 0);
						vitals.put("sugar", 0);
						
						List<Map<String, Object>> medications=new ArrayList<>();
						
						mm.put("medications",medications);
						mm.put("vitals", vitals);
						mlist.add(mm);
						
					}
					

//					System.out.println("List size = " + mlist.size());

					if (mlist.isEmpty()) {
					    System.out.println("No records found");
					}
				
				
				
			}catch (Exception e) {
				
			}
				return mlist;
			}

			
			

			@Override
			public List<Map<String, Object>> getPatientsByMobile(String mobile, int user_id) {
				
				Integer hospital_id=urepo.getHospitalIdByUserId(user_id);
				 
				return prep.getPatientDetailsByMobile(hospital_id,mobile);
				
			}

			@Override
			public ResponseEntity<?> makeAppointment(PatientDTO pdto,String ipAddress,String deviceInfo) {
						
//				pdto.setIsdirect_booking(true);
				
				String currentdatetime = Dateformat.getCurrentDatetime();
							
				//getting booking condition check
				Integer isprepaid=drepo.isPrepaid(pdto.getDoctor_id());
				
				int hospital_id=drepo.getHospitalIdById(pdto.getDoctor_id());
				
				if(isprepaid==0) {
					
					if(pdto.isIsdirect_booking()) {
						
						//put log in appointment table with status booked means hold
						
						MedicalRecords mr=new MedicalRecords();
						//store symptoms in medical records by getting patient id
						if(mrrepo.isBooked(pdto.getAppointment_date(), pdto.getSlot_start(), pdto.getSlot_end(),pdto.getSession_id(),hospital_id)==0) {
							return ResponseEntity.badRequest().body(new MessageResponse("Booking is Closed!"));
						}else {
//							System.out.println("start booking:"+pdto.getDoctor_id());
							//check already appointment added today
							if(mrrepo.isAppointmentAdded(pdto.getId(),pdto.getAppointment_date())==0) {
								
								try {
									
									//get token 
									Integer token=mrrepo.getToken(pdto.getAppointment_date(), pdto.getSlot_start(), pdto.getSlot_end(),hospital_id,pdto.getDoctor_id());
									
									mr.setDoctor_id(pdto.getDoctor_id());																		
									mr.setPatientId(pdto.getId());
									mr.setSymptoms(pdto.getSymptoms());
									mr.setVisit_date(pdto.getAppointment_date());
									mr.setIs_close(false);
									mr.setCreated_at(currentdatetime);
									mr.setAppointment_time(pdto.getAppointment_date()+" "+pdto.getSlot_start());
									mr.setIsactive(true);
									mr.setStatus(AppointmentStatus.CONFIRMED);
									mr.setToken(token+1);
									mr.setSlot_start_time(pdto.getSlot_start());
									mr.setSlot_end_time(pdto.getSlot_end()); 
									
//									System.out.println(pdto.getAppointment_date()+" "+pdto.getSlot_start());
									
									mrrepo.save(mr);
									 
								    updateActivity(pdto.getId(), mr.getId(), "APPOINTMENT_CREATED", "Confirmed @:"+pdto.getAppointment_date()+" "+pdto.getSlot_start(), pdto.getUser_id(), ipAddress, deviceInfo);

									
									if(pdto.getMr_id()!=0) {
									    pfr.updateFollowupCompleteStatus(pdto.getMr_id());
									    
									  	//add activity log for FOLLOWUP_STATUS_CHANGED									 
									    updateActivity(pdto.getId(), mr.getId(), "FOLLOWUP_STATUS_CHANGED", "Followup completed", pdto.getUser_id(), ipAddress, deviceInfo);
									}
									
									
								} catch (Exception e) {
									System.out.println("Exception:"+e.getMessage());
									return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
								}
								
																
								//add entry in prescription for doctor update
								try {
									Prescriptions pr=new Prescriptions();
									pr.setDoctorId(mr.getDoctor_id());
									pr.setPatientId(pdto.getId());
									pr.setPrescription_date(pdto.getAppointment_date());
									pr.setCreated_at(currentdatetime);
									pr.setMrId(mr.getId());
									
									prrepo.save(pr);																	
									
								} catch (Exception e) {
									System.out.println("Exception:"+e.getMessage());
								}
								
								
								//get doctor consultation fee
								double amount=drepo.getAmount(pdto.getDoctor_id());
								
								Billing b=new Billing();
								b.setMrId(mr.getId());
								b.setPatient_id(pdto.getId());
								b.setAmount(amount);							
								b.setBilling_date(Dateformat.getCurrentDate());
								b.setIs_paid(false);
										
								double tax=AppConstants.TAX;
								
								b.setBilling_no(generateBillingNo(hospital_id));
								b.setTax((amount)*(AppConstants.TAX/100));
								b.setTotal_amount(amount+b.getTax());
								
								brepo.save(b);
								//add activity log for Billing created
								ActivityLogs log = new ActivityLogs();
							    log.setPatient_id(pdto.getId());
							    log.setMedical_record_id(mr.getId());
							    log.setActivity_type(ActivityType.BILLING_CREATED);
							    log.setActivity_message("Billing  Created");
							    log.setPerformed_by(pdto.getUser_id());
							    log.setRole(urepo.getRoleNameByUserId(pdto.getUser_id()));
							    log.setIp_address(ipAddress);
							    log.setDevice_info(deviceInfo);
							    arepo.save(log);
							    
							    updateActivity(pdto.getId(), mr.getId(), "BILLING_CREATED", "Billing created for payment", pdto.getUser_id(), ipAddress, deviceInfo);
								
								return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));
			
							}else {
								return ResponseEntity.badRequest().body(new MessageResponse("Appointment Already Added Today!"));
							}
							}
						
					}else {
						
						//put log in appointment table with status booked means hold
						MedicalRecords mr=new MedicalRecords();
						//store symptoms in medical records by getting patient id
						if(mrrepo.isBooked(pdto.getAppointment_date(), pdto.getSlot_start(), pdto.getSlot_end(),pdto.getSession_id(),hospital_id)==0) {
							return ResponseEntity.badRequest().body(new MessageResponse("Booking is Closed!"));
						}else {
//							System.out.println("start booking:"+pdto.getDoctor_id());
							//check already appointment added today
							if(mrrepo.isAppointmentAdded(pdto.getId(),pdto.getAppointment_date())==0) {
								
								try {
															
									mr.setDoctor_id(pdto.getDoctor_id());																		
									mr.setPatientId(pdto.getId());
									mr.setSymptoms(pdto.getSymptoms());
									mr.setVisit_date(pdto.getAppointment_date());
									mr.setIs_close(false);
									mr.setCreated_at(currentdatetime);
									mr.setAppointment_time(pdto.getAppointment_date()+" "+pdto.getSlot_start());
									mr.setIsactive(true);
									mr.setStatus(AppointmentStatus.HOLD);
									mr.setToken(0);
									mr.setSlot_start_time(pdto.getSlot_start());
									mr.setSlot_end_time(pdto.getSlot_end());
									
									System.out.println(pdto.getAppointment_date()+" "+pdto.getSlot_start());
									
									mrrepo.save(mr);
									
								    updateActivity(pdto.getId(), mr.getId(), "APPOINTMENT_CREATED", "Confirmed @:"+pdto.getAppointment_date()+" "+pdto.getSlot_start(), pdto.getUser_id(), ipAddress, deviceInfo);

									
									if(pdto.getMr_id()!=0) {
									    pfr.updateFollowupCompleteStatus(pdto.getMr_id());
									  //add activity log for FOLLOWUP_STATUS_CHANGED
										ActivityLogs log = new ActivityLogs();
									    log.setPatient_id(pdto.getId());
									    log.setMedical_record_id(pdto.getMr_id());
									    log.setActivity_type(ActivityType.FOLLOWUP_STATUS_CHANGED);
									    log.setActivity_message("followup status changed");
									    log.setPerformed_by(pdto.getUser_id());
									    log.setRole(urepo.getRoleNameByUserId(pdto.getUser_id()));
									    log.setIp_address(ipAddress);
									    log.setDevice_info(deviceInfo);
									    arepo.save(log);
									    
									    
									    
									}
									
									Prescriptions pr=new Prescriptions();
									pr.setDoctorId(mr.getDoctor_id());
									pr.setPatientId(pdto.getId());
									pr.setPrescription_date(pdto.getAppointment_date());
									pr.setCreated_at(currentdatetime);
									pr.setMrId(mr.getId());
									
									prrepo.save(pr);
									
									//get doctor consultation fee
									double amount=drepo.getAmount(pdto.getDoctor_id());
									
									Billing b=new Billing();
									b.setMrId(mr.getId());
									b.setPatient_id(pdto.getId());
									b.setAmount(amount);							
									b.setBilling_date(Dateformat.getCurrentDate());
									b.setIs_paid(false);
											
									double tax=AppConstants.TAX;
									
									b.setBilling_no(generateBillingNo(hospital_id));
									b.setTax((amount)*(AppConstants.TAX/100));
									b.setTotal_amount(amount+b.getTax());
									
									brepo.save(b);
									
								    updateActivity(pdto.getId(), mr.getId(), "BILLING_CREATED", "Billing created for payment", pdto.getUser_id(), ipAddress, deviceInfo);

									
								} catch (Exception e) {
									System.out.println("Exception:"+e.getMessage());
									return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
								}
								
								return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));
			
							}else {
								return ResponseEntity.badRequest().body(new MessageResponse("Appointment Already Added Today!"));
							}
						}
					}
						
					
					
				}else {
					
					//put log in appointment table with status booked means hold
					MedicalRecords mr=new MedicalRecords();
					//store symptoms in medical records by getting patient id
					if(mrrepo.isBooked(pdto.getAppointment_date(), pdto.getSlot_start(), pdto.getSlot_end(),pdto.getSession_id(),hospital_id)==0) {
						return ResponseEntity.badRequest().body(new MessageResponse("Booking is Closed!"));
					}else {
//						System.out.println("start booking:"+pdto.getDoctor_id());
						//check already appointment added today
						if(mrrepo.isAppointmentAdded(pdto.getId(),pdto.getAppointment_date())==0) {
							
							try {
																
								mr.setDoctor_id(pdto.getDoctor_id());																	
								mr.setPatientId(pdto.getId());
								mr.setSymptoms(pdto.getSymptoms());
								mr.setVisit_date(pdto.getAppointment_date());
								mr.setIs_close(false);
								mr.setAppointment_time(pdto.getAppointment_date()+" "+pdto.getSlot_start());
								mr.setIsactive(true);
								mr.setStatus(AppointmentStatus.HOLD);
								mr.setToken(0);
								mr.setSlot_start_time(pdto.getSlot_start());
								mr.setSlot_end_time(pdto.getSlot_end());
								
//								System.out.println(pdto.getAppointment_date()+" "+pdto.getSlot_start());
								
								mrrepo.save(mr);
								
							    updateActivity(pdto.getId(), mr.getId(), "APPOINTMENT_CREATED", "Confirmed @:"+pdto.getAppointment_date()+" "+pdto.getSlot_start(), pdto.getUser_id(), ipAddress, deviceInfo);
								
								Prescriptions pr=new Prescriptions();
								pr.setDoctorId(mr.getDoctor_id());
								pr.setPatientId(pdto.getId());
								pr.setPrescription_date(pdto.getAppointment_date());
								pr.setCreated_at(currentdatetime);
								pr.setMrId(mr.getId());
								
								prrepo.save(pr);
								
								if(pdto.getMr_id()!=0) {
								    pfr.updateFollowupCompleteStatus(pdto.getMr_id());
								  //add activity log for FOLLOWUP_STATUS_CHANGED
								    updateActivity(pdto.getId(), mr.getId(), "FOLLOWUP_STATUS_CHANGED", "Followup completed", pdto.getUser_id(), ipAddress, deviceInfo);
								}
								
								//get doctor consultation fee
								double amount=drepo.getAmount(pdto.getDoctor_id());
								
								Billing b=new Billing();
								b.setMrId(mr.getId());
								b.setPatient_id(pdto.getId());
								b.setAmount(amount);							
								b.setBilling_date(Dateformat.getCurrentDate());
								b.setIs_paid(false);
										
								double tax=AppConstants.TAX;
								
								b.setBilling_no(generateBillingNo(hospital_id));
								b.setTax((amount)*(AppConstants.TAX/100));
								b.setTotal_amount(amount+b.getTax());
								
								brepo.save(b);
								
							    updateActivity(pdto.getId(), mr.getId(), "BILLING_CREATED", "Billing created for payment", pdto.getUser_id(), ipAddress, deviceInfo);

								
							} catch (Exception e) {
								System.out.println("Exception:"+e.getMessage());
								return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
							}
							
							return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));
		
						}else {
							return ResponseEntity.badRequest().body(new MessageResponse("Appointment Already Added Today!"));
						}
					}
				
				}				
			}
 
			@Override
			public ResponseEntity<?> setVitals(MedicalRecordsDTO mdto,String ipAddress ,String deviceInfo) {
				try {
					
					//check is prescription is updated already
//					if(prrepo.isPrecrptionClosed(mdto.getId())>0) {
//						return ResponseEntity.badRequest().body(new MessageResponse("Appointment is closed!")); 
//					} 
					
					int patient_id=mrrepo.getPatientIdByMrId(mdto.getId());
					
					double bmi=calculateBMI(mdto.getWeight_kg(), mdto.getHeight_cm());
					System.out.println("bmi:"+bmi);
					
					mrrepo.updateVitalsById(mdto.getHeight_cm(), mdto.getWeight_kg(), mdto.getBp_systolic(), mdto.getBp_diastolic(), mdto.getSugar_level(), mdto.getSugar_type(),mdto.getTemperature(),mdto.getPulse_rate(),mdto.getSpo2(),mdto.getRespiratory_rate(),bmi, mdto.getId());
					
				    updateActivity(patient_id, mdto.getId(), "VITALS_UPDATED", "Billing created for payment", mdto.getUser_id(), ipAddress, deviceInfo);
					
					return ResponseEntity.ok(new MessageResponse("Vitals Added successfully!"));
					
				} catch (Exception e) {
					System.out.println("exception:"+e.getMessage());
					return ResponseEntity.ok(new MessageResponse("Something wrong in Vitals!"));
				}
			}
			
					public double calculateBMI(double weightKg, double heightCm) {
					    if (heightCm <= 0 || weightKg <= 0) {
					        return 0.0;
					    }
					    
					    // Convert cm to meters
					    double heightMeters = heightCm / 100.0;
					    
					    // BMI Formula
					    double bmi = weightKg / (heightMeters * heightMeters);
					    
					    // Round to 2 decimal places
					    return Math.round(bmi * 100.0) / 100.0;
					}

			@Override
			public List<Map<String, Object>> getPatientProfileByMedicalRecordId(int patient_id, int mr_id) {
			    List<Map<String, Object>> finalResponse = new ArrayList<>();
			    
			    try { 
			        // 1. Resolve mr_id if not provided
			        if (mr_id == 0) {
			            mr_id = mrrepo.getMaxMrIdByPatientId(patient_id);
			        }

			        // 2. Fetch Patient Details & Vitals (This should be a single row)
			        List<Map<String, Object>> patientDetails = prep.getPatientDetails(patient_id, mr_id);
			         
			        if (patientDetails != null && !patientDetails.isEmpty()) {
			            Map<String, Object> vitalsMap = new HashMap<>(patientDetails.get(0)); // Use HashMap to allow putting new keys

			            // 3. Extract & Clean Vitals (Using your SQL Alias names)
			            // Note: We use doubleValue() because MySQL numeric types often map to Double/BigDecimal
			            int pulse = getInt(vitalsMap.get("pulse_rate"));
			            int spo2 = getInt(vitalsMap.get("spo2"));
			            int resp = getInt(vitalsMap.get("respiratory_rate"));
			            double temp = getDouble(vitalsMap.get("temperature"));
			            int systolic = getInt(vitalsMap.get("bp_systolic"));
			            double sugar = getDouble(vitalsMap.get("sugar_level"));
			            String sugarType = String.valueOf(vitalsMap.get("sugar_type"));

			            // 4. Calculate BMI manually if not in SQL
			            double weight = getDouble(vitalsMap.get("weight_kg"));
			            double height = getDouble(vitalsMap.get("height_cm"));
			            double bmi = 0;
			            if (height > 0) {
			                bmi = Math.round((weight / Math.pow(height / 100, 2)) * 100.0) / 100.0;
			            }
			            vitalsMap.put("bmi", bmi);

			            // 5. Generate Alerts
			            VitalLogicService vs = new VitalLogicService(); 
			            List<ClinicalAlert> alertsList = vs.analyzeVitals(pulse, spo2, resp, temp, bmi, systolic, sugar, sugarType);
			            
			            List<Map<String, Object>> alertData = convertAlertsToMap(alertsList);
			            
			            // Add cleaned map and alerts to response
			            vitalsMap.put("alerts", alertData);
			        
			            
			            //add taper also
			            List<Map<String, Object>> mlist=mmrepo.getMedicineRecords(mr_id);
			        	// 🔹 Attach taper object inside each medication           	    
		           	 	List<Map<String, Object>> modifiedList = new ArrayList<>();

			            for (Map<String, Object> medicine : mlist) {

			                // 🔹 Create new modifiable map
			                Map<String, Object> newMedicine = new HashMap<>(medicine);

			                Integer pmId = Integer.parseInt(
			                        medicine.get("prescription_medicine_id").toString()
			                );

			                List<Map<String, Object>> taperList =
			                        mtaper.getTaperByPrescriptionMedicineId(pmId);

			                newMedicine.put("taper", taperList);

			                modifiedList.add(newMedicine);
			            }
			            vitalsMap.put("medicines", modifiedList);
//			            vitalsMap.put("reports", mmrepo.getMedicalReports(mr_id));
			            vitalsMap.put("reports", mmrepo.getMedicalReports(patient_id));
			            vitalsMap.put("allergy_list", parepo.getPatientAllergy(patient_id));
			            
			            finalResponse.add(vitalsMap);
			        }

//			        // 6. Add Medicines and Reports (Added AFTER vital logic to avoid loop crashes)
//			        finalResponse.addAll(mmrepo.getMedicineRecords(mr_id));
//			        finalResponse.addAll(mmrepo.getMedicalReports(mr_id));

			        return finalResponse;

			    } catch (Exception e) {
			        // Log the full stack trace so you can see exactly which line failed
			        e.printStackTrace(); 
			        return finalResponse;
			    }
			}

			// Helper methods to prevent NullPointer and Cast Exceptions
			private int getInt(Object val) {
			    if (val == null) return 0;
			    return Integer.parseInt(val.toString());
			}

			private double getDouble(Object val) {
			    if (val == null) return 0.0;
			    return Double.parseDouble(val.toString());
			}

			public List<Map<String, Object>> convertAlertsToMap(List<ClinicalAlert> alerts) {
			    return alerts.stream().map(alert -> {
			        Map<String, Object> map = new HashMap<>();
			        map.put("indication", alert.getIndication());
			        map.put("status", alert.getStatus());
			        map.put("action", alert.getAction());
			        map.put("vitals", alert.getVital());
			        return map;
			    }).collect(Collectors.toList());
			}
			
			@Override
			public List<Map<String, Object>> getPatientProfileHistory(int patient_id) {
				List<Map<String, Object>> finalresponce = new ArrayList<>();
				try {
					List<Map<String, Object>> history=prep.getPatientHistoryByPatientId(patient_id);
					
					for (Map<String, Object> map : history) {
						
					    Map<String, Object> vitalsMap = new HashMap<>(map); // Use HashMap to allow putting new keys
//			            						
						
						//add taper also
			            List<Map<String, Object>> mlist=mmrepo.getMedicineRecords(Integer.parseInt(vitalsMap.get("mr_id").toString()));
			        	// 🔹 Attach taper object inside each medication           	    
		           	 	List<Map<String, Object>> modifiedList = new ArrayList<>();

			            for (Map<String, Object> medicine : mlist) {

			                // 🔹 Create new modifiable map
			                Map<String, Object> newMedicine = new HashMap<>(medicine);

			                Integer pmId = Integer.parseInt(
			                        medicine.get("prescription_medicine_id").toString()
			                );

			                List<Map<String, Object>> taperList =
			                        mtaper.getTaperByPrescriptionMedicineId(pmId);

			                newMedicine.put("taper", taperList);

			                modifiedList.add(newMedicine);
			            }
			            vitalsMap.put("medicines", modifiedList);
						
//			            vitalsMap.put("medicines", mmrepo.getMedicineRecords(Integer.parseInt(vitalsMap.get("mr_id").toString())));

			            
			            vitalsMap.put("reports", mmrepo.getMedicalReportsByMrId(Integer.parseInt(vitalsMap.get("mr_id").toString())));
						
			            finalresponce.add(vitalsMap);
					}
					
					//get test to be ordered
					
					//get medications
					
					
					return finalresponce;
				} catch (Exception e) {
					System.out.println("exception :"+e.getMessage());
					return finalresponce;
				}
			}

			@Override
			public List<Map<String, Object>> getMedicationsByMrid(int mr_id) {
				return mmrepo.getMedicineRecords(mr_id);
			}

			private String rootErrorMessage(Throwable t) {
				if (t == null) return "Unknown error";
				Throwable root = t;
				while (root.getCause() != null && root.getCause() != root) {
					root = root.getCause();
				}
				String msg = root.getMessage();
				return (msg == null || msg.trim().isEmpty()) ? root.toString() : msg.trim();
			}

			@Override 
			public ResponseEntity<?> uploadReport(MultipartFile file, MedicalReportsDTO mrobj,String ipAddress,String deviceInfo) {
				try {
					
					//check is prescription is updated already
//					if(prrepo.isPrecrptionClosed(mrobj.getMr_id())>0) {
//						return ResponseEntity.badRequest().body(new MessageResponse("Appoitment is closed!")); 
//					}
					
					String currentdatetime = Dateformat.getCurrentDatetime();
					String storedData = FileStorageUtil.storeFile(file, mrobj.getPatient_id(), mrobj.getMr_id());
			        String[] parts = storedData.split("\\|");
			        
					if(mrobj.getReport_id()==0) {
						 	MedicalReport report = new MedicalReport();
					        report.setMrId(mrobj.getMr_id());
					        report.setPatientId(mrobj.getPatient_id());
					        report.setReportTypeId(mrobj.getReport_type_id());
					        report.setReportName(mrobj.getReport_name());
					        report.setRemarks(mrobj.getRemarks()); 
					        report.setUploadedBy(mrobj.getUser_id());
					        report.setFilePath(parts[0]);
					        report.setFileName(parts[1]);
					        report.setUploadedDate(currentdatetime);
					        report.setTestNumber(mrobj.getTestNumber());
					        report.setPriority(mrobj.getPriority());
//					        report.setOrderedDate(currentdatetime);
					        report.setIs_uploaded(true);
					        report.setIs_created(false);
					        report.setIs_completed(true);
					        
					        mrr.save(report);
			        }else {
			        	mrr.updateReportStatus(mrobj.getReport_name(), parts[0], parts[1], mrobj.getRemarks(), mrobj.getUser_id(), mrobj.getReport_id(),mrobj.getPriority(),mrobj.getTestNumber(),mrobj.getImpression(),mrobj.getNotes(),mrobj.getScanned_by());
			        }
			       
			        
			        
			        	//add activity log for patient create
					    updateActivity(mrobj.getPatient_id(), mrobj.getMr_id(), "REPORT_UPLOADED", "Report uploaded:"+mrobj.getReport_name(), mrobj.getUser_id(), ipAddress, deviceInfo);

			        
			        return ResponseEntity.ok(new MessageResponse("Reports Added successfully!"));
				} catch (Exception e) {
					// Return the root DB/filesystem error so UI can show a meaningful message.
					return ResponseEntity.badRequest().body(new MessageResponse("Failed to Upload: " + rootErrorMessage(e)));
				}
		        
				
			}

			@Override
			public List<Map<String, Object>> getReportTypes(Integer category_id,Integer center_id) {
				if(center_id!=null) {
					return mrr.getReportTypesByCategory(center_id, category_id);
				}
				return mrr.getReportTypesByCategory(category_id);
			}
			
			

			@Override
			public List<Map<String, Object>> getRecentPatientList(String role, int user_id) {
				
				EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
				
				return prep.getDashboardRecentPatientList(ed.getHospital_id(), ed.getDoctor_id());
			}
			
			

			@Override
			public ResponseEntity<?> cancelRefund(int mr_id, int user_id, String reason,double amount) {
				
				try {
					
					Integer billing_id=brepo.getBillingIdByMrid(mr_id);
//					System.out.print("billing id:"+billing_id);
					
					try {
						if(billing_id==null) {
							billing_id=0;
						}
					} catch (Exception e) {
						// TODO: handle exception
					}
					
					if(billing_id!=0) {
						
						Integer ispaid=brepo.isPaid(billing_id);
						String currentdatetime = Dateformat.getCurrentDatetime();
						
						if(ispaid==1) {
							
							//refund
							
							double refund_amount=brepo.getRefundAmount(billing_id);
						
							BillingRefunds br=new BillingRefunds();
							br.setBilling_id(billing_id);
							br.setRefund_date(currentdatetime);
							br.setRefund_amount(refund_amount);
							br.setRefunded_by(user_id);
							br.setRefund_reason(reason);
							brr.save(br);
							
							
							return ResponseEntity.ok(new MessageResponse("Payment is Refunded!"));
							
						}else {
							
							//cancel
							
							BillingCancellations bc=new BillingCancellations();
							bc.setBilling_id(billing_id);
							bc.setCancelled_at(currentdatetime);
							bc.setCancelled_by(user_id);
							bc.setCancelled_reason(reason);
							bcr.save(bc);
							
							brepo.updateBillingCancel(billing_id);
							
							return ResponseEntity.ok(new MessageResponse("Billing is Cancelled!"));
						}
						
					}else {
						
						
//						System.out.print("billing id:"+billing_id);
												
						return ResponseEntity.badRequest().body(new MessageResponse("Billing failed, Payment not avilable!"));
					}
					
				} catch (Exception e) {
					System.out.println("Exception on cancel/refund:"+e.getMessage());
					return ResponseEntity.badRequest().body(new MessageResponse("Billing failed!"));
				}
				
				
				  
			} 

			@Override
			public List<Map<String, Object>> getBillingByHospitalId(int user_id, String role) {
				
				EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

				return brepo.getPaymentListByHospitalId(ed.getHospital_id(),ed.getDoctor_id());
				
			}

			@Override
			public ResponseEntity<?> cancelAppointment(int user_id, int mr_id,String ipAddress,String deviceInfo,String reason) {
				try {
					mrrepo.cancelAppointment(reason,mr_id);
										
					Integer patient_id=mrrepo.getPatientIdByMrId(mr_id);
				    
				    updateActivity(patient_id, mr_id, "APPOINTMENT_CANCELLED", "Appointment is Cancelled", user_id, ipAddress, deviceInfo);
 
					
					return ResponseEntity.ok(new MessageResponse("Appointment is Cancelled!"));
				} catch (Exception e) {
					return ResponseEntity.badRequest().body(new MessageResponse("Failed to cancel appointment!"));
				}
				
			}

			@Override
			public List<Map<String, Object>> searchPatient(String search_key, int user_id, String role) {
				
				EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
				
				return prep.searchByMobile(search_key,ed.getHospital_id());
		                
			}

			@Override
			public List<Map<String, Object>> getPatientHistoryByUser(String from_date, String to_date, int user_id,
					String role) {
				EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
				
				return prep.getPatientHistoryByUserId(from_date, to_date,ed.getHospital_id(),ed.getDoctor_id());
			}

			@Override
			public ResponseEntity<?> confirmAppointment(BillingDTO bobj,String ipAddress,String deviceInfo) {
				
				try {
					
					String currentdatetime = Dateformat.getCurrentDatetime();
					
					if(brepo.isPaidByMrId(bobj.getMr_id())>0) {
						return ResponseEntity.badRequest().body(new MessageResponse("Payment Already Done!"));
					}else {
						
						if(bobj.getAmount()!=0) {
							
							MedicalRecords mobj=mrrepo.getDoctorIdByMrid(bobj.getMr_id());
							int hospital_id=drepo.getHospitalIdById(mobj.getDoctor_id());

							//inc_gst
							if(drepo.inc_gst(mobj.getDoctor_id())==0) {
								
								double tax=	0;

								brepo.updateBilling(bobj.getAmount(),bobj.getPayment_mode(),generateBillingNo(hospital_id),tax, bobj.getAmount()+tax, bobj.getMr_id());
								
							}else {
								
								double tax=	(bobj.getAmount())*(AppConstants.TAX/100);

								brepo.updateBilling(bobj.getAmount(),bobj.getPayment_mode(),generateBillingNo(hospital_id),tax, bobj.getAmount()+tax, bobj.getMr_id());
								//add activity log for Billing created
								ActivityLogs log = new ActivityLogs();
							    log.setPatient_id(bobj.getPatient_id());
							    log.setMedical_record_id(bobj.getMr_id());
							    log.setActivity_type(ActivityType.PAYMENT_UPDATED);
							    log.setActivity_message("Payment Updated");
							    log.setPerformed_by(bobj.getUser_id());
							    log.setRole(urepo.getRoleNameByUserId(bobj.getUser_id()));
							    log.setIp_address(ipAddress);
							    log.setDevice_info(deviceInfo);
							    arepo.save(log);
								
							}
							
							
//							System.out.println("appointment date:"+mobj.getAppointment_time()+" slot start:"+mobj.getSlot_start_time()+" slot end:"+mobj.getSlot_end_time()+" hospital:"+hospital_id+" doct:"+mobj.getDoctor_id());
							int token=mrrepo.getToken(mobj.getAppointment_time(),mobj.getSlot_start_time(), mobj.getSlot_end_time(),hospital_id,mobj.getDoctor_id());
//							System.out.println("token:"+token);
							//update status in medical_records table
							mrrepo.updateAppointmentStatus((token+1),bobj.getMr_id());
						
							return ResponseEntity.ok(new MessageResponse("Paid Successfully! Appointment Confirmed"));
						
						}else {
							
							MedicalRecords mobj=mrrepo.getDoctorIdByMrid(bobj.getMr_id());
							
							int hospital_id=drepo.getHospitalIdById(mobj.getDoctor_id());
//							System.out.println("appointment date:"+mobj.getAppointment_time()+" slot start:"+mobj.getSlot_start_time()+" slot end:"+mobj.getSlot_end_time()+" hospital:"+hospital_id+" doct:"+mobj.getDoctor_id());

							int token=mrrepo.getToken(mobj.getAppointment_time(),mobj.getSlot_start_time(), mobj.getSlot_end_time(),hospital_id,mobj.getDoctor_id());
//							System.out.println("token:"+token);

							//update status in medical_records table
							mrrepo.updateAppointmentStatus((token+1),bobj.getMr_id());
						
							return ResponseEntity.ok(new MessageResponse("Appointment Confirmed"));
							
						}
						
					}
					
				} catch (Exception e) {
					System.out.println("Exception at confirm Appointment:"+e.getMessage());
				}
				return ResponseEntity.ok(new MessageResponse("Appointment Confirmed"));
			}

			@Override
			public List<Map<String, Object>> getBloodGroups() {
				return mbgrepo.getMasterBloodGroups();
			}

			@Override
			public ResponseEntity<?> editPatientProfile(PatientDTO pdto) {
				
				
				//if email available , check which matches to existing email else update new signin for that user
				if(pdto.getEmail()!=null) {
					
					//check same to existing patient email id
					if(prep.existsByEmailAndId(pdto.getEmail(), pdto.getId())) {
						prep.updatePatientsById(pdto.getFirst_name(), pdto.getLast_name(), pdto.getGender(), pdto.getDob(), pdto.getPhone(), pdto.getEmail(), pdto.getAddress(), pdto.getEmergency_contact(), pdto.getAlt_phone(), pdto.getBlood_group_id(), pdto.getId());
						return ResponseEntity.ok(new MessageResponse("Profile Edited Successfully"));
					}else {
						
						//check this email is unique
						if(prep.existsByEmail(pdto.getEmail())) {
							return ResponseEntity.badRequest().body(new MessageResponse("Email Already Exist"));
						}else {
							
							Integer hospital_id=prep.getHospitalId(pdto.getId());
							String health_id=prep.getHealthId(pdto.getId());
							long user_id=0;
							
							try {
								//insert in user table email id as username and health id as password
								//signup call
								SignupRequest sobj=new SignupRequest();
								sobj.setUsername(pdto.getEmail());
								sobj.setPassword(health_id);
								sobj.setEmail(pdto.getEmail());
								
								
								String responce=signup(sobj);
								
								if(responce.contains("success")) {
									user_id=userRepository.getUserIdByEmail(pdto.getEmail());
									prep.updateUserIdById(user_id, pdto.getId());
									prep.updatePatientsById(pdto.getFirst_name(), pdto.getLast_name(), pdto.getGender(), pdto.getDob(), pdto.getPhone(), pdto.getEmail(), pdto.getAddress(), pdto.getEmergency_contact(), pdto.getAlt_phone(), pdto.getBlood_group_id(), pdto.getId());
									return ResponseEntity.ok(new MessageResponse("Profile Edited Successfully"));
								}else {
									return ResponseEntity.badRequest().body(new MessageResponse(responce));
								}
								
							} catch (Exception e) {
								System.out.println("email id not exist:"+e.getMessage());
							}
							
						}
						
					}
					
					
				}
				return ResponseEntity.ok(new MessageResponse("Profile Edited Successfully"));
			}

			@Override 
			public ResponseEntity<?> rescheduleSlot(PatientDTO pdto,String ipAddress,String deviceInfo) { 
								
				String currentdatetime = Dateformat.getCurrentDatetime();
											
				int hospital_id=drepo.getHospitalIdById(pdto.getDoctor_id());
									
					MedicalRecords mr=new MedicalRecords();
					//store symptoms in medical records by getting patient id
					if(mrrepo.isBooked(pdto.getAppointment_date(), pdto.getSlot_start(), pdto.getSlot_end(),pdto.getSession_id(),hospital_id)==0) {
						return ResponseEntity.badRequest().body(new MessageResponse("Booking is Closed!"));
					}else {
//						System.out.println("start booking:"+pdto.getDoctor_id());
						//check already appointment added today
						if(mrrepo.isAppointmentAdded(pdto.getId(),pdto.getAppointment_date())==0) {
							//check reschedule
								try {
									
//									System.out.println(pdto.getAppointment_date()+" "+pdto.getSlot_start());
									
									String status=pdto.isIsdirect_booking()==true?"CONFIRMED":"HOLD";
									
									mrrepo.reschduleAppointment(pdto.getAppointment_date()+" "+pdto.getSlot_start(), pdto.getSlot_start(), pdto.getSlot_end(), 0,status, pdto.getMr_id());
									 
									if(pdto.getMr_id()!=0) {
									    pfr.updateFollowupCompleteStatus(pdto.getMr_id());
									}
//									
								} catch (Exception e) {
									System.out.println("Exception:"+e.getMessage());
									return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
								}
								
								return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));
							
						}else {
							
							if(mrrepo.isAppointmentAddedReschedule(pdto.getId(), pdto.getMr_id())>0) {
								try {
									
//									System.out.println(pdto.getAppointment_date()+" "+pdto.getSlot_start());
									
									String status=pdto.isIsdirect_booking()==true?"CONFIRMED":"HOLD";
									
									mrrepo.reschduleAppointment(pdto.getAppointment_date()+" "+pdto.getSlot_start(), pdto.getSlot_start(), pdto.getSlot_end(), 0,status, pdto.getMr_id());
									
									if(pdto.getMr_id()!=0) {
									    pfr.updateFollowupCompleteStatus(pdto.getMr_id());
									}
//									
								} catch (Exception e) {
									System.out.println("Exception:"+e.getMessage());
									return ResponseEntity.badRequest().body(new MessageResponse("Patient Added,Appoitment not alloted,No Doctor Found!"));
								}
								
								return ResponseEntity.ok(new MessageResponse("Appointment Added successfully!"));
							}else {
								return ResponseEntity.badRequest().body(new MessageResponse("Appointment Already Added!"));
							}
							
						}
					}
				
				}				
			
			public List<Map<String, Object>> getFollowupByDate(int userId, String date) {

			    String role = urepo.getRoleNameByUserId(userId);

				EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, userId);

			    return prep.getFollowupByDate(date, ed.getHospital_id(), ed.getDoctor_id());
			}
			
			
			
			 public List<Map<String, Object>> getActivityByPatientVisit(Long userId, Long patientId, Long mrId) {
			        
			        return prep.getActivityByPatientVisit(patientId, mrId);
			    }

			@Override
			public List<Map<String, Object>> getReportCategory(Integer center_id) {
				if(center_id!=null) {
					return mrr.getReportCategoryByScanCenter(center_id);
				}
				return mrr.getReportCategory();
			}

			@Override
			public List<Map<String, Object>> getToBeTestReport(int patient_id) {
//				System.out.println("Patient_id:"+patient_id);
				return mrr.getPendingMedicalReportsByPatientId(patient_id);
			}

			@Override
			public List<Map<String, Object>> getUpcomingAppointments(int user_id,int patient_id) {
				return mrrepo.getUpcomingAppointments(patient_id);
			}

			@Override 
			public List<Map<String, Object>> getPastAppointments(int user_id,int patient_id) {
				return mrrepo.getPastAppointments(patient_id);
			}

			@Override
			public List<Map<String, Object>> getReminders(int user_id) {
				
				String role=userRepository.getRoleNameByUserId(user_id);
				 if ("ROLE_PATIENT".equals(role)) {
					 //get patient_id
					 Integer patient_id=prep.getPatientIdByUserId(user_id);
				
					 System.out.println(mrrepo.getReminders(patient_id).size());
				
					 return mrrepo.getReminders(patient_id);
				 }else{
					 return Collections.emptyList();
				 }
				
			}

			@Override
			public List<Map<String, Object>> getAllNotifications(int user_id) {
				
				String role=userRepository.getRoleNameByUserId(user_id);
				
				 if ("ROLE_PATIENT".equals(role)) {
				        Integer patient_id = prep.getPatientIdByUserId(user_id);
				        return pnrepo.getNotificationSettings(patient_id);
				    } else {
				        return Collections.emptyList(); // 
				    }
			}

			@Override
			public ResponseEntity<?> updateNotifications(NotificationDTO nobj) {
				
				Integer patient_id=prep.getPatientIdByUserId(nobj.getUser_id());
				
				Integer hospital_id=prep.getHospitalId(patient_id);
				
				if(nobj.getId()==0) {
					if(pnrepo.isReminderExist(nobj.getReminder_type(), patient_id)>0) {
						return ResponseEntity.badRequest().body(new MessageResponse("Notification Already Exist!"));
					}else {
					//create
					PatientNotificationSettings pn=new PatientNotificationSettings();
					pn.setPatient_id(patient_id);
					pn.setHospital_id(hospital_id);
					pn.setReminder_type(ReminderType.valueOf(nobj.getReminder_type()));
					pn.setReminder_before_value(nobj.getReminder_before_value());
					pn.setReminder_before_unit(ReminderUnit.valueOf(nobj.getReminder_before_unit()));
					pn.setNotify_email(nobj.isNotify_email()); 
					pn.setNotify_sms(nobj.isNotify_sms());
					pn.setNotify_whatsapp(nobj.isNotify_whatsapp());
					pn.setIs_active(nobj.isIs_active());
					
					pnrepo.save(pn);
					return ResponseEntity.ok().body(new MessageResponse("Notification created Successfully!"));
					}
				}else {
					//update
					if(pnrepo.isReminderExist(nobj.getReminder_type(), patient_id)>0) {
//						return ResponseEntity.badRequest().body(new MessageResponse("Notification Already Exist!"));
//					}else {
						pnrepo.updateNotificationSettings(nobj.getReminder_type(), nobj.getReminder_before_value(), nobj.getReminder_before_unit(),nobj.isNotify_email(), nobj.isNotify_whatsapp(), nobj.isNotify_sms(), nobj.isIs_active(), nobj.getId());
//					}
					return ResponseEntity.ok().body(new MessageResponse("Notification updated Successfully!"));
				}
				
			}
				return ResponseEntity.ok().body(new MessageResponse("Notification updated Successfully!"));

			
			}

			@Override
			public List<Map<String, Object>> getPrescriptionData(int mr_id) {
				
				List<Map<String, Object>> prescritpion=new ArrayList<>();
				
				Map<String, Object> mm=new HashMap<>();
				
				Map<String,Object> pm=prrepo.getPrescriptionByMrId(mr_id);
	            List<Map<String,Object>> mlist=mmrepo.getMedicineRecords(mr_id);
           	 	String followup_date=prrepo.getFollowupDate(mr_id);
				
//           	 	System.out.println("pres size:"+mlist.size());
           	 	// 🔹 Attach taper object inside each medication           	    
           	 	List<Map<String, Object>> modifiedList = new ArrayList<>();

	            for (Map<String, Object> medicine : mlist) {

	                // 🔹 Create new modifiable map
	                Map<String, Object> newMedicine = new HashMap<>(medicine);

	                Integer pmId = Integer.parseInt(
	                        medicine.get("prescription_medicine_id").toString()
	                );

	                List<Map<String, Object>> taperList =
	                        mtaper.getTaperByPrescriptionMedicineId(pmId);

	                newMedicine.put("taper", taperList);

	                modifiedList.add(newMedicine);
	            }
           	 	
				mm.put("prescription", pm);
				mm.put("medications", modifiedList);
				mm.put("followup_date", followup_date);
	            mm.put("test_ordered", mmrepo.getMedicalReportsforPDFByMrId(mr_id));
				prescritpion.add(mm);
							
				return prescritpion;
				
			}

			@Override
			public List<Map<String, Object>> getBillData(int mr_id) {
				
				List<Map<String, Object>> bill_data=new ArrayList<>();
				
				Map<String, Object> mm=new HashMap<>();
				
				Map<String,Object> bill=brepo.getBillingInfoByMrId(mr_id);
				mm.put("bill_data", bill);
				
				bill_data.add(mm);
				
				return bill_data;				
			}

	@Override
	public List<Map<String, Object>> getLastVisitMedications(int patient_id, int mr_id) {
				
				//get mr_id of last visit that should not be current mr_id
				Integer last_mr_id=mrrepo.getLastVisitMrId(patient_id, mr_id);
				if (last_mr_id == null) {
					return new ArrayList<>();
				}
				
	            List<Map<String,Object>> mlist=mmrepo.getMedicineRecords(last_mr_id);
				
	            List<Map<String, Object>> modifiedList = new ArrayList<>();

	            for (Map<String, Object> medicine : mlist) {

	                // 🔹 Create new modifiable map
	                Map<String, Object> newMedicine = new HashMap<>(medicine);

	                Integer pmId = Integer.parseInt(
	                        medicine.get("prescription_medicine_id").toString()
	                );

	                List<Map<String, Object>> taperList =
	                        mtaper.getTaperByPrescriptionMedicineId(pmId);

	                newMedicine.put("taper", taperList);

	                modifiedList.add(newMedicine);
	            }

	    return modifiedList;
   	    
	}
	
	private void autoCreateScanCenterBilling(MedicalReport savedReport) {
	    try {
	        if (savedReport == null) return;
	        int centerId = 0;
	        try {
	            centerId = savedReport.getCenter_id();
	        } catch (Exception e) {}
	        if (centerId <= 0) return;

	        Map<String, Object> pricing = scbrepo.getPricingByReportTypeAndCenter(savedReport.getReportTypeId(), centerId);
	        if (pricing == null || pricing.isEmpty()) return;

	        double baseAmt = toDouble(pricing.get("base_price"));
	        double gstPercent = toDouble(pricing.get("gst_percent"));
	        Double gstAmt = gstPercent > 0 ? (baseAmt * gstPercent / 100) : null;
	        double totalAmt = baseAmt + (gstAmt == null ? 0d : gstAmt);

	        ScanCenterBilling b = new ScanCenterBilling();
	        b.setReport_id(savedReport.getId());
	        b.setPatient_id(savedReport.getPatientId());
	        b.setScan_center_id(centerId);
	        b.setBill_no(generateScanBillingNo(centerId));
	        b.setBase_amount(baseAmt);
	        b.setGst_amount(gstAmt);
	        b.setTotal_amount(totalAmt);
	        b.setPaid_amount(0d);
	        b.setBalance_amount(totalAmt);
	        b.setStatus("PENDING");
	        b.setIs_active(true);
	        scbrepo.save(b);
	        
	    } catch (Exception e) {
	        System.out.println("Exception at autoCreateScanCenterBilling: " + e.getMessage());
	    }
	}
	
	private String generateScanBillingNo(int centerId) {
		String yearMonth = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
		Integer lastNo = scbrepo.findLastBillNoOfMonth(yearMonth);
		int nextNo = (lastNo == null) ? 1 : lastNo + 1;
		return yearMonth + "-" + String.format("%05d", nextNo);
	}

	private double calculateScanMarginPrice(int hospitalId, int centerId, int reportTypeId, double basePrice) {
		try {
			if (hospitalId <= 0 || centerId <= 0 || reportTypeId <= 0 || basePrice <= 0) {
				return 0d;
			}
			Double marginPercent = scanPricingRepository.getMarginPercent(hospitalId, centerId, reportTypeId);
			if (marginPercent == null || marginPercent <= 0) {
				return 0d;
			}
			return basePrice * marginPercent / 100;
		} catch (Exception e) {
			System.out.println("Exception at calculateScanMarginPrice: " + e.getMessage());
			return 0d;
		}
	}


	private double toDouble(Object v) {
		try {
			if (v == null) {
				return 0d;
			}
			if (v instanceof Number) {
				return ((Number) v).doubleValue();
			}
			String s = v.toString().trim();
			if (s.isEmpty() || "null".equalsIgnoreCase(s)) {
				return 0d;
			}
			return Double.parseDouble(s);
		} catch (Exception e) {
			return 0d;
		}
	}

	@Override
	public ResponseEntity<?> uploadRImages(MultipartFile file, MedicalReportsDTO mrobj) {
		try {
		
			String storedData = FileStorageUtil.storeFile(file, mrobj.getReport_id(), mrobj.getUser_id());
	        String[] parts = storedData.split("\\|");
	        
				 	MedicalReportImages report = new MedicalReportImages();
				 	report.setReport_id(mrobj.getReport_id());
			        report.setRemarks(mrobj.getRemarks()); 
			        report.setUploaded_by(mrobj.getUser_id());
			        report.setImage_path(parts[0]);
			        report.setFile_name(parts[1]);			        
			        mrirepo.save(report);
	        
	        return ResponseEntity.ok(new MessageResponse("Report Images Added successfully!"));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse("Failed to Upload: " + rootErrorMessage(e)));
		}
	}
	
	
	@Override
	public List<Map<String,Object>> getTokenDashboard(Integer userId) {
	    return mrrepo.getTokenDashboard(userId);
	}

						
			
} 
