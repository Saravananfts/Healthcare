package com.HealthCare.service.impl;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.EntityData;
import com.HealthCare.DTO.InventoryLogDTO;
import com.HealthCare.DTO.InventoryStockDTO;
import com.HealthCare.model.InventoryLogs;
import com.HealthCare.model.InventoryStock;
import com.HealthCare.repository.InventoryLogsRepository;
import com.HealthCare.repository.InventoryStockRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.FuntionalUtil;
import com.HealthCare.service.InventoryService;


@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryStockRepository inventoryRepo;

    @Autowired
    private InventoryLogsRepository logRepo;

    @Autowired
    private UserRepository urepo;

    @Autowired
    private FuntionalUtil funcUtil;

    @Override
    public ResponseEntity<?> saveStock(InventoryStockDTO request) {

        String role = urepo.getRoleNameByUserId(request.getUser_id());
        EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());

        if (request.getAvailable_quantity() < 0 || request.getUsed_quantity() < 0 || request.getMinimum_quantity() < 0) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock quantities should not be negative"));
        }

        int duplicate = inventoryRepo.countDuplicateStock(ed.getHospital_id(), request.getProduct_name(), request.getId());

        if (duplicate > 0) {
            return ResponseEntity.badRequest().body(new MessageResponse("Product already exists"));
        }

        InventoryStock stock;

        if (request.getId() > 0) {
            stock = inventoryRepo.findActiveStockById(request.getId(), true);
            if (stock == null) {
                return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
            }
        } else {
            stock = new InventoryStock();
            stock.setIs_active(true);
        }

        stock.setHospital_id(ed.getHospital_id());
        stock.setCategory(request.getCategory());
        stock.setProduct_name(request.getProduct_name());
        stock.setUnit(request.getUnit());
        stock.setAvailable_quantity(request.getAvailable_quantity());
        stock.setUsed_quantity(request.getUsed_quantity());
        stock.setMinimum_quantity(request.getMinimum_quantity());
        stock.setStorage_location(request.getStorage_location());
        stock.setNotes(request.getNotes());

        /*
         * Future Use
         *
         * stock.setModule_type("LAB");
         * stock.setModule_id(request.getLab_id());
         * stock.setService_id(request.getService_id());
         *
         * stock.setModule_type("PHARMACY");
         * stock.setService_id(request.getMedicine_id());
         */

        inventoryRepo.save(stock);
        return ResponseEntity.ok(new MessageResponse("Stock saved successfully"));
    }

    @Override
    public Map<String, Object> getStocks(int user_id) {

        String role = urepo.getRoleNameByUserId(user_id);
        EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
        List<Map<String, Object>> stocks = inventoryRepo.getStocks(ed.getHospital_id());

        Map<String, Object> response = new HashMap<>();

        if (stocks == null || stocks.isEmpty()) {
            response.put("totalStockItems", 0);
            response.put("totalUnitsStock", 0);
            response.put("lowStockAlert", 0);
            response.put("stocks", Collections.emptyList());
            response.put("lowStockItems", Collections.emptyList());
            return response;
        }

        int totalStockItems = stocks.size();
        int totalUnitsStock = stocks.stream()
                .mapToInt(stock -> ((Number) stock.get("available_quantity")).intValue())
                .sum();
        List<Map<String, Object>> lowStockItems = stocks.stream()
                .filter(stock -> ((Number) stock.get("is_low_stock")).intValue() == 1)
                .toList();

        response.put("totalStockItems", totalStockItems);
        response.put("totalUnitsStock", totalUnitsStock);
        response.put("lowStockAlert", lowStockItems.size());
        response.put("stocks", stocks);
        response.put("lowStockItems", lowStockItems);

        return response;
    }

    @Override
    public ResponseEntity<?> deleteStock(int id) {

        InventoryStock stock = inventoryRepo.findActiveStockById(id, true);

        if (stock == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
        }

        inventoryRepo.deactivateStock(id);
        return ResponseEntity.ok(new MessageResponse("Stock deleted successfully"));
    }

    @Override
    public ResponseEntity<?> adjustStock(int id, int quantity) {

        InventoryStock stock = inventoryRepo.findActiveStockById(id, true);

        if (stock == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
        }

        if ((stock.getAvailable_quantity() + quantity) < 0) {
            return ResponseEntity.badRequest().body(new MessageResponse("Insufficient stock"));
        }

        inventoryRepo.adjustAvailableStock(id, quantity);
        return ResponseEntity.ok(new MessageResponse("Stock adjusted successfully"));
    }

    @Override
    public ResponseEntity<?> stockIn(InventoryLogDTO request) {

        String role = urepo.getRoleNameByUserId(request.getUser_id());
        EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
        int quantity = getWholeQuantity(request.getQuantity());

        if (request.getStock_id() <= 0 || quantity <= 0) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock item and quantity are required"));
        }

        InventoryStock stock = inventoryRepo.findActiveStockById(request.getStock_id(), true);

        if (stock == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
        }

        int updated = inventoryRepo.stockIn(stock.getId(), ed.getHospital_id(), quantity);

        if (updated == 0) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock not updated"));
        }

        saveInventoryLog(ed.getHospital_id(), stock.getId(), request.getBatch_no(),
                BigDecimal.valueOf(quantity), request.getUser_id(), "STOCK_IN",
                request.getOrder_id(), request.getReason());

        return ResponseEntity.ok(new MessageResponse("Stock IN recorded successfully"));
    }

    @Override
    public ResponseEntity<?> stockOut(InventoryLogDTO request) {

        String role = urepo.getRoleNameByUserId(request.getUser_id());
        EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
        int quantity = getWholeQuantity(request.getQuantity());

        if (request.getStock_id() <= 0 || quantity <= 0) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock item and quantity are required"));
        }

        InventoryStock stock = inventoryRepo.findActiveStockById(request.getStock_id(), true);

        if (stock == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("Stock not found"));
        }

        int updated = inventoryRepo.stockOut(stock.getId(), ed.getHospital_id(), quantity);

        if (updated == 0) {
            return ResponseEntity.badRequest().body(new MessageResponse("Insufficient stock"));
        }

        saveInventoryLog(ed.getHospital_id(), stock.getId(), request.getBatch_no(),
                BigDecimal.valueOf(quantity).negate(), request.getUser_id(), "STOCK_OUT",
                request.getOrder_id(), request.getReason());

        return ResponseEntity.ok(new MessageResponse("Stock OUT recorded successfully"));
    }

    @Override
    public List<Map<String, Object>> getInventoryLogs(int user_id, String action, Integer stock_id) {

        String role = urepo.getRoleNameByUserId(user_id);
        EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, user_id);
        List<Map<String, Object>> logs = logRepo.getInventoryLogs(ed.getHospital_id(), action, stock_id);

        if (logs == null || logs.isEmpty()) {
            return Collections.emptyList();
        }

        return logs;
    }

    private int getWholeQuantity(double quantity) {
        if (quantity <= 0 || quantity % 1 != 0) return 0;
        return (int) quantity;
    }

    private void saveInventoryLog(int hospital_id, int stock_id, String batch_no, BigDecimal qty_change,
            int created_by, String action, String order_id, String reason) {

        InventoryLogs log = new InventoryLogs();
        log.setHospital_id(hospital_id);
        log.setStock_id(stock_id);
        log.setBatch_no(batch_no);
        log.setQty_change(qty_change);
        log.setCreated_by(created_by);
        log.setAction(action);
        log.setOrder_id(order_id);
        log.setReason(reason);

        logRepo.save(log);
    }

    public Map<String, Object> getLatestStockIn(Integer stockId) {
        return logRepo.getLatestStockIn(stockId);
    }

    @Override
    public List<Map<String, Object>> getTransactions(Integer userId, String action) {

        String role = urepo.getRoleNameByUserId(userId);
        EntityData ed = funcUtil.getHospitalIdDoctorIdByRoleUserId(role, userId);

        return logRepo.getTransactions(ed.getHospital_id(), action);
    }
}