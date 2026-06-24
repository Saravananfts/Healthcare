package com.HealthCare.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.HealthCare.DTO.InventoryLogDTO;
import com.HealthCare.DTO.LabOrderDTO;
import com.HealthCare.DTO.LabRequestDTO;
import com.HealthCare.DTO.LabServicePriceDTO;
import com.HealthCare.DTO.LabStockDTO;

public interface LabService {

	 ResponseEntity<?> createLab(LabRequestDTO request);
     ResponseEntity<?> deleteLab(int labId);
     ResponseEntity<?> updateLab(LabRequestDTO request);
     List<Map<String, Object>> getLabs(int user_id);
     List<Map<String, Object>> getLabOrderTypes();
     
     ResponseEntity<?> createLabServicePrice(LabServicePriceDTO request);
     List<Map<String, Object>> getLabPricing(int user_id);
     List<Map<String, Object>> getLabServices(int user_id,int lab_id);
     
     
     ResponseEntity<?> createLabOrder(LabOrderDTO request);
     List<Map<String, Object>> getLabOrders(int user_id);
     List<Map<String, Object>> getLabwiseOrders(int user_id);
     
     
     ResponseEntity<?> confirmOrder(int id,String delivery_date,String status,int user_id);
     ResponseEntity<?> makePatientOrderPayment(int user_id,int procedure_id,int patient_id,double amount,String payment_mode);
     
     List<Map<String, Object>> getOrderBill(int user_id,int procedure_id,int patient_id);
     ResponseEntity<?> makePurchasePayment(double amount,int user_id,int order_id,String payment_mode);
     
     ResponseEntity<?> sendOtp(int user_id, int lab_id);
     ResponseEntity<?> verifyLabOtp(int user_id, int lab_id, String otp);
     
    /* Map<String, Object> getLabStockDropdowns();
     ResponseEntity<?> saveLabStock(LabStockDTO request);
     List<Map<String, Object>> getLabStocks(int user_id, Integer lab_id);
     ResponseEntity<?> deleteLabStock(int id);
     ResponseEntity<?> adjustLabStock(int id, int quantity);
     ResponseEntity<?> stockIn(InventoryLogDTO request);
     ResponseEntity<?> stockOut(InventoryLogDTO request);
     List<Map<String, Object>> getInventoryLogs(int user_id, String action, Integer stock_id);*/
     
}
