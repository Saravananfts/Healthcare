package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.LabOrders;

public interface LabOrdersRepository extends JpaRepository<LabOrders, Integer>{

	@Query(value = "SELECT lo.id, lo.procedure_id, lo.lab_id, lm.lab_name, lm.contact_person, lm.phone AS mobile, lo.patient_id, CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name, lo.order_type_id, lot.order_type_name, CONCAT(COALESCE(d.first_name,''),' ',COALESCE(d.last_name,'')) AS doctor_name, lo.tooth_number, lo.quantity, COALESCE(pop.purchase_price,0) AS unit_price, (COALESCE(pop.purchase_price,0) * COALESCE(lo.quantity,1)) AS total_amount, lo.notes, lo.status, lo.expected_delivery_date, lo.actual_delivery_date, lo.is_paid AS sales_pending_status, COALESCE(pop.is_paid,0) AS is_paid, lo.created_at FROM lab_orders lo JOIN patients p ON p.id = lo.patient_id JOIN lab_order_types lot ON lot.id = lo.order_type_id LEFT JOIN doctors d ON d.id = lo.created_by LEFT JOIN lab_master lm ON lm.id = lo.lab_id LEFT JOIN patient_order_price pop ON pop.order_id = lo.id WHERE lo.hospital_id=:hospital_id AND lo.is_active=1 AND lot.active_flag=1 ORDER BY lo.id DESC", nativeQuery = true)
	List<Map<String, Object>> getLabOrders(@Param("hospital_id") int hospital_id);
	
//	@Query(value = "SELECT lo.id, lo.procedure_id, lo.lab_id, lm.lab_name, lm.contact_person, lm.phone AS mobile, lo.patient_id, CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name, lo.order_type_id, lot.order_type_name, CONCAT(COALESCE(d.first_name,''),' ',COALESCE(d.last_name,'')) AS doctor_name, lo.tooth_number, lo.quantity, lo.unit_price, lo.total_amount, lo.notes, lo.status, lo.expected_delivery_date, lo.actual_delivery_date, lo.is_paid, lo.created_at FROM lab_orders lo JOIN patients p ON p.id = lo.patient_id JOIN lab_order_types lot ON lot.id = lo.order_type_id LEFT JOIN doctors d ON d.id = lo.created_by LEFT JOIN lab_master lm ON lm.id = lo.lab_id WHERE lo.hospital_id=:hospital_id AND lo.is_active=1 AND lot.active_flag=1 ORDER BY lo.id DESC", nativeQuery = true)
//	List<Map<String,Object>> getLabOrders(@Param("hospital_id") int hospital_id);
	
	@Query(value = "SELECT lo.id AS lab_order_id, lo.lab_id, lm.lab_name, lot.order_type_name, lo.status, lo.is_paid, CONCAT(COALESCE(d.first_name,''),' ',COALESCE(d.last_name,'')) AS created_by, lo.tooth_number, lo.quantity, lo.unit_price, lo.total_amount, DATE_FORMAT(lo.created_at,'%d-%m-%Y %H:%i:%s') AS created_at FROM lab_orders lo LEFT JOIN lab_master lm ON lm.id = lo.lab_id LEFT JOIN lab_order_types lot ON lot.id = lo.order_type_id LEFT JOIN doctors d ON d.id = lo.created_by WHERE lo.procedure_id=:procedure_id AND lo.is_active=1 ORDER BY lo.id DESC", nativeQuery = true)
	List<Map<String, Object>> getLabOrdersByProcedureId(@Param("procedure_id") int procedure_id);
	
