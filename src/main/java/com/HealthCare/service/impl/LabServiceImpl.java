package com.HealthCare.service.impl;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.commons.math3.analysis.FunctionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMethod;

import com.HealthCare.DTO.EntityData;
import com.HealthCare.DTO.InventoryLogDTO;
import com.HealthCare.DTO.LabOrderDTO;
import com.HealthCare.DTO.LabRequestDTO;
import com.HealthCare.DTO.LabServicePriceDTO;
import com.HealthCare.DTO.LabStockDTO;
import com.HealthCare.model.AllergyType;
import com.HealthCare.model.InventoryLogs;
import com.HealthCare.model.LabMaster;
import com.HealthCare.model.LabOrderTypes;
import com.HealthCare.model.LabOrders;
import com.HealthCare.model.LabProductStock;
import com.HealthCare.model.LabServicePrice;
import com.HealthCare.model.OrderStatus;
import com.HealthCare.model.PatientOrderPrice;
import com.HealthCare.model.Patients;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.repository.InventoryLogsRepository;
import com.HealthCare.repository.LabMasterRepository;
import com.HealthCare.repository.LabOrderTypesRepository;
import com.HealthCare.repository.LabOrdersRepository;
import com.HealthCare.repository.LabProductStockRepository;
import com.HealthCare.repository.LabServicePriceRepository;
import com.HealthCare.repository.PatientOrderPriceRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.EmailNotificationService;
import com.HealthCare.service.FuntionalUtil;
import com.HealthCare.service.LabService;



@Service
public class LabServiceImpl implements LabService{

	@Autowired
	private LabMasterRepository lmrepo;
	
	@Autowired
	private LabOrderTypesRepository lotrepo;
	
	@Autowired
	private LabServicePriceRepository lsprepo;
	
	@Autowired
	private LabOrdersRepository lorepo;

	@Autowired
	private LabProductStockRepository lpsrepo;

	@Autowired
	private InventoryLogsRepository ilrepo;
	
	@Autowired
	private UserRepository urepo;
	
	@Autowired
	FuntionalUtil funcUtil;
	
	@Autowired
	PatientOrderPriceRepository poprepo;
	
	@Autowired
	HospitalsRepository hrepo;
	
	@Autowired
	EmailNotificationService enser;
	
	private static final DateTimeFormatter OTP_DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	
	@Override
	public ResponseEntity<?> createLab(LabRequestDTO request) {
		
		String role = urepo.getRoleNameByUserId(request.getUser_id());

		 EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		
		System.out.println("hospital_id:"+ed.getHospital_id());
		System.out.println("lab name:"+request.getLab_name());
		
		boolean exists = lmrepo.existsByHospitalIdAndLabNameAndIsActive(ed.getHospital_id(),request.getLab_name(), true);  
	       
        if (exists) {return ResponseEntity.badRequest().body(new MessageResponse("Lab already created"));          
        }

        LabMaster lab = new LabMaster();

        lab.setHospitalId(ed.getHospital_id());
        lab.setLabName(request.getLab_name());
        lab.setContact_person(request.getContact_person());
        lab.setPhone(request.getPhone());
        lab.setEmail(request.getEmail());
        lab.setAddress(request.getAddress());
        lab.setTurnaround_time_days(request.getTurn_around_days());
        lab.setRating(request.getRating());
        lab.setNotes(request.getNotes());
        lab.setStatus("PENDING");
        lab.setIsActive(false);

        lmrepo.save(lab);

        return ResponseEntity.ok( new MessageResponse("Lab created successfully")
               
        );
	}

	@Override
	public ResponseEntity<?> deleteLab(int labId) {

	    LabMaster optionalLab = lmrepo.findByIdAndIsActive(labId, true);

	    if (optionalLab == null) {
	        return ResponseEntity.badRequest()
	                .body(new MessageResponse("Lab not found"));
	    }

	    optionalLab.setIsActive(false);
	    optionalLab.setStatus("INACTIVE");

	    lmrepo.save(optionalLab);

	    return ResponseEntity.ok(
	            new MessageResponse("Lab deleted successfully"));
	}

