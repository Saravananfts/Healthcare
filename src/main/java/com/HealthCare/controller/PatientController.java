package com.HealthCare.controller;

import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.HealthCare.DTO.BillingDTO;
import com.HealthCare.DTO.MedicalRecordsDTO;
import com.HealthCare.DTO.MedicalReportsDTO;
import com.HealthCare.DTO.NotificationDTO;
import com.HealthCare.DTO.PatientDTO;
import com.HealthCare.DTO.PatientVisitDTO;
import com.HealthCare.DTO.PrescriptonDTO;
import com.HealthCare.DTO.RefundDTO;
import com.HealthCare.comm.RequestUtil;
import com.HealthCare.model.MedicalRecords;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.PatientService;

import lombok.val;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@CrossOrigin(origins = "*", maxAge = 3600) // Allowing all origins is risky. Consider restricting to trusted domains in
											// production.
@RestController
@RequestMapping("/api/v1/patient")
public class PatientController {

	PatientService pservice;

	public PatientController(PatientService pservice) {

		super();
		this.pservice = pservice;

		// TODO Auto-generated constructor stub
	}

	@PostMapping("/create")
	public ResponseEntity<?> createPatient(@Valid @RequestBody PatientDTO pobj, HttpServletRequest request) {
		try {

			String ipAddress = RequestUtil.getClientIp(request);
			String deviceInfo = request.getHeader("User-Agent");

			return pservice.createPatient(pobj, ipAddress, deviceInfo);

		} catch (Exception e) {
			// TODO: handle exception
			System.out.print("exceptio at create patient:" + e.getMessage());
		}
		// TODO: process POST request
		return ResponseEntity.ok(new MessageResponse("Patient updation terminated!"));
	}

	@GetMapping("/getList")
	public List<Map<String, Object>> getAppointmentList(@Valid @RequestParam String role, Integer user_id) {

		try {
			System.out.println("role:" + role);
//			if(role.contains("ROLE_DOCTOR")) {
//				
//				return pservice.getAllPatientsByUserId(user_id);
//				
//			}else {
			return pservice.getAllPatients(role, user_id);
//			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		return null;

	}

	@PostMapping("/setPrescription")
	public ResponseEntity<?> setPrescription(@Valid @RequestBody PrescriptonDTO probj, HttpServletRequest request) {
		// TODO: process POST request

		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");

		try {

			return pservice.setPrescriptions(probj, ipAddress, deviceInfo);

		} catch (Exception e) {
			// TODO: handle exception
		}

		return ResponseEntity.ok(new MessageResponse("Patient updation terminated!"));
	}
	

	@GetMapping("/getBillingList")
	public List<Map<String, Object>> getPaymentPendingList(@RequestParam String role, int user_id) {
		return pservice.getBillingByHospitalId(user_id, role);
	}

	@PostMapping("/pay")
	public ResponseEntity<?> pay(@Valid @RequestBody BillingDTO bobj, HttpServletRequest request) {

		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");

		return pservice.payBilling(bobj, ipAddress, deviceInfo);

	}

	@GetMapping("/getPatientsByMobile")
	public List<Map<String, Object>> getPatientsByMobile(@RequestParam String mobile, Integer user_id, String role) {
		return pservice.getPatientsByMobile(mobile, user_id);
	}

	@PostMapping("/makeAppointment")
	public ResponseEntity<?> makeAppoinment(@Valid @RequestBody PatientDTO pdto, HttpServletRequest request) {

		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");

		return pservice.makeAppointment(pdto, ipAddress, deviceInfo);

	}

	@PostMapping("/setVitals")
	public ResponseEntity<?> setVitals(@Valid @RequestBody MedicalRecordsDTO mobj, HttpServletRequest request) {
		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");

		return pservice.setVitals(mobj, ipAddress, deviceInfo);
	}

	@PostMapping("/download")
	public ResponseEntity<InputStreamResource> generatePrescriptionPdf(@Valid @RequestParam String role,Integer mr_id) {

		ByteArrayInputStream pdf = pservice.generatePrescriptionPdf(mr_id);

		HttpHeaders headers = new HttpHeaders();
		headers.add("Content-Disposition", "inline; filename=prescription.pdf");

		return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF)
				.body(new InputStreamResource(pdf));
	}

