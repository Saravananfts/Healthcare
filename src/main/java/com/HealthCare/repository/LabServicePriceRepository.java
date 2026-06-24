package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.LabServicePrice;

public interface LabServicePriceRepository extends JpaRepository<LabServicePrice, Integer>{
 
	@Query(value = "SELECT lsp.id, lm.lab_name, lot.order_type_name, "
	        + "lsp.material, lsp.shade_type, "
	        + "lsp.purchase_price, lsp.selling_price "
	        + "FROM lab_service_price lsp "
	        + "JOIN lab_master lm ON lm.id = lsp.lab_id "
	        + "JOIN lab_order_types lot ON lot.id = lsp.service_id "
	        + "WHERE lsp.hospital_id=:hospital_id "
	        + "AND lsp.is_active=1",
	        nativeQuery = true)
	List<Map<String, Object>> getLabServicePrice(@Param("hospital_id") int hospital_id);
	
	@Query(value = "SELECT lsp.service_id, lot.order_type_code, lsp.selling_price "
	        + "FROM lab_service_price lsp "
	        + "JOIN lab_order_types lot ON lot.id = lsp.service_id "
	        + "WHERE lsp.hospital_id=:hospital_id "
	        + "AND lsp.lab_id=:lab_id "
	        + "AND lsp.is_active=1 "
	        + "AND lot.active_flag=1",
	        nativeQuery = true)
	List<Map<String, Object>> getLabServices(
	        @Param("hospital_id") int hospital_id,
	        @Param("lab_id") int lab_id);
	
	@Query(value = "select purchase_price from lab_service_price where service_id=:service_id and hospital_id=:hospital_id and lab_id=:lab_id limit 1",nativeQuery = true)
	double getPurchasePrice(int service_id,int hospital_id,int lab_id);
	
}
