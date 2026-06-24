package com.HealthCare.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.HealthCare.DTO.BillingDTO;
import com.HealthCare.DTO.LabRequestDTO;
import com.HealthCare.DTO.MedicalImagesDTO;
import com.HealthCare.DTO.MedicalReportsDTO;
import com.HealthCare.DTO.ScanPricingDTO;
import com.HealthCare.DTO.StaffDTO;
import com.HealthCare.model.MedicalReportImages;

public interface ScanService {
      ResponseEntity<?> createCenters(LabRequestDTO request);
      List<Map<String, Object>> getScanCenters(int user_id);
      ResponseEntity<?> updateCenter(LabRequestDTO request);
      //ResponseEntity<?> deactivateCenter(int id);
      
      ResponseEntity<?> setScanPricing(ScanPricingDTO request);
      ResponseEntity<?> updateScanPricing(ScanPricingDTO request);
      List<Map<String, Object>> getScanPricing(int user_id);
      ResponseEntity<?> deactivateScanPricing(int id);
      
      List<Map<String, Object>> getScanOrders(int user_id,Integer center_id);
      Map<String, Object> getBillingData(int user_id);
      List<Map<String, Object>> getCenterWiseOrders(int user_id);
      Map<String, Object> getScanMarginPrice(int center_id);
      
      ResponseEntity<?> updatePayment(int user_id,int id);
      
      ResponseEntity<?> sendOtp(int user_id, int center_id);
      ResponseEntity<?> verifyLabOtp(int user_id, int center_id, String otp);
      
      ResponseEntity<?> createStaff(StaffDTO request);
      List<Map<String, Object>> getCentersOrders(int center_id);
      
      ResponseEntity<?> createScanCPricing(ScanPricingDTO request);
      ResponseEntity<?> updateScanCPricing(ScanPricingDTO request);
      List<Map<String, Object>> getScanCPricing(int user_id);
      ResponseEntity<?> deleteScanCPricing(int id);
      
      ResponseEntity<?> makePayment(BillingDTO dto);
      ResponseEntity<?> refundPayment(BillingDTO dto);
      
      List<Map<String, Object>> generateReport(int user_id,int report_id);
      List<Map<String, Object>> getRImages(int user_id,int report_id);
      ResponseEntity<?> updateRImages(List<MedicalImagesDTO> images);
      
      ResponseEntity<?> updateImpression(MedicalReportsDTO request);
      List<Map<String, Object>> patientScanReports(int user_id,int patient_id);
	List<Map<String, Object>> getActiveScanCenters(int user_id);
    	        
    	        
      

}
