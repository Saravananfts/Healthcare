package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.HealthCare.model.InventoryStock;

@Repository
public interface InventoryStockRepository extends JpaRepository<InventoryStock, Integer> {
        

	@Query(value = "SELECT * FROM inventory_stock WHERE id=:id AND is_active=:active LIMIT 1", nativeQuery = true)
	InventoryStock findActiveStockById(@Param("id") int id, @Param("active") boolean active);

	@Query(value = "SELECT COUNT(1) FROM inventory_stock WHERE hospital_id=:hospital_id AND LOWER(product_name)=LOWER(:product_name) AND is_active=1 AND (:id=0 OR id<>:id)", nativeQuery = true)
	int countDuplicateStock(@Param("hospital_id") int hospital_id, @Param("product_name") String product_name, @Param("id") int id);

	@Query(value = "SELECT * FROM inventory_stock WHERE hospital_id=:hospital_id AND LOWER(product_name)=LOWER(:product_name) AND is_active=1 LIMIT 1", nativeQuery = true)
	InventoryStock findByProductName(@Param("hospital_id") int hospital_id, @Param("product_name") String product_name);

	@Query(value = "SELECT id,category,product_name,unit,available_quantity,used_quantity,minimum_quantity,storage_location,notes,CASE WHEN available_quantity<=minimum_quantity THEN 1 ELSE 0 END AS is_low_stock FROM inventory_stock WHERE hospital_id=:hospital_id AND is_active=1 ORDER BY product_name", nativeQuery = true)
	List<Map<String,Object>> getStocks(@Param("hospital_id") int hospital_id);

	@Modifying @Transactional
	@Query(value = "UPDATE inventory_stock SET available_quantity=available_quantity+:quantity,updated_at=NOW() WHERE id=:id AND hospital_id=:hospital_id AND is_active=1", nativeQuery = true)
	int stockIn(@Param("id") int id, @Param("hospital_id") int hospital_id, @Param("quantity") int quantity);

	@Modifying @Transactional
	@Query(value = "UPDATE inventory_stock SET available_quantity=available_quantity-:quantity,used_quantity=used_quantity+:quantity,updated_at=NOW() WHERE id=:id AND hospital_id=:hospital_id AND available_quantity>=:quantity AND is_active=1", nativeQuery = true)
	int stockOut(@Param("id") int id, @Param("hospital_id") int hospital_id, @Param("quantity") int quantity);

	@Modifying @Transactional
	@Query(value = "UPDATE inventory_stock SET is_active=0,updated_at=NOW() WHERE id=:id", nativeQuery = true)
	int deactivateStock(@Param("id") int id);

	@Modifying @Transactional
	@Query(value = "UPDATE inventory_stock SET available_quantity=GREATEST(available_quantity+:quantity,0),updated_at=NOW() WHERE id=:id", nativeQuery = true)
	int adjustAvailableStock(@Param("id") int id, @Param("quantity") int quantity);
}
