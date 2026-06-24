package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.HealthCare.model.LabProductStock;

@Repository
public interface LabProductStockRepository extends JpaRepository<LabProductStock, Integer> {

    @Query(value = "SELECT * FROM lab_product_stock WHERE id=:id AND is_active=:active LIMIT 1",
            nativeQuery = true)
    LabProductStock findActiveStockById(
            @Param("id") int id,
            @Param("active") boolean active);

    @Query(value = "SELECT * FROM lab_product_stock WHERE hospital_id=:hospital_id AND lab_id=:lab_id AND service_id=:service_id AND is_active=1 LIMIT 1",
            nativeQuery = true)
    LabProductStock findActiveStockForOrder(
            @Param("hospital_id") int hospital_id,
            @Param("lab_id") int lab_id,
            @Param("service_id") int service_id);

    @Query(value = "SELECT * FROM lab_product_stock WHERE hospital_id=:hospital_id AND service_id=:service_id AND is_active=1 LIMIT 1",
            nativeQuery = true)
    LabProductStock findActiveStockByHospitalAndService(
            @Param("hospital_id") int hospital_id,
            @Param("service_id") int service_id);

    @Query(value = "SELECT COUNT(1) FROM lab_product_stock WHERE hospital_id=:hospital_id AND lab_id=:lab_id AND service_id=:service_id AND is_active=1 AND (:id=0 OR id<>:id)",
            nativeQuery = true)
    int countDuplicateStock(
            @Param("hospital_id") int hospital_id,
            @Param("lab_id") int lab_id,
            @Param("service_id") int service_id,
            @Param("id") int id);

    @Query(value = "SELECT lps.id, " +
            "lps.hospital_id, " +
            "lps.lab_id, " +
            "lm.lab_name, " +
            "lps.service_id, " +
            "lot.order_type_name, " +
            "lps.category, " +
            "lps.storage_location, " +
            "lps.product_name, " +
            "lps.unit, " +
            "lps.available_quantity, " +
            "lps.used_quantity, " +
            "lps.minimum_quantity, " +
            "CASE WHEN lps.available_quantity <= lps.minimum_quantity THEN 1 ELSE 0 END AS is_low_stock, " +
            "lps.notes " +
            "FROM lab_product_stock lps " +
            "LEFT JOIN lab_master lm ON lm.id = lps.lab_id " +
            "LEFT JOIN lab_order_types lot ON lot.id = lps.service_id " +
            "WHERE lps.hospital_id=:hospital_id " +
            "AND lps.is_active=1 " +
            "AND (:lab_id IS NULL OR :lab_id=0 OR lps.lab_id=:lab_id) " +
            "ORDER BY lm.lab_name, lot.order_type_name",
            nativeQuery = true)
    List<Map<String, Object>> getLabStocks(
            @Param("hospital_id") int hospital_id,
            @Param("lab_id") Integer lab_id
            );

    @Query(value = "SELECT COUNT(1) FROM lab_product_stock WHERE hospital_id=:hospital_id AND lab_id=:lab_id AND service_id=:service_id AND is_active=1",
            nativeQuery = true)
    int countActiveStock(
            @Param("hospital_id") int hospital_id,
            @Param("lab_id") int lab_id,
            @Param("service_id") int service_id);

    @Query(value = "SELECT COUNT(1) FROM lab_product_stock WHERE hospital_id=:hospital_id AND lab_id=:lab_id AND service_id=:service_id AND available_quantity>=:quantity AND is_active=1",
            nativeQuery = true)
    int countSufficientStock(
            @Param("hospital_id") int hospital_id,
            @Param("lab_id") int lab_id,
            @Param("service_id") int service_id,
            @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query(value = "UPDATE lab_product_stock " +
            "SET available_quantity=available_quantity-:quantity, " +
            "used_quantity=used_quantity+:quantity, " +
            "updated_at=NOW() " +
            "WHERE hospital_id=:hospital_id " +
            "AND lab_id=:lab_id " +
            "AND service_id=:service_id " +
            "AND available_quantity>=:quantity " +
            "AND is_active=1",
            nativeQuery = true)
    int deductStockForOrder(
            @Param("hospital_id") int hospital_id,
            @Param("lab_id") int lab_id,
            @Param("service_id") int service_id,
            @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query(value = "UPDATE lab_product_stock " +
            "SET available_quantity=available_quantity+:quantity, " +
            "updated_at=NOW() " +
            "WHERE id=:id AND hospital_id=:hospital_id AND is_active=1",
            nativeQuery = true)
    int stockIn(
            @Param("id") int id,
            @Param("hospital_id") int hospital_id,
            @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query(value = "UPDATE lab_product_stock " +
            "SET available_quantity=available_quantity-:quantity, " +
            "used_quantity=used_quantity+:quantity, " +
            "updated_at=NOW() " +
            "WHERE id=:id " +
            "AND hospital_id=:hospital_id " +
            "AND available_quantity>=:quantity " +
            "AND is_active=1",
            nativeQuery = true)
    int stockOut(
            @Param("id") int id,
            @Param("hospital_id") int hospital_id,
            @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query(value = "UPDATE lab_product_stock SET is_active=0, updated_at=NOW() WHERE id=:id",
            nativeQuery = true)
    int deactivateStock(@Param("id") int id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE lab_product_stock " +
            "SET available_quantity=GREATEST(available_quantity + :quantity, 0), " +
            "updated_at=NOW() " +
            "WHERE id=:id AND is_active=1",
            nativeQuery = true)
    int adjustAvailableStock(
            @Param("id") int id,
            @Param("quantity") int quantity);
}
