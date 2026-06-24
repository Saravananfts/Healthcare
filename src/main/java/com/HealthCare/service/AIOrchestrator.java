package com.HealthCare.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HealthCare.repository.PatientsRepository;

@Service
public class AIOrchestrator {

	@Autowired
	OllamaService ollamaService;
	
	@Autowired
	PatientsRepository patientrepo; 
	
	public Object process(String question,int user_id) {
 
		Integer hospital_id=0;
		
        Map<String, String> result =
                ollamaService.classifyIntent(question);

        String intent = result.get("intent");

        switch (intent) {

            case "PATIENT_DETAILS":
                return handlePatient(result.get("patient_name").toString(),hospital_id);

            case "APPOINTMENT_DETAILS":
                return "Appointment logic here";

            case "MEDICINE_INFO":
                return "Medicine logic here";

            default:
                return ollamaService.askAI(question);
        }
    }
	
	

    private Object handlePatient(String patientName,int hospital_id) {

        return patientrepo.getPatientDetails(hospital_id,patientName);
                 }
	
}