	@PostMapping("/downloadBill")
	public ResponseEntity<InputStreamResource> generateBillPdf(@Valid @RequestParam String role, Integer mr_id) {

		ByteArrayInputStream pdf = pservice.generateBill(mr_id);

		HttpHeaders headers = new HttpHeaders();
		headers.add("Content-Disposition", "inline; filename=bill.pdf");

		return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF)
				.body(new InputStreamResource(pdf));
	}

	@GetMapping("/getPatientHistory")
	public List<Map<String, Object>> getPatientHistoryReport(@RequestParam String role, String from_date,
			String to_date, int user_id) {

		return pservice.getPatientHistoryByUser(from_date, to_date, user_id, role);

	}

	@GetMapping("/historyPDF")
	public ResponseEntity<InputStreamResource> getPatientHistoryPDF(@Valid @RequestParam String role, String from_date, String to_date) {

		ByteArrayInputStream pdf = pservice.getPatientHistoryPDF(from_date, to_date);

		HttpHeaders headers = new HttpHeaders();
		headers.add("Content-Disposition", "inline; filename=history.pdf");

		return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF)
				.body(new InputStreamResource(pdf));
	}

	@GetMapping("/getPatientProfile")
	public List<Map<String, Object>> getPatientProfile(@RequestParam Integer patient_id, Integer mr_id) {
		return pservice.getPatientProfileByMedicalRecordId(patient_id, mr_id);
	}

	@GetMapping("/getPatientProfileHistory")
	public List<Map<String, Object>> getPatientProfileHistory(@RequestParam Integer patient_id) {
		return pservice.getPatientProfileHistory(patient_id);
	}

	@GetMapping("/getPatientMedications")
	public List<Map<String, Object>> getPatientMedications(@RequestParam Integer mr_id) {
		return pservice.getMedicationsByMrid(mr_id);
	}

