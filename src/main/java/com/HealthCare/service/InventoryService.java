package com.HealthCare.service;


import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.HealthCare.DTO.InventoryLogDTO;
import com.HealthCare.DTO.InventoryStockDTO;
import com.HealthCare.model.InventoryStock;

public interface InventoryService {

	ResponseEntity<?> saveStock(InventoryStockDTO request);

  // List<Map<String, Object>> getStocks(int user_id);
	Map<String, Object> getStocks(int user_id);

    ResponseEntity<?> deleteStock(int id);

    ResponseEntity<?> adjustStock(int id, int quantity);

    ResponseEntity<?> stockIn(InventoryLogDTO request);

    ResponseEntity<?> stockOut(InventoryLogDTO request);

    List<Map<String, Object>> getInventoryLogs(int user_id,String action, Integer stock_id);
            
     Map<String,Object> getLatestStockIn(Integer stockId);

     List<Map<String, Object>> getTransactions( Integer userId,String action);
    	       
    
}
