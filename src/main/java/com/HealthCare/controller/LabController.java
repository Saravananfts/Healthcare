package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.InventoryLogDTO;
import com.HealthCare.DTO.LabOrderDTO;
import com.HealthCare.DTO.LabRequestDTO;
import com.HealthCare.DTO.LabServicePriceDTO;
import com.HealthCare.DTO.LabStockDTO;
import com.HealthCare.service.LabService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/v1/labs")
public class LabController {
		
	    private final LabService labService;
	    
	    public LabController(LabService labService) {
			this.labService = labService;
		}

	    @PostMapping("/create")
	    public ResponseEntity<?> createLab(@RequestBody LabRequestDTO request) {
	    	System.out.println("hospital_id:"+request.getUser_id());
	        return labService.createLab(request);
	    }
	    
	    @PostMapping("/delete")
	    public ResponseEntity<?> deleteLab(@RequestParam int id) {
	        return labService.deleteLab(id);
	    }
	    
	    @PostMapping("/update")
	    public ResponseEntity<?> updateLab(
	            @RequestBody LabRequestDTO request) {
	        return labService.updateLab(request);
	    }
	    
	    @GetMapping("/getLabs")
	    public List<Map<String, Object>> getLabs(int user_id) {
	    	return labService.getLabs(user_id);
	    }
	    
	    @GetMapping("/getLabOrderTypes")
	    public List<Map<String, Object>> getLabOrderTypes() {
	    	return labService.getLabOrderTypes();
	    }
	    
	    @PostMapping("/setOrderPricing")
	    public ResponseEntity<?> setOrderPricing(@RequestBody LabServicePriceDTO request) {
	    	return labService.createLabServicePrice(request);
	    }
	    
	    @GetMapping("/getLabPricing")
	    public List<Map<String, Object>> getLabPricing(@RequestParam int user_id) {
	    	return labService.getLabPricing(user_id);
	    }
	    
	    @GetMapping("/getServices")
	    public List<Map<String, Object>> getServices(@RequestParam int user_id,int lab_id) {
	    	return labService.getLabServices(user_id, lab_id);
	    }

	  
	    
	    @PostMapping("/createLabOrder")
	    public ResponseEntity<?> createLabOrder(@RequestBody LabOrderDTO request) {
	    	return labService.createLabOrder(request);
	    }
	    
	    @GetMapping("/getLabOrders")
	    public List<Map<String, Object>> getLabOrders(@RequestParam int user_id) {
	    	return labService.getLabOrders(user_id);
	    }
	    
	    @GetMapping("/getLabwiseOrders")
	    public List<Map<String, Object>> getLabwiseOrders(@RequestParam int user_id) {
	    	return labService.getLabwiseOrders(user_id);
	    }

	    
	    @PostMapping("/confirmOrder")
	    public ResponseEntity<?> confirmOrder(@RequestParam int user_id,int id,String delivery_date,String status) {
	    	return labService.confirmOrder(id, delivery_date, status, user_id);
	    }
	    
	    @PostMapping("/patientOrdPayment")
	    public ResponseEntity<?> patientOrdPayment(@RequestParam int user_id,int procedure_id,int patient_id,double amount,String payment_mode) {
	    	return labService.makePatientOrderPayment(user_id, procedure_id, patient_id, amount, payment_mode);
	    }
	    
	    @GetMapping("/getOrderBill")
	    public List<Map<String, Object>> getOrderBill(@RequestParam int user_id,int procedure_id,int patient_id) {
	    	return labService.getOrderBill(user_id, procedure_id, patient_id);
	    }
	    
	    @PostMapping("/makePrcPayment")
	    public ResponseEntity<?> makePurchasePayment(@RequestParam double amount,int user_id,int order_id,String payment_mode) {
	    	return labService.makePurchasePayment(amount, user_id, order_id, payment_mode);
	    	
	    }
	    
	    @PostMapping("/sendOtp")
	    public ResponseEntity<?> sendOtp(@RequestParam int user_id, @RequestParam int lab_id) {
	    	return labService.sendOtp(user_id, lab_id);
	    }
	    
	    @PostMapping("/verifyOtp")
	    public ResponseEntity<?> verifyOtp(@RequestParam int user_id, @RequestParam int lab_id,
	    		@RequestParam String otp) {
	    	return labService.verifyLabOtp(user_id, lab_id, otp);
	    }
	    
	   /* @GetMapping("/getStockDropdowns")
	    public Map<String, Object> getStockDropdowns() {
	    	return labService.getLabStockDropdowns();
	    }

	    @PostMapping("/saveStock")
	    public ResponseEntity<?> saveStock(@RequestBody LabStockDTO request) {
	    	return labService.saveLabStock(request);
	    }

	    @GetMapping("/getStock")
	    public List<Map<String, Object>> getStock(@RequestParam int user_id,
	    		@RequestParam(required = false) Integer lab_id)
	    		 {
	    	return labService.getLabStocks(user_id, lab_id);
	    }

	    @PostMapping("/deleteStock")
	    public ResponseEntity<?> deleteStock(@RequestParam int id) {
	    	return labService.deleteLabStock(id);
	    }

	    @PostMapping("/adjustStock")
	    public ResponseEntity<?> adjustStock(@RequestParam int id, @RequestParam int quantity) {
	    	return labService.adjustLabStock(id, quantity);
	    }

	    @PostMapping("/stockIn")
	    public ResponseEntity<?> stockIn(@RequestBody InventoryLogDTO request) {
	    	return labService.stockIn(request);
	    }

	    @PostMapping("/stockOut")
	    public ResponseEntity<?> stockOut(@RequestBody InventoryLogDTO request) {
	    	return labService.stockOut(request);
	    }

	    @GetMapping("/getInventoryLogs")
	    public List<Map<String, Object>> getInventoryLogs(@RequestParam int user_id,
	    		@RequestParam(required = false) String action,
	    		@RequestParam(required = false) Integer stock_id) {
	    	return labService.getInventoryLogs(user_id, action, stock_id);
	    }*/
	    
	    
	    
	    
	
}
