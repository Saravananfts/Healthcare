package com.HealthCare.service;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

import javax.print.DocFlavor.STRING;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile; 

import com.HealthCare.DTO.BillingDTO; 
import com.HealthCare.DTO.MedicalRecordsDTO;
import com.HealthCare.DTO.MedicalReportsDTO;
import com.HealthCare.DTO.NotificationDTO;
import com.HealthCare.DTO.PatientDTO;
import com.HealthCare.DTO.PatientVisitDTO;
import com.HealthCare.DTO.PrescriptionpdfDTO;
import com.HealthCare.DTO.PrescriptonDTO; 

@Service
public interface PatientService {
	
	ResponseEntity<?> createPatient(PatientDTO pobj,String ipAddress,String deviceInfo);
	
	List<Map<String, Object>> getAllPatients(String role,int user_id);
	
	List<Map<String, Object>> getAllPatientsByUserId(int user_id);
	
	ResponseEntity<?> setPrescriptions(PrescriptonDTO probj, String ipAddress, String deviceInfo);
	
	ByteArrayInputStream generatePrescriptionPdf(int mr_id);
		
	ResponseEntity<?> payBilling(BillingDTO bobj, String ipAddress, String deviceInfo); 
	 
	ByteArrayInputStream generateBill(int mr_id); 
	 	 
	List<Map<String,Object>> getPatientHistoryByUser(String from_date,String to_date,int user_id,String role);
	
	ByteArrayInputStream getPatientHistoryPDF(String from_date,String to_date);
	
	List<Map<String, Object>> getPatientsByMobile(String mobile,int user_id);
	
	ResponseEntity<?> makeAppointment(PatientDTO pdto, String ipAddress, String deviceInfo); 
	
	ResponseEntity<?> setVitals(MedicalRecordsDTO mdto, String ipAddress, String deviceInfo);
	  
	List<Map<String, Object>> getPatientProfileByMedicalRecordId(int patient_id,int mr_id);
	
	List<Map<String, Object>> getPatientProfileHistory(int patient_id);
	 
	List<Map<String, Object>> getMedicationsByMrid(int mr_id);
	
	ResponseEntity<?> uploadReport(MultipartFile file,MedicalReportsDTO mrobj, String ipAddress, String deviceInfo);
	
	ResponseEntity<?> uploadRImages(MultipartFile file,MedicalReportsDTO mrobj);
	
	List<Map<String, Object>> getReportTypes(Integer category_id,Integer center_id);
	
	List<Map<String, Object>> getRecentPatientList(String role,int user_id);
	
	ResponseEntity<?> cancelRefund(int mr_id,int user_id,String reason,double amount);
	
	List<Map<String, Object>> getBillingByHospitalId(int user_id,String role);
	
	ResponseEntity<?> cancelAppointment(int user_id,int mr_id, String ipAddress, String deviceInfo,String reason);
	
	List<Map<String, Object>> searchPatient(String search_key,int user_id,String role);
	
	//confirm appointment
	ResponseEntity<?> confirmAppointment(BillingDTO bobj, String ipAddress, String deviceInfo);
	
	List<Map<String, Object>> getBloodGroups();
	
	ResponseEntity<?> editPatientProfile(PatientDTO pdto);
	
	ResponseEntity<?> rescheduleSlot(PatientDTO pdto, String ipAddress, String deviceInfo);

	List<Map<String, Object>> getFollowupByDate(int user_id, String date);

	List<Map<String, Object>> getActivityByPatientVisit(Long userId, Long patientId, Long mrId);
	
	List<Map<String, Object>> getReportCategory(Integer center_id);
	
	List<Map<String, Object>> getToBeTestReport(int patient_id);
	
	List<Map<String, Object>> getUpcomingAppointments(int user_id,int patient_id);
	
	List<Map<String, Object>> getPastAppointments(int user_id,int patient_id);
	
	List<Map<String, Object>> getReminders(int user_id);
	
	List<Map<String, Object>> getAllNotifications(int user_id);
	
	ResponseEntity<?> updateNotifications(NotificationDTO nobj);
	
	List<Map<String, Object>> getPrescriptionData(int mr_id);
	
	List<Map<String, Object>> getBillData(int mr_id);
	
	List<Map<String, Object>> getLastVisitMedications(int patient_id,int mr_id);	

	List<Map<String, Object>> getTokenDashboard(Integer userId);	
			
	
	
}
