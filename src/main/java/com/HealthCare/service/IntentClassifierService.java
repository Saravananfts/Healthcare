package com.HealthCare.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.DetectedEntity;
import com.HealthCare.DTO.IntentResponse;
import com.HealthCare.repository.PatientsRepository;

@Service
public class IntentClassifierService {

	@Autowired
	private PatientsRepository prepo;
	
	
	public IntentResponse classify(String message, List<DetectedEntity> entities,String userRole,Integer loggedInUserId) {

	    if (message == null || message.trim().isEmpty()) {
	        return unknownResponse(entities);
	    }

	    String msg = message.toLowerCase().trim();

	    boolean hasDoctor   = hasEntity(entities, "DOCTOR");
	    boolean hasPatient  = hasEntity(entities, "PATIENT");
	    boolean hasMedicine = hasEntity(entities, "MEDICINE");

	    
	    Integer doctorId = getEntityId(entities, "DOCTOR");
	    Integer patientId = getEntityId(entities, "PATIENT");
	    
	 // 🔹 VIEW APPOINTMENT (check FIRST)
	    if (containsAny(msg, "view", "show", "list", "see") 
	            && containsAny(msg, "appointment", "appointments")) {
	    	
	        String route = "/h/patient/" + (patientId != null ? patientId : 0) + "/0";

	     // Case 1: "view my appointments"
	        if (containsAny(msg, "my")) {

	            if ("ROLE_DOCTOR".equalsIgnoreCase(userRole)) {

	                return buildResponse(
	                        "VIEW_DOCTOR_APPOINTMENTS",
	                        "Viewing your appointments",
	                        "VIEW_DOCTOR_APPOINTMENTS",
	                        entities,
	                        0.96,
	                        "/h/patientlist"
	                );
	            }

	            if ("ROLE_PATIENT".equalsIgnoreCase(userRole)) {

	            	//GET patient_id from user_id
	            	patientId=prepo.getPatientIdByUserId(loggedInUserId);
	            	
	                return buildResponse(
	                        "VIEW_PATIENT_APPOINTMENTS",
	                        "Viewing your appointments",
	                        "VIEW_PATIENT_APPOINTMENTS",
	                        entities,
	                        0.96,
	                        "/h/patient/" + patientId + "/0"
	                );
	            }
	            
	            return buildResponse(
	    	            "OOPS",
	    	            "Sorry, You don't have appointments.Check with available doctors or patients details",
	    	            "",
	    	            entities,
	    	            0.50,
	    	            ""
	    	    );
	            
	        }
	        
	     // Case 2: View specific patient
	        if (hasPatient && patientId != null) {

	            return buildResponse(
	                    "VIEW_PATIENT_APPOINTMENTS", 
	                    "Viewing appointments for " + getEntityNames(entities, "PATIENT"),
	                    "VIEW_PATIENT_APPOINTMENTS",
	                    entities,
	                    0.95,
	                    "/h/patient/" + patientId + "/0"
	            );
	        }

	        // Case 3: View specific doctor 
	        if (hasDoctor && doctorId != null) {

	            return buildResponse(
	                    "VIEW_DOCTOR_APPOINTMENTS",
	                    "Viewing appointments for Dr. " + getEntityNames(entities, "DOCTOR"),
	                    "VIEW_DOCTOR_APPOINTMENTS",
	                    entities,
	                    0.95,
	                    "/h/consultation_queue/" + doctorId
	            );
	        }
	        
	        return buildResponse(
	                "OOPS",
	                "Sorry, Check with available doctors or patients details",
    	            "",
    	            entities, 
    	            0.50,
    	            ""
	        );
	    }
	    
	    // 🔹 APPOINTMENT
	    if (containsAny(msg, "book", "schedule", "consult")) {

	    	String route="/h/patient/0/" + 0;
	    	
	    	// Doctor booking for patient
	        if ("ROLE_DOCTOR".equalsIgnoreCase(userRole) && hasPatient && patientId != null) {

	            route = "/h/patient/" + patientId + "/0";

	            return buildResponse(
	                    "BOOK_APPOINTMENT",
	                    "Book appointment for " + getEntityNames(entities, "PATIENT"),
	                    "OPEN_APPOINTMENT_PAGE",
	                    entities,
	                    0.95,
	                    route
	            );
	        }

	        // Patient booking for self
	        if ("ROLE_PATIENT".equalsIgnoreCase(userRole)) {


	          //GET patient_id from user_id
            	patientId=prepo.getPatientIdByUserId(loggedInUserId);
            	
	            route = "/h/patient/" + patientId + "/0";
	            
	            return buildResponse(
	                    "BOOK_APPOINTMENT",
	                    "Book your appointment",
	                    "OPEN_APPOINTMENT_PAGE",
	                    entities,
	                    0.95,
	                    route
	            );
	        }

	        // Admin or generic
	        if (hasPatient && patientId != null) {
	            route = "/h/patient/" + patientId + "/0";
	        }

	        return buildResponse(
	                "BOOK_APPOINTMENT",
	                "Open appointment booking page",
	                "OPEN_APPOINTMENT_PAGE",
	                entities,
	                0.90,
	                route
	        );
	    	
	    }
	       

	    // 🔹 DOCTOR INFO
	    if (hasDoctor &&
	            containsAny(msg, "phone", "contact", "number", "details", "info")) {

	    	String route="h/addprofile";
	    			
	        return buildResponse(
	                "DOCTOR_INFO",
	                "Fetch details for Dr. " + getEntityNames(entities, "DOCTOR"),
	                "OPEN_DOCTOR_PROFILE",
	                entities,
	                0.93,
	                route
	        );
	    }

	    // 🔹 DOCTOR AVAILABILITY
	    if (hasDoctor &&
	            containsAny(msg, "available", "availability", "time", "slot")) {

	    	String route="/h/consultation_queue/"+doctorId;
	    	
	        return buildResponse( 
	                "DOCTOR_AVAILABILITY",
	                "Check availability for Dr. " + getEntityNames(entities, "DOCTOR"),
	                "CHECK_DOCTOR_AVAILABILITY",
	                entities,
	                0.90,
	                route
	        );
	    }

	 // 🔹 PATIENT RECORD
	    if (containsAny(msg, "record", "history", "file", "details")) {
	    	
	        if ("ROLE_PATIENT".equalsIgnoreCase(userRole)
	                && containsAny(msg, "my")) {
	        	
		    	//GET patient_id from user_id
	        	patientId=prepo.getPatientIdByUserId(loggedInUserId);

	            return buildResponse(
	                    "PATIENT_RECORD",
	                    "Opening your medical record",
	                    "OPEN_PATIENT_RECORD",
	                    entities,
	                    0.93,
	                    "/h/patient/" + patientId + "/0"
	            );
	        }

	        if (hasPatient && patientId != null) {

	            return buildResponse(
	                    "PATIENT_RECORD",
	                    "Open medical record for " + getEntityNames(entities, "PATIENT"),
	                    "OPEN_PATIENT_RECORD",
	                    entities,
	                    0.90,
	                    "/h/patient/" + patientId + "/0"
	            );
	        }
	    }
	    
	    // 🔹 MEDICINE INFO
	    if (hasMedicine &&
	            containsAny(msg, "medicine", "tablet", "dose", "price", "info")) {

	        return buildResponse(
	                "MEDICINE_INFO",
	                "Fetch medicine details for " + getEntityNames(entities, "MEDICINE"),
	                "OPEN_MEDICINE_PAGE",
	                entities,
	                0.91,
	                ""
	        );
	    }

	    // 🔹 PRESCRIPTION
	    if (hasMedicine &&
	            containsAny(msg, "prescribe", "give", "add")) {

	        return buildResponse(
	                "PRESCRIPTION",
	                "Add medicine " + getEntityNames(entities, "MEDICINE") + " to prescription",
	                "ADD_TO_PRESCRIPTION",
	                entities,
	                0.94,
	                ""
	        );
	    }

	    // 🔹 BILLING
	    if (containsAny(msg, "bill", "payment", "invoice", "amount")) {

	        return buildResponse(
	                "BILLING",
	                "Open billing section",
	                "OPEN_BILLING_PAGE",
	                entities,
	                0.85,
	                ""
	        );
	    }

	    // 🔹 REPORT
	    if (containsAny(msg, "report", "test", "lab", "scan")) {


	    	
	        if ("ROLE_PATIENT".equalsIgnoreCase(userRole)
	                && containsAny(msg, "my")) {
	        		    	
		    	//GET patient_id from user_id
	        	patientId=prepo.getPatientIdByUserId(loggedInUserId);

	            return buildResponse(
	            		"REPORT",
		                "Open reports section",
		                "OPEN_REPORT_PAGE",
	                    entities,
	                    0.93,
	                    "/h/patient/" + patientId + "/0"
	            );
	        }

	        if (hasPatient && patientId != null) {

	            return buildResponse(
	            		"REPORT",
	                    "Open reports section for " + getEntityNames(entities, "PATIENT"),
		                "OPEN_REPORT_PAGE",
	                    entities,
	                    0.90,
	                    "/h/patient/" + patientId + "/0"
	            );
	        }
	    	
//	    	String route="/h/payment_history";
//	    	
//	        return buildResponse(
//	                "REPORT",
//	                "Open reports section",
//	                "OPEN_REPORT_PAGE",
//	                entities,
//	                0.85,
//	                route
//	        );
	    }
	    
	    

	    return unknownResponse(entities);
	}
	
