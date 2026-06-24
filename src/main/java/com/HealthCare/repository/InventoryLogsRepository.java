package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.HealthCare.model.InventoryLogs;

@Repository
public interface InventoryLogsRepository extends JpaRepository<InventoryLogs, Long> {

	/*@Query(value = "SELECT il.id AS transaction_id, il.hospital_id, il.stock_id, il.service_id, lps.product_name, lps.category, lps.unit, il.batch_no, il.qty_change, il.created_by, il.action, il.order_id, il.reason, DATE_FORMAT(il.created_at,'%Y-%m-%d') AS transaction_date FROM inventory_logs il LEFT JOIN lab_product_stock lps ON lps.id = il.stock_id WHERE il.hospital_id=:hospital_id AND (:action IS NULL OR :action='' OR il.action=:action) AND (:stock_id IS NULL OR :stock_id=0 OR il.stock_id=:stock_id) ORDER BY il.id DESC", nativeQuery = true)
	List<Map<String, Object>> getInventoryLogs(
			@Param("hospital_id") int hospital_id,
			@Param("action") String action,
			@Param("stock_id") Integer stock_id);*/
	
	@Query(value = "SELECT * FROM inventory_logs WHERE hospital_id=:hospital_id AND (:action IS NULL OR action=:action) AND (:stock_id IS NULL OR stock_id=:stock_id) ORDER BY id DESC",
		       nativeQuery = true)
		List<Map<String,Object>> getInventoryLogs(@Param("hospital_id") int hospital_id, @Param("action") String action, @Param("stock_id") Integer stock_id);

		@Query(value = "SELECT * FROM inventory_logs WHERE stock_id = :stockId AND action = 'STOCK_IN' ORDER BY created_at DESC LIMIT 1",
		       nativeQuery = true)
		Map<String,Object> getLatestStockIn(@Param("stockId") Integer stockId);

		@Query(value = "SELECT il.id, il.stock_id, s.product_name, s.category, il.action, il.batch_no, il.qty_change, il.order_id, il.reason, il.created_by, u.username AS created_by_username, il.created_at FROM inventory_logs il INNER JOIN inventory_stock s ON s.id = il.stock_id LEFT JOIN users u ON u.id = il.created_by WHERE il.hospital_id = :hospitalId AND (:action IS NULL OR il.action = :action) ORDER BY il.created_at DESC",
		       nativeQuery = true)
		List<Map<String, Object>> getTransactions(@Param("hospitalId") Integer hospitalId, @Param("action") String action);
	

	
}