//	@PostMapping(value = "/uploadReport",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	public ResponseEntity<?> uploadReport(@RequestPart("file") MultipartFile file,@RequestBody MedicalReportsDTO robj) {
//	            return pservice.uploadReport(file,robj);
//	 }

	@PostMapping(value = "/uploadReport", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadReport(@RequestParam("file") MultipartFile file, @RequestParam("mr_id") Integer mrId,
			@RequestParam("patient_id") Integer patientId, @RequestParam("report_type_id") Integer reportTypeId,
			@RequestParam("report_name") String reportName,
			@RequestParam(value = "remarks", required = false) String remarks,
			@RequestParam("report_id") Integer report_id, @RequestParam("user_id") Integer uploadedBy,
			@RequestParam("priority") String priority,
			@RequestParam("test_number") String test_number,
			@RequestParam("impressions") String impressions,
			@RequestParam("notes") String notes, HttpServletRequest request) {

		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");

		MedicalReportsDTO robj = new MedicalReportsDTO();
		robj.setMr_id(mrId);
		robj.setPatient_id(patientId);
		robj.setReport_type_id(reportTypeId);
		robj.setReport_name(reportName);
		robj.setRemarks(remarks);
		robj.setUser_id(uploadedBy);
		robj.setReport_id(report_id);
		robj.setPriority(priority);
		robj.setTestNumber(test_number);
		robj.setImpression(impressions);
		robj.setNotes(notes);
		robj.setScanned_by(uploadedBy);

		return pservice.uploadReport(file, robj, ipAddress, deviceInfo);
	}
	
	@PostMapping(value = "/uploadRImages", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadRImages(@RequestParam("file") MultipartFile file, 
			@RequestParam("report_id") Integer report_id, @RequestParam("user_id") Integer uploadedBy, HttpServletRequest request) {

		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");

		MedicalReportsDTO robj = new MedicalReportsDTO();
		robj.setUser_id(uploadedBy);
		robj.setReport_id(report_id);
		
		return pservice.uploadRImages(file, robj);
	}

	@GetMapping("/getReportCategory")
	public List<Map<String, Object>> getReportCategory(@RequestParam(required = false) Integer center_id) {
		return pservice.getReportCategory(center_id);
	}

	@GetMapping("/getReportTypes")
	public List<Map<String, Object>> getReportTypes(@RequestParam(required = false) Integer center_id,@RequestParam Integer category_id) {
		return pservice.getReportTypes(category_id,center_id);
	}

	@GetMapping("/getRecentActivity")
	public List<Map<String, Object>> getRecentActivity(@RequestParam String role, Integer user_id) {
		return pservice.getRecentPatientList(role, user_id);
	}

	@PostMapping("/cancelRefund")
	public ResponseEntity<?> cancelRefund(@Valid @RequestBody RefundDTO robj) {
		return pservice.cancelRefund(robj.getBilling_id(), robj.getUser_id(), robj.getReason(), robj.getAmount());
	}

	@PostMapping("/cancelAppointment")
	public ResponseEntity<?> cancelAppointment(@RequestParam Integer user_id, Integer mr_id,String reason,
			HttpServletRequest request) {
		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");
		return pservice.cancelAppointment(user_id, mr_id, ipAddress, deviceInfo,reason);
	}

	@GetMapping("/searchPatient")
	public List<Map<String, Object>> searchPatient(@RequestParam String search_key, Integer user_id, String role) {
		// TODO: process POST request

		if (search_key == null) {
			return Collections.emptyList(); // avoid heavy DB load
		}

		return pservice.searchPatient(search_key, user_id, role);

	}

	@PostMapping("/confirmAppointment")
	public ResponseEntity<?> confirmAppointment(@RequestBody BillingDTO bobj, HttpServletRequest request) {
		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");
		return pservice.confirmAppointment(bobj, ipAddress, deviceInfo);
	}

	@GetMapping("/getBloodgroups")
	public List<Map<String, Object>> getBloodGroups(@RequestParam Integer user_id) {
		return pservice.getBloodGroups();
	}

	@PostMapping("/editProfile")
	public ResponseEntity<?> editPatientProfile(@RequestBody PatientDTO pdto) {
		return pservice.editPatientProfile(pdto);
	}

	@PostMapping("/rescheduleSlot")
	public ResponseEntity<?> rescheduleSlot(@RequestBody PatientDTO pobj, HttpServletRequest request) {

		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");

		return pservice.rescheduleSlot(pobj, ipAddress, deviceInfo);
	}

	@GetMapping("/getFollowupByDate")
	public List<Map<String, Object>> getFollowupByDate(@RequestParam int user_id, @RequestParam String date) {

		return pservice.getFollowupByDate(user_id, date);
	}

	@GetMapping("/getActivityByPatientVisit")
	public ResponseEntity<?> getActivityByPatientVisit(@RequestParam("user_id") Long userId,
			@RequestParam("patient_id") Long patientId, @RequestParam(value = "mr_id", required = false) Long mrId) {

		List<Map<String, Object>> activityList = pservice.getActivityByPatientVisit(userId, patientId, mrId);

		return ResponseEntity.ok(activityList);
	}

	@GetMapping("/getToBeTestReports")
	public List<Map<String, Object>> getToBeTestReports(@RequestParam Integer patient_id) {
		return pservice.getToBeTestReport(patient_id);
	}

	@GetMapping("/getUpcomingAppointments")
	public List<Map<String, Object>> getUpcomingAppointments(@RequestParam Integer user_id, Integer patient_id) {
		return pservice.getUpcomingAppointments(user_id, patient_id);
	}

	@GetMapping("/getPastAppointments")
	public List<Map<String, Object>> getPastAppointments(@RequestParam Integer user_id, Integer patient_id) {
		return pservice.getPastAppointments(user_id, patient_id);
	}

	@GetMapping("/getReminders")
	public List<Map<String, Object>> getReminders(@RequestParam Integer user_id) {
		return pservice.getReminders(user_id);
	}

	@PostMapping("/updateNotifications")
	public ResponseEntity<?> updateNotifications(@RequestBody NotificationDTO nobj) {
		return pservice.updateNotifications(nobj);
	}

	@GetMapping("/getNotificationSettings")
	public List<Map<String, Object>> getNotificationSettings(@RequestParam Integer user_id) {
		return pservice.getAllNotifications(user_id);
	}

	@GetMapping("/getPrescriptionData")
	public List<Map<String, Object>> getPrescriptionData(@RequestParam Integer mr_id) {
		return pservice.getPrescriptionData(mr_id);
	}

	@GetMapping("/getBillData")
	public List<Map<String, Object>> getBillData(@RequestParam Integer mr_id) {
		return pservice.getBillData(mr_id);
	}

	@GetMapping("/getLastVisitMedications")
	public List<Map<String, Object>> getLastVisitMedications(@RequestParam Integer patient_id, Integer mr_id) {
		return pservice.getLastVisitMedications(patient_id, mr_id);
	}
		
	@GetMapping("/getTokenDashboard")
	public Object getTokenDashboard(@RequestParam Integer user_id) {
	    return pservice.getTokenDashboard(user_id);
	}

}