	private Integer getEntityId(List<DetectedEntity> entities, String type) {
	    return entities.stream()
	            .filter(e -> type.equals(e.getType()))
	            .map(DetectedEntity::getId)
	            .findFirst()
	            .orElse(null);
	}
	
	private boolean hasEntity(List<DetectedEntity> entities, String type) {
	    return entities.stream()
	            .anyMatch(e -> type.equals(e.getType()));
	}

	private String getEntityNames(List<DetectedEntity> entities, String type) {
	    return entities.stream()
	            .filter(e -> type.equals(e.getType()))
	            .map(DetectedEntity::getName)
	            .collect(Collectors.joining(", "));
	}

	private boolean containsAny(String message, String... keywords) {
	    return Arrays.stream(keywords)
	            .anyMatch(message::contains); 
	}

	private IntentResponse buildResponse(String intent,
	                                     String displayMessage,
	                                     String action,
	                                     List<DetectedEntity> entities, 
	                                     double confidence,
	                                     String routing) {

	    return new IntentResponse(intent, displayMessage, action, entities, confidence,routing);
	} 

	private IntentResponse unknownResponse(List<DetectedEntity> entities) {
	    return new IntentResponse(
	            "UNKNOWN",
	            "Sorry, I didn't understand your request.",
	            "",
	            entities,
	            0.50,
	            ""
	    );
	}
	
//	private boolean hasEntity(List<DetectedEntity> entities, String type) {
//	    return entities.stream().anyMatch(e -> e.getType().equals(type));
//	}
//
//	private String getEntityNames(List<DetectedEntity> entities, String type) {
//	    return entities.stream()
//	            .filter(e -> e.getType().equals(type))
//	            .map(DetectedEntity::getName)
//	            .collect(Collectors.joining(", "));
//	}
//	public IntentType classify(String message, List<DetectedEntity> entities) {
//
//        if (message == null || message.trim().isEmpty())
//            return IntentType.UNKNOWN;
//
//        message = message.toLowerCase().trim();
//
//        boolean hasDoctor =
//                entities.stream().anyMatch(e -> "DOCTOR".equals(e.getType()));
//
//        boolean hasPatient =
//                entities.stream().anyMatch(e -> "PATIENT".equals(e.getType()));
//
//        boolean hasMedicine =
//                entities.stream().anyMatch(e -> "MEDICINE".equals(e.getType()));
//
//        // 🔹 Appointment Intent
//        if (containsAny(message, "appointment", "book", "schedule", "consult")) {
//
//            if (hasDoctor)
//                return IntentType.APPOINTMENT_INTENT;
//
//            if (hasPatient)
//                return IntentType.PATIENT_APPOINTMENT_INTENT;
//
//            return IntentType.APPOINTMENT_INTENT;
//        }
//
//        // 🔹 Doctor Info
//        if (hasDoctor &&
//                containsAny(message, "phone", "contact", "number", "details", "info")) {
//
//            return IntentType.DOCTOR_INFO_INTENT;
//        }
//
//        // 🔹 Availability Check
//        if (hasDoctor &&
//                containsAny(message, "available", "availability", "time", "slot")) {
//
//            return IntentType.APPOINTMENT_INTENT;
//        }
//
//        // 🔹 Patient Record
//        if (hasPatient &&
//                containsAny(message, "record", "history", "file", "details")) {
//
//            return IntentType.PATIENT_RECORD_INTENT;
//        }
//
//        // 🔹 Medicine Info
//        if (hasMedicine &&
//                containsAny(message, "medicine", "tablet", "dose", "price", "info")) {
//
//            return IntentType.MEDICINE_INFO_INTENT;
//        }
//
//        // 🔹 Prescription Intent
//        if (hasMedicine &&
//                containsAny(message, "prescribe", "give", "add")) {
//
//            return IntentType.PRESCRIPTION_INTENT;
//        }
//
//        // 🔹 Billing
//        if (containsAny(message, "bill", "payment", "invoice", "amount")) {
//            return IntentType.BILLING_INTENT;
//        }
//
//        // 🔹 Report Intent
//        if (containsAny(message, "report", "test", "lab", "scan")) {
//            return IntentType.REPORT_INTENT;
//        }
//
//        return IntentType.UNKNOWN;
//    }


//    private boolean containsAny(String message, String... words) {
//        for (String word : words) {
//            if (message.contains(word))
//                return true;
//        }
//        return false;
//    }
}
