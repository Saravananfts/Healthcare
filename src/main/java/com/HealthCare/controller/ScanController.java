package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.BillingDTO;
import com.HealthCare.DTO.LabRequestDTO;
import com.HealthCare.DTO.MedicalImagesDTO;
import com.HealthCare.DTO.MedicalReportsDTO;
import com.HealthCare.DTO.ScanPricingDTO;
import com.HealthCare.DTO.StaffDTO;
import com.HealthCare.service.ScanService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/v1/scan")
public class ScanController {

	 private final ScanService scanService; 
	    
	    public ScanController(ScanService scanService) {
			this.scanService = scanService;
		}
	    
	    @PostMapping("/create")
	    public ResponseEntity<?> createCenter(@RequestBody LabRequestDTO request) {
	    	return scanService.createCenters(request);
	    }
	    
	    @GetMapping("/getScanCenters")
	    public List<Map<String, Object>> getScanCenters(@RequestParam int user_id) {
	    	return scanService.getScanCenters(user_id);
	    }
	    
	    @GetMapping("/getActiveScanCenters")
	    public List<Map<String, Object>> getActiveScanCenters(@RequestParam int user_id) {
	    	return scanService.getActiveScanCenters(user_id);
	    }
	    
	    @PostMapping("/update")
	    public ResponseEntity<?> updateCenter(@RequestBody LabRequestDTO request) {
	    	return scanService.updateCenter(request);
	    }

	  /*  @PostMapping("/delete")
	    public ResponseEntity<?> deactivateCenter(@RequestParam int id) {
	    	return scanService.deactivateCenter(id);
	    }*/
	    
	    @PostMapping("/createPricing")
	    public ResponseEntity<?> setScanPricing(@RequestBody ScanPricingDTO request) { 
	    	return scanService.setScanPricing(request);
	    }
	    
	    @PostMapping("/updateMargin")
	    public ResponseEntity<?> updateMargin(@RequestBody ScanPricingDTO request) {
	    	return scanService.updateScanPricing(request);    
	    }

	    @GetMapping("/getPricing")
	    public List<Map<String, Object>> getScanPricing(@RequestParam int user_id) {
	    	return scanService.getScanPricing(user_id);
	    }

	    @PostMapping("/deleteMargin")
	    public ResponseEntity<?> deleteMargin(@RequestParam int id) {
	    	return scanService.deactivateScanPricing(id);
	    }
	    
	    @PostMapping("/createScanPricing")
	    public ResponseEntity<?> setCreateScanCPricing(@RequestBody ScanPricingDTO request) { 
	    	return scanService.createScanCPricing(request);
	    }
	    
	    @PostMapping("/updateScanPricing")
	    public ResponseEntity<?> updateScanCPricing(@RequestBody ScanPricingDTO request) {
	    	return scanService.updateScanCPricing(request);    
	    }

	    @GetMapping("/getScanPricing")
	    public List<Map<String, Object>> getScanCPricing(@RequestParam int user_id) {
	    	return scanService.getScanCPricing(user_id);
	    }

	    @PostMapping("/deleteScanPricing")
	    public ResponseEntity<?> deleteScanPricing(@RequestParam int id) {
	    	return scanService.deleteScanCPricing(id);
	    }
	    
	    @GetMapping("/getScanOrders")
	    public List<Map<String, Object>> getScanOrders(@RequestParam int user_id,@RequestParam(required = false) Integer center_id) {
	    	return scanService.getScanOrders(user_id,center_id);
	    }
	    
	    @GetMapping("/getBillingData")
	    public Map<String, Object> getBillingData(@RequestParam int user_id) {
	    	return scanService.getBillingData(user_id);
	    }
	    
	    
	    @GetMapping("/getCenterwiseOrders")
	    public List<Map<String, Object>> getCenterwiseOrders(@RequestParam int user_id) {
	    	return scanService.getCenterWiseOrders(user_id);
	    }

	    @GetMapping("/getMarginPrice")
	    public Map<String, Object> getMarginPrice(@RequestParam int center_id){	    		 
	    	return scanService.getScanMarginPrice(center_id);
	    }
	    
	    @PostMapping("/updatePayment")
	    public ResponseEntity<?> updatePayment(@RequestParam int user_id,int id) {
	    	return scanService.updatePayment(user_id, id);
	    }
	    
	    @PostMapping("/sendOtp")
	    public ResponseEntity<?> sendOtp(@RequestParam int user_id, @RequestParam int center_id) {
	    	return scanService.sendOtp(user_id, center_id);
	    }
	    
	    @PostMapping("/verifyOtp")
	    public ResponseEntity<?> verifyOtp(@RequestParam int user_id, @RequestParam int center_id,
	    		@RequestParam String otp) {
	    	return scanService.verifyLabOtp(user_id, center_id, otp);
	    }
	    
	    @PostMapping("/createStaff")
	    public ResponseEntity<?> createStaff(@RequestBody StaffDTO request) {
	    	return scanService.createStaff(request);
	    }
	    
	    @PostMapping("/centersPayment")
	    public ResponseEntity<?> makePayment(@RequestBody BillingDTO dto) {
	        return scanService.makePayment(dto);
	    }

	    @PostMapping("/centersRefund")
	    public ResponseEntity<?> refundPayment(@RequestBody BillingDTO dto) {
	        return scanService.refundPayment(dto);
	    }
	    
	    @GetMapping("/generateReport")
	    public List<Map<String, Object>> generateReport(@RequestParam int user_id,int report_id) {
	    	return scanService.generateReport(user_id, report_id);
	    }
	    
	    @GetMapping("/getRImages")
	    public List<Map<String, Object>> getRImages(@RequestParam int user_id,int report_id) {
	    	return scanService.getRImages(user_id, report_id);
	    }
	    
	    @PostMapping("/updateRImages")
	    public ResponseEntity<?> updateRImages(@RequestBody List<MedicalImagesDTO> request) {
	    	return scanService.updateRImages(request);
	    }
	    
	    @PostMapping("/updateImpression")
	    public ResponseEntity<?> updateImpression(@RequestBody MedicalReportsDTO request) {
	    	return scanService.updateImpression(request);
	    }
	    
	    @GetMapping("/patientScanReports")
	    public List<Map<String, Object>> patientScanReports(  @RequestParam int user_id,  @RequestParam int patient_id) {	          
	        return scanService.patientScanReports(user_id, patient_id);
	    }
	    
	    
	    
	    
}
