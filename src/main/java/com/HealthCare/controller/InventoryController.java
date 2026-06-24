package com.HealthCare.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.InventoryLogDTO;
import com.HealthCare.DTO.InventoryStockDTO;
import com.HealthCare.service.InventoryService;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/saveStock")
    public ResponseEntity<?> saveStock(@RequestBody InventoryStockDTO request) {
        return inventoryService.saveStock(request);
    }

    @GetMapping("/getStocks")
    public Map<String, Object> getStocks(
            @RequestParam int user_id) {

        return inventoryService.getStocks(user_id);
    }

    @PostMapping("/deleteStock")
    public ResponseEntity<?> deleteStock(@RequestParam int id) {
        return inventoryService.deleteStock(id);
    }

    @PostMapping("/adjustStock")
    public ResponseEntity<?> adjustStock(
            @RequestParam int id,
            @RequestParam int quantity) {

        return inventoryService.adjustStock(id, quantity);
    }

    @PostMapping("/stockIn")
    public ResponseEntity<?> stockIn(
            @RequestBody InventoryLogDTO request) {

        return inventoryService.stockIn(request);
    }

    @PostMapping("/stockOut")
    public ResponseEntity<?> stockOut(
            @RequestBody InventoryLogDTO request) {

        return inventoryService.stockOut(request);
    }

    @GetMapping("/getInventoryLogs")
    public List<Map<String, Object>> getInventoryLogs(
            @RequestParam int user_id,
            @RequestParam(required = false) String action,
            @RequestParam(required = false) Integer stock_id) {

        return inventoryService.getInventoryLogs(
                user_id,
                action,
                stock_id);
    }
    @GetMapping("/getStockIn")
    public Map<String,Object> getLatestStockIn(Integer stockId){
    	return inventoryService.getLatestStockIn(stockId);
    }
    
    @GetMapping("/transactions")
    public ResponseEntity<?> getTransactions(
            @RequestParam Integer user_id,
            @RequestParam(required = false) String action) {

        return ResponseEntity.ok(
                inventoryService.getTransactions(
                        user_id,
                        action));
    }
}