	@Query(value = "SELECT lo.lab_id, lm.lab_name, lm.contact_person, lm.phone, lm.email, COUNT(lo.id) AS total_orders, SUM(CASE WHEN lo.status IN ('Pending','In_progress') THEN 1 ELSE 0 END) AS pending_orders, SUM(CASE WHEN lo.is_paid = 0 THEN lo.total_amount ELSE 0 END) AS pending_amount, SUM(CASE WHEN pop.is_paid = 0 THEN COALESCE(pop.total_amount,0) ELSE 0 END) AS payable_to_lab FROM lab_orders lo JOIN lab_master lm ON lm.id = lo.lab_id LEFT JOIN patient_order_price pop ON pop.order_id = lo.id AND pop.lab_id = lo.lab_id WHERE lo.hospital_id=:hospital_id AND lo.is_active=1 GROUP BY lo.lab_id, lm.lab_name, lm.contact_person, lm.phone, lm.email ORDER BY total_orders DESC", nativeQuery = true)
	List<Map<String, Object>> getLabDashboard(@Param("hospital_id") int hospital_id);
//	@Query(value = "SELECT lo.lab_id, lm.lab_name, lm.contact_person, lm.phone, lm.email, COUNT(lo.id) AS total_orders, SUM(CASE WHEN lo.status IN ('Pending','In_progress') THEN 1 ELSE 0 END) AS pending_orders, SUM(CASE WHEN lo.is_paid = 0 THEN lo.total_amount ELSE 0 END) AS pending_amount, SUM(COALESCE(lsp.purchase_price,0) * COALESCE(lo.quantity,1)) AS payable_to_lab FROM lab_orders lo JOIN lab_master lm ON lm.id = lo.lab_id LEFT JOIN lab_service_price lsp ON lsp.lab_id = lo.lab_id AND lsp.service_id = lo.order_type_id AND lsp.hospital_id = lo.hospital_id WHERE lo.hospital_id=:hospital_id AND lo.is_active=1 GROUP BY lo.lab_id, lm.lab_name, lm.contact_person, lm.phone, lm.email ORDER BY total_orders DESC", nativeQuery = true)	
//	List<Map<String, Object>> getLabDashboard(@Param("hospital_id") int hospital_id);

	
	@Modifying
	@Transactional
	@Query(value = "UPDATE lab_orders SET expected_delivery_date=:expected_delivery_date, status=:status, updated_at=NOW() WHERE id=:id AND hospital_id=:hospital_id", nativeQuery = true)
	int updateLabOrder(
	        @Param("expected_delivery_date") String expected_delivery_date,
	        @Param("status") String status,
	        @Param("id") int id,
	        @Param("hospital_id") int hospital_id);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE lab_orders SET is_paid=true, updated_at=NOW() WHERE procedure_id=:procedure_id AND hospital_id=:hospital_id AND patient_id=:patient_id", nativeQuery = true)
	int updateLabOrderPayment(
	        @Param("procedure_id") int procedure_id,
	        @Param("hospital_id") int hospital_id,
	        @Param("patient_id") int patient_id);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE bill_items SET is_paid=true, updated_at=NOW() WHERE procedure_id=:procedure_id", nativeQuery = true)
	int updateProcedureOrderPayment(
	        @Param("procedure_id") int procedure_id);
	
	@Query(value = "SELECT 'PROCEDURE' AS bill_type, dp.procedure_name AS item_name, 1 AS quantity, proc.total_amount AS amount, 0 AS tax, COALESCE(bi.is_paid,0) AS is_paid FROM patient_procedures proc JOIN patients p ON p.id = proc.patient_id JOIN dental_procedures dp ON dp.id = proc.procedure_id LEFT JOIN bill_items bi ON bi.procedure_id = proc.id WHERE proc.id=:procedure_id AND proc.patient_id=:patient_id AND p.hospital_id=:hospital_id UNION ALL SELECT 'LAB_ORDER' AS bill_type, CONCAT(lot.order_type_name,' - Tooth ',lo.tooth_number) AS item_name, lo.quantity, lo.total_amount AS amount, 0 AS tax, lo.is_paid FROM lab_orders lo LEFT JOIN lab_order_types lot ON lot.id = lo.order_type_id WHERE lo.procedure_id=:procedure_id AND lo.patient_id=:patient_id AND lo.hospital_id=:hospital_id AND lo.is_active=1", nativeQuery = true)
	List<Map<String, Object>> getProcedureBillItems(@Param("procedure_id") int procedure_id, @Param("hospital_id") int hospital_id, @Param("patient_id") int patient_id);

	@Query(value = "SELECT b.billing_no, DATE_FORMAT(b.billing_date,'%d-%m-%Y') AS billing_date, CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name, p.phone AS patient_phone, CONCAT(COALESCE(d.first_name,''),' ',COALESCE(d.last_name,'')) AS doctor_name, d.phone AS doctor_phone, d.email AS doctor_email, h.name AS clinic_name, h.address AS clinic_address, DATE_FORMAT(proc.planned_date,'%d-%m-%Y %H:%i:%s') AS planned_date, b.payment_mode, 1 AS is_paid FROM patient_procedures proc JOIN patients p ON p.id = proc.patient_id LEFT JOIN doctors d ON d.id = proc.doctor_id LEFT JOIN hospitals h ON h.id = p.hospital_id LEFT JOIN bill_items bi ON bi.procedure_id = proc.id LEFT JOIN billing b ON b.id = bi.billing_id WHERE proc.id=:procedure_id AND proc.patient_id=:patient_id AND p.hospital_id=:hospital_id LIMIT 1", nativeQuery = true)
	Map<String, Object> getProcedureBillHeader(@Param("procedure_id") int procedure_id, @Param("hospital_id") int hospital_id, @Param("patient_id") int patient_id);

	
}