	@Override
	public ResponseEntity<?> updateLab(LabRequestDTO request) {
		LabMaster optionalLab = lmrepo.findByIdAndIsActive(request.getId(), true);  
        if (optionalLab==null) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse("Lab not found"));
        }

        String role = urepo.getRoleNameByUserId(request.getUser_id());

		 EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
        
        boolean duplicateExists =lmrepo.existsByHospitalIdAndLabNameAndIsActive(ed.getHospital_id(), request.getLab_name(), true);    

        if (duplicateExists &&
                !optionalLab.getLabName().equalsIgnoreCase(request.getLab_name())) {

            return ResponseEntity.badRequest()
                    .body(new MessageResponse("Lab already created"));
        }

        optionalLab.setHospitalId(ed.getHospital_id());
        optionalLab.setLabName(request.getLab_name());
        optionalLab.setContact_person(request.getContact_person());
        optionalLab.setPhone(request.getPhone());
        optionalLab.setEmail(request.getEmail());
        optionalLab.setAddress(request.getAddress());
        optionalLab.setTurnaround_time_days(request.getTurn_around_days());
        optionalLab.setRating(request.getRating());
        optionalLab.setNotes(request.getNotes());

        lmrepo.save(optionalLab);

        return ResponseEntity.ok(
                new MessageResponse("Lab updated successfully")
        );
	}

	@Override
	public List<Map<String, Object>> getLabs(int user_id) {
		
		 String role = urepo.getRoleNameByUserId(user_id);

		 EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		 List<Map<String, Object>> list= lmrepo.getLabs(ed.getHospital_id());
		
		 if (list.size() == 0) {
				return Collections.emptyList(); // avoid heavy DB load
			}
		 return list;
	}

	@Override
	public List<Map<String, Object>> getLabOrderTypes() {
		return lotrepo.getLabOrderTypes();
	}

	@Override
	public ResponseEntity<?> createLabServicePrice(LabServicePriceDTO request) {
		
		String role = urepo.getRoleNameByUserId(request.getUser_id());

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		LabServicePrice lsp=new LabServicePrice();
		if(request.getId() > 0) {
		    // UPDATE
			lsp = lsprepo.findById(request.getId())
		            .orElseThrow(() -> new RuntimeException("Price data not found"));
		}else {
			
			 lsp = new LabServicePrice();
		}
		
		lsp.setHospital_id(ed.getHospital_id());
		lsp.setLab_id(request.getLab_id());
		lsp.setService_id(request.getService_id());
		lsp.setMaterial(request.getMaterial());
		lsp.setPurchase_price(request.getPurchase_price());
		lsp.setSelling_price(request.getSelling_price());
		lsp.setShade_type(request.getShade_type());
		lsp.setIs_active(true);
		
		lsprepo.save(lsp);
		
		 return ResponseEntity.ok(
	                new MessageResponse("Lab Order Price updated successfully")
	        );
	}

	@Override
	public List<Map<String, Object>> getLabPricing(int user_id) {
		
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		List<Map<String, Object>> list=lsprepo.getLabServicePrice(ed.getHospital_id());
		
		 if (list.size() == 0) {
				return Collections.emptyList(); // avoid heavy DB load
			}
		
		return list;
		
	}

	@Override
	public List<Map<String, Object>> getLabServices(int user_id, int lab_id) {
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		List<Map<String, Object>> list=lsprepo.getLabServices(ed.getHospital_id(),lab_id);
		
		 if (list.size() == 0) {
				return Collections.emptyList(); // avoid heavy DB load
			}
		
		return list;
	}
   
	
	@Override
	public ResponseEntity<?> createLabOrder(LabOrderDTO request) {
		
		String role = urepo.getRoleNameByUserId(request.getUser_id());

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		
		System.out.println("hospital_id------:"+ed.getHospital_id());
		
		LabOrders lo=new LabOrders();
		
		if(request.getId() > 0) {
		    // UPDATE
			lo = lorepo.findById(request.getId())
		            .orElseThrow(() -> new RuntimeException("order data not found"));
		}else {
			lo = new LabOrders();
		}
		
		lo.setHospital_id(ed.getHospital_id());
		lo.setProcedure_id(request.getProcedure_id());
		lo.setLab_id(request.getLab_id());
		lo.setPatient_id(request.getPatient_id());
		lo.setOrder_type_id(request.getService_id());
		lo.setTooth_number(request.getTooth_numbers());
		lo.setQuantity(request.getQuantity());
		lo.setUnit_price(request.getUnit_price());
		lo.setTotal_amount(request.getTotal_amount());
		lo.setNotes(request.getNotes());
		lo.setStatus(OrderStatus.Pending);
		lo.setCreated_by(ed.getDoctor_id());
		lo.setIs_active(true);
		lo.setIs_paid(false);
		
		lorepo.save(lo);
		
		double purchase_price=lsprepo.getPurchasePrice(request.getService_id(), ed.getHospital_id(), request.getLab_id());
		
		double total_amount=purchase_price*request.getQuantity();
		
		//insert into billing payment for lab
		PatientOrderPrice pop=new PatientOrderPrice();
		pop.setOrder_id(lo.getId());
		pop.setPatient_id(request.getPatient_id());
		pop.setService_id(request.getService_id());
		pop.setLab_id(request.getLab_id());
		pop.setQuantity(request.getQuantity());
		pop.setPurchase_price(purchase_price);
		pop.setTotal_amount(total_amount);
		pop.setIs_active(true);
		pop.setIs_paid(false);
		
		poprepo.save(pop);
		
		        sendLabOrderEmails(lo, total_amount,ed.getHospital_id());

		
		 return ResponseEntity.ok(
	                new MessageResponse("Lab Order Created successfully")
	        );
	}
	
	/*@Override
	public ResponseEntity<?> createLabOrder(LabOrderDTO request) {
		
		String role = urepo.getRoleNameByUserId(request.getUser_id());

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		
			System.out.println("hospital_id------:"+ed.getHospital_id());
			
			LabOrders lo=new LabOrders();
			boolean isNewOrder = request.getId() <= 0;
			
			if(request.getId() > 0) {
			    // UPDATE
				lo = lorepo.findById(request.getId())
		            .orElseThrow(() -> new RuntimeException("order data not found"));
			}else {
				lo = new LabOrders();
			}

			if (request.getQuantity() <= 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Quantity should be greater than zero"));
			}

			LabProductStock orderStock = lpsrepo.findActiveStockForOrder(ed.getHospital_id(), request.getLab_id(), request.getService_id());
			if (isNewOrder && orderStock != null) {
				int sufficientStock = lpsrepo.countSufficientStock(ed.getHospital_id(), request.getLab_id(), request.getService_id(), request.getQuantity());
				if (sufficientStock == 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Insufficient lab product stock"));
				}
			}
			
			lo.setHospital_id(ed.getHospital_id());
		lo.setProcedure_id(request.getProcedure_id());
		lo.setLab_id(request.getLab_id());
		lo.setPatient_id(request.getPatient_id());
		lo.setOrder_type_id(request.getService_id());
		lo.setTooth_number(request.getTooth_numbers());
		lo.setQuantity(request.getQuantity());
		lo.setUnit_price(request.getUnit_price());
		lo.setTotal_amount(request.getTotal_amount());
		lo.setNotes(request.getNotes());
		lo.setStatus(OrderStatus.Pending);
		lo.setCreated_by(ed.getDoctor_id());
		lo.setIs_active(true);
		lo.setIs_paid(false);
			
			lorepo.save(lo);

			if (isNewOrder && orderStock != null) {
				int updatedStock = lpsrepo.deductStockForOrder(ed.getHospital_id(), request.getLab_id(), request.getService_id(), request.getQuantity());
				if (updatedStock > 0) {
					saveInventoryLog(ed.getHospital_id(), orderStock.getId(), request.getService_id(), null,
							BigDecimal.valueOf(request.getQuantity()).negate(), request.getUser_id(), "STOCK_OUT",
							String.valueOf(lo.getId()), "Lab order stock out");
				}
			}
			
			double purchase_price=lsprepo.getPurchasePrice(request.getService_id(), ed.getHospital_id(), request.getLab_id());
		
		double total_amount=purchase_price*request.getQuantity();
		
		//insert into billing payment for lab
		PatientOrderPrice pop=new PatientOrderPrice();
		pop.setOrder_id(lo.getId());
		pop.setPatient_id(request.getPatient_id());
		pop.setService_id(request.getService_id());
		pop.setLab_id(request.getLab_id());
		pop.setQuantity(request.getQuantity());
		pop.setPurchase_price(purchase_price);
		pop.setTotal_amount(total_amount);
		pop.setIs_active(true);
		pop.setIs_paid(false);
		
		poprepo.save(pop);
		
		        sendLabOrderEmails(lo, total_amount,ed.getHospital_id());

		
		 return ResponseEntity.ok(
	                new MessageResponse("Lab Order Created successfully")
	        );
	}*/
	
	private void sendLabOrderEmails(LabOrders order, double totalAmount,int hospital_id) {
	    try {
	    	
	    	String hospital_name=hrepo.getProfileById(hospital_id);
	    	
	        LabMaster lab = lmrepo.findById(order.getLab_id()).orElse(null);
	        LabOrderTypes orderType = lotrepo.findById(order.getOrder_type_id()).orElse(null);

	        String labName = lab == null ? "HealthCare Team" : defaultIfBlank(lab.getLabName(), "Lab Team");
	        String labContactNumber = lab == null ? "Not available" : defaultIfBlank(lab.getPhone(), "Not available");
	        String orderName = getOrderName(orderType);
	        String orderId = String.valueOf(order.getId());
	        String amountText = String.format("%.2f", totalAmount);
	      
	        if (lab != null && hasText(lab.getEmail())) {
	            String labMessage =
	                    "<p>Dear " + escapeHtml(defaultIfBlank(lab.getLabName(), "Lab Team")) + ",</p>" +
	                    "<p>A new lab order has been assigned to you.</p>" +
	                    "<p><strong>Order Details:</strong></p>" +
	                    "<table cellpadding='6' cellspacing='0' style='border-collapse:collapse;'>" +
	                    orderDetailRow("Order ID", orderId) +
	                    orderDetailRow("Order Name", orderName) +
	                    orderDetailRow("Hospital Name", hospital_name) +
	                    orderDetailRow("Total Amount", amountText) +
	                    "</table>" +
	                    "<p>Please review the order in the system.</p>" +
	                    "<p>Thank you,<br>" + escapeHtml(labName) + "</p>";

	            		enser.sendEmailReminder(labMessage,"New Lab Order Assigned",lab.getEmail());
	      
	        }
	    } catch (Exception e) {
	        System.out.println("Exception at sendLabOrderEmails : " + e.getMessage());
	    }
	}

	private String getPatientName(Patients patient) {
	    if (patient == null) {
	        return "Patient";
	    }

	    String firstName = patient.getFisrtName() == null ? "" : patient.getFisrtName().trim();
	    String lastName = patient.getLastName() == null ? "" : patient.getLastName().trim();
	    String fullName = (firstName + " " + lastName).trim();

	    return fullName.isEmpty() ? "Patient" : fullName;
	}

	private String getOrderName(LabOrderTypes orderType) {
	    if (orderType == null) {
	        return "Lab Order";
	    }

	    return defaultIfBlank(orderType.getOrder_type_name(), "Lab Order");
	}

	private String orderDetailRow(String label, String value) {
	    return "<tr>" +
	            "<td style='font-weight:bold;white-space:nowrap;'>" + escapeHtml(label) + "</td>" +
	            "<td>:</td>" +
	            "<td>" + escapeHtml(value) + "</td>" +
	            "</tr>";
	}

	private boolean hasText(String value) {
	    return value != null && !value.trim().isEmpty();
	}

	private String defaultIfBlank(String value, String defaultValue) {
	    return hasText(value) ? value.trim() : defaultValue;
	}

	private String escapeHtml(String value) {
	    if (value == null) {
	        return "";
	    }

	    return value
	            .replace("&", "&amp;")
	            .replace("<", "&lt;")
	            .replace(">", "&gt;")
	            .replace("\"", "&quot;")
	            .replace("'", "&#39;");
	}

	@Override
	public List<Map<String, Object>> getLabOrders(int user_id) {
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		List<Map<String, Object>> list=lorepo.getLabOrders(ed.getHospital_id());
		
		 if (list.size() == 0) {
				return Collections.emptyList(); // avoid heavy DB load
			}
		
		return list;
	}

	@Override
	public List<Map<String, Object>> getLabwiseOrders(int user_id) {
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
		List<Map<String, Object>> list=lorepo.getLabDashboard(ed.getHospital_id());
		
		 if (list.size() == 0) {
				return Collections.emptyList(); // avoid heavy DB load
			}
		
		return list;
	}


	@Override
	public ResponseEntity<?> confirmOrder(int id,String delivery_date,String status,int user_id) {
		
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role,user_id);
		
		LabOrders lo=new LabOrders();
		
		if(id> 0) {
		    // UPDATE
			lo = lorepo.findById(id)
		            .orElseThrow(() -> new RuntimeException("order data not found"));
			
			lorepo.updateLabOrder(delivery_date, status, id, ed.getHospital_id());
			
		}else {
			lo = new LabOrders();
		}
				
		return ResponseEntity.ok(
                new MessageResponse("Order Updated successfully")
        );
	}

	@Override
	public ResponseEntity<?> makePatientOrderPayment(int user_id, int procedure_id, int patient_id,double amount,
			String payment_mode) {
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role,user_id);
		
		lorepo.updateLabOrderPayment(procedure_id, ed.getHospital_id(), patient_id);
		
		lorepo.updateProcedureOrderPayment(procedure_id);
		
		return ResponseEntity.ok(
                new MessageResponse("Order Payment done successfully")
        );
	}

	@Override
	public List<Map<String, Object>> getOrderBill(int user_id, int procedure_id,int patient_id) {
		
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role,user_id);
		
		List<Map<String, Object>> bill_data=new ArrayList<>();
		
		Map<String, Object> mm=new HashMap<>();
		
		Map<String,Object> bill_header=lorepo.getProcedureBillHeader(procedure_id, ed.getHospital_id(), patient_id);
		mm.put("bill_header", bill_header); 
		
		List<Map<String,Object>> bill_itmes=lorepo.getProcedureBillItems(procedure_id, ed.getHospital_id(), patient_id);
		mm.put("bill_data", bill_itmes);
		
		bill_data.add(mm);
		
		return bill_data;	
		
	}

	@Override
	public ResponseEntity<?> makePurchasePayment(double amount, int user_id, int order_id, String payment_mode) {
		
		String role = urepo.getRoleNameByUserId(user_id);

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role,user_id);
		
		poprepo.updatePatientOrderPricePayment(order_id, ed.getHospital_id());	
		
		return ResponseEntity.ok(
                new MessageResponse("Purchase Payment done successfully")
        );
		
	}

	@Override
	public ResponseEntity<?> sendOtp(int user_id, int lab_id) {
		
			String role = urepo.getRoleNameByUserId(user_id);
			EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		
			LabMaster lab = lmrepo.findById(lab_id).orElse(null);
		
		 	String otp = generateOtp6();
	        lab.setOtpCode(otp);
	        lab.setOtpExpiry(LocalDateTime.now().plusMinutes(10).format(OTP_DTF));
	        lab.setStatus("PENDING");
	        lab.setIsActive(false);
			lmrepo.save(lab);
		
//		  try {
//	     	   enser.sendSimpleEmail(
//	     			   "Your OTP for Laboratory verification is: <b>" + otp + "</b><br/>Valid for 10 minutes.",
//	     			   "Laboratory OTP Verification",
//	     			   lab.getEmail());
//	        } catch (Exception e) {
//	     	   System.out.println("Exception at send lab otp: " + e.getMessage());
//	        }

			
			try {
		     	   String htmlTemplate = "<div style=\"font-family:Arial,sans-serif; padding:30px; max-width:600px; margin:auto;\">"
		     			   + "<p>Dear <b>Sir/Madam</b>,</p>"
		     			   + "<p>Thank you for registering your <b>Laboratory</b> with <b style=\"color:#2c3e50;\">RHealth</b>.</p>"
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

		     	   enser.sendSimpleEmail(htmlBody, "Laboratory OTP Verification", lab.getEmail());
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
	public ResponseEntity<?> verifyLabOtp(int user_id, int lab_id, String otp) {
		
		if (otp == null || otp.trim().isEmpty()) {
			return ResponseEntity.badRequest().body(new MessageResponse("otp is required"));
		}

		String role = urepo.getRoleNameByUserId(user_id);
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
		

		LabMaster lab = lmrepo.findById(lab_id).orElse(null);
		
		if (!"PENDING".equalsIgnoreCase(lab.getStatus())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Lab already verified"));
		}

		if (lab.getOtpExpiry() != null) {
			try {
				LocalDateTime exp = LocalDateTime.parse(lab.getOtpExpiry(), OTP_DTF);
				if (LocalDateTime.now().isAfter(exp)) {
					return ResponseEntity.badRequest().body(new MessageResponse("OTP expired"));
				}
			} catch (Exception e) {
				System.out.println("Exception at otp expiry parse: " + e.getMessage());
			}
		}

		if (lab.getOtpCode() == null || !lab.getOtpCode().trim().equals(otp.trim())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Invalid OTP"));
		}

		lab.setStatus("ACTIVE");
		lab.setIsActive(true);
		lab.setOtpCode(null);
		lab.setOtpExpiry(null);
		lmrepo.save(lab);

		return ResponseEntity.ok(new MessageResponse("Lab verified and activated successfully"));
	}
	
	/*@Override
	public Map<String, Object> getLabStockDropdowns() {
		Map<String, Object> dropdowns = new HashMap<>();
		dropdowns.put("categories", Arrays.asList("crowns", "bridges", "dentures", "veneers", "implants"));
		dropdowns.put("units", Arrays.asList("Pieces", "Units", "Sets", "Pairs", "Crowns", "Bridges", "Dentures", "Veneers", "Implants", "Trays", "Bottles", "Boxes"));
		return dropdowns;
	}

	@Override
	public ResponseEntity<?> saveLabStock(LabStockDTO request) {
		String role = urepo.getRoleNameByUserId(request.getUser_id());
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());

		if (request.getLab_id() <= 0 || request.getService_id() <= 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Lab and product are required"));
		}
		if (request.getAvailable_quantity() < 0 || request.getUsed_quantity() < 0 || request.getMinimum_quantity() < 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock quantities should not be negative"));
		}

		int duplicateCount = lpsrepo.countDuplicateStock(ed.getHospital_id(), request.getLab_id(), request.getService_id(), request.getId());
		if (duplicateCount > 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock already exists for this lab product"));
		}

		LabProductStock stock;
		if (request.getId() > 0) {
			stock = lpsrepo.findActiveStockById(request.getId(), true);
			if (stock == null || stock.getId() == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
			}
		} else {
			stock = new LabProductStock();
			stock.setIs_active(true);
		}

		stock.setHospital_id(ed.getHospital_id());
		stock.setLab_id(request.getLab_id());
		stock.setService_id(request.getService_id());
		stock.setCategory(request.getCategory());
		stock.setStorage_location(request.getStorage_location());
		stock.setProduct_name(request.getProduct_name());
		stock.setUnit(request.getUnit());
		stock.setAvailable_quantity(request.getAvailable_quantity());
		stock.setUsed_quantity(request.getUsed_quantity());
		stock.setMinimum_quantity(request.getMinimum_quantity());
		stock.setNotes(request.getNotes());
		stock.setIs_active(true);

		lpsrepo.save(stock);
		return ResponseEntity.ok(new MessageResponse("Lab stock saved successfully"));
	}

	@Override
	public List<Map<String, Object>> getLabStocks(int user_id, Integer lab_id) {
		String role = urepo.getRoleNameByUserId(user_id);
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

		List<Map<String, Object>> list = lpsrepo.getLabStocks(ed.getHospital_id(), lab_id);
		if (list.size() == 0) {
			return Collections.emptyList();
		}
		return list;
	}

	@Override
	public ResponseEntity<?> deleteLabStock(int id) {
		LabProductStock stock = lpsrepo.findActiveStockById(id, true);
		if (stock == null || stock.getId() == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
		}

		lpsrepo.deactivateStock(id);
		return ResponseEntity.ok(new MessageResponse("Lab stock deleted successfully"));
	}

	@Override
	public ResponseEntity<?> adjustLabStock(int id, int quantity) {
		LabProductStock stock = lpsrepo.findActiveStockById(id, true);
		if (stock == null || stock.getId() == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
		}

		if (stock.getAvailable_quantity() + quantity < 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Insufficient stock"));
		}

		lpsrepo.adjustAvailableStock(id, quantity);
		return ResponseEntity.ok(new MessageResponse("Lab stock adjusted successfully"));
	}

	@Override
	public ResponseEntity<?> stockIn(InventoryLogDTO request) {
		String role = urepo.getRoleNameByUserId(request.getUser_id());
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		int quantity = getWholeQuantity(request.getQuantity());
		if ((request.getStock_id() <= 0 && request.getService_id() <= 0) || quantity <= 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock item and quantity are required"));
		}

		LabProductStock stock = getStockForMovement(ed.getHospital_id(), request.getStock_id(), request.getService_id());
		if (stock == null || stock.getId() == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
		}

		int updated = lpsrepo.stockIn(stock.getId(), ed.getHospital_id(), quantity);
		if (updated == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock IN not updated"));
		}

		saveInventoryLog(ed.getHospital_id(), stock.getId(), stock.getService_id(), request.getBatch_no(),
				BigDecimal.valueOf(quantity), request.getUser_id(), "STOCK_IN", request.getOrder_id(), request.getReason());
		return ResponseEntity.ok(new MessageResponse("Stock IN recorded successfully"));
	}

	@Override
	public ResponseEntity<?> stockOut(InventoryLogDTO request) {
		String role = urepo.getRoleNameByUserId(request.getUser_id());
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		int quantity = getWholeQuantity(request.getQuantity());
		if ((request.getStock_id() <= 0 && request.getService_id() <= 0) || quantity <= 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock item and quantity are required"));
		}

		LabProductStock stock = getStockForMovement(ed.getHospital_id(), request.getStock_id(), request.getService_id());
		if (stock == null || stock.getId() == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
		}

		int updated = lpsrepo.stockOut(stock.getId(), ed.getHospital_id(), quantity);
		if (updated == 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Insufficient stock"));
		}

		saveInventoryLog(ed.getHospital_id(), stock.getId(), stock.getService_id(), request.getBatch_no(),
				BigDecimal.valueOf(quantity).negate(), request.getUser_id(), "STOCK_OUT", request.getOrder_id(), request.getReason());
		return ResponseEntity.ok(new MessageResponse("Stock OUT recorded successfully"));
	}

	@Override
	public List<Map<String, Object>> getInventoryLogs(int user_id, String action, Integer stock_id) {
		String role = urepo.getRoleNameByUserId(user_id);
		EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);

		List<Map<String, Object>> logs = ilrepo.getInventoryLogs(ed.getHospital_id(), action, stock_id);
		if (logs.size() == 0) {
			return Collections.emptyList();
		}
		return logs;
	}

	private int getWholeQuantity(double quantity) {
		if (quantity <= 0 || quantity % 1 != 0) {
			return 0;
		}
		return (int) quantity;
	}

	private LabProductStock getStockForMovement(int hospital_id, int stock_id, int service_id) {
		if (stock_id > 0) {
			LabProductStock stock = lpsrepo.findActiveStockById(stock_id, true);
			if (stock != null && stock.getHospital_id() == hospital_id) {
				return stock;
			}
			return null;
		}
		if (service_id > 0) {
			return lpsrepo.findActiveStockByHospitalAndService(hospital_id, service_id);
		}
		return null;
	}

	private void saveInventoryLog(int hospital_id, int stock_id, int service_id, String batch_no,
			BigDecimal qty_change, int created_by, String action, String order_id, String reason) {
		InventoryLogs log = new InventoryLogs();
		log.setHospital_id(hospital_id);
		log.setStock_id(stock_id);
		log.setService_id(service_id);
		log.setBatch_no(batch_no);
		log.setQty_change(qty_change);
		log.setCreated_by(created_by);
		log.setAction(action);
		log.setOrder_id(order_id);
		log.setReason(reason);
		ilrepo.save(log);
	}*/

}
