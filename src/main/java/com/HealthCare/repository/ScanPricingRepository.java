package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.ScanPricing;

public interface ScanPricingRepository extends JpaRepository<ScanPricing, Integer>{

	ScanPricing findByIdAndIsActive(int id, boolean isActive);

	@Query(value = "select count(1) from scan_pricing where hospital_id=:hospital_id and scan_center_id=:scan_center_id and report_category_id=:report_category_id and report_type_id=:report_type_id and is_active=1 limit 1", nativeQuery = true)
	int countActiveDuplicate(
			@Param("hospital_id") int hospital_id,
			@Param("scan_center_id") int scan_center_id,
			@Param("report_category_id") int report_category_id,
			@Param("report_type_id") int report_type_id);

	@Query(value = "select margin_percent from scan_pricing where hospital_id=:hospital_id and scan_center_id=:scan_center_id and report_type_id=:report_type_id and is_active=1 order by id desc limit 1", nativeQuery = true)
	Double getMarginPercent(
			@Param("hospital_id") int hospital_id,
			@Param("scan_center_id") int scan_center_id,
			@Param("report_type_id") int report_type_id);
	
//	@Query(value = "SELECT sp.id, sp.scan_center_id, sc.center_name, "
//			+ "sp.report_category_id, rc.category_name, "
//			+ "sp.report_type_id, rt.type_name, rt.description, "
//			+ "sp.base_price, sp.margin_percent, sp.estimated_time "
//			+ "FROM scan_pricing sp "
//			+ "JOIN scan_centers sc ON sc.id = sp.scan_center_id "
//			+ "JOIN report_category rc ON rc.id = sp.report_category_id "
//			+ "JOIN report_types rt ON rt.id = sp.report_type_id "
//			+ "WHERE sp.hospital_id = :hospital_id "
//			+ "AND sp.is_active = 1",
//			nativeQuery = true)
//	List<Map<String, Object>> getScanPricing(@Param("hospital_id") int hospital_id);
	
	@Query(value = "SELECT sp.id, sp.scan_center_id, sc.center_name, "
	        + "sp.report_category_id, rc.category_name, "
	        + "sp.report_type_id, rt.type_name, rt.description, "
	        + "scp.base_price, sp.margin_percent, scp.estimated_time "
	        + "FROM scan_pricing sp "
	        + "JOIN scan_centers sc ON sc.id = sp.scan_center_id "
	        + "JOIN report_category rc ON rc.id = sp.report_category_id "
	        + "JOIN report_types rt ON rt.id = sp.report_type_id "
	        + "JOIN scan_centers_pricing scp ON scp.scan_center_id = sp.scan_center_id "
	        + "AND scp.report_category_id = sp.report_category_id "
	        + "AND scp.report_type_id = sp.report_type_id "
	        + "WHERE sp.hospital_id = :hospital_id "
	        + "AND sp.is_active = 1 "
	        + "AND scp.is_active = 1",
	        nativeQuery = true)
	List<Map<String, Object>> getScanPricing(@Param("hospital_id") int hospital_id);
	
	@Query(value = "SELECT med.is_completed,med.is_created,concat((select hostname from server_ips),med.file_path,med.file_name) as file,concat('/var/www/html/h_reports/',med.file_path,med.file_name) as f_location,med.id, CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name, p.phone AS patient_phone, CONCAT(COALESCE(d.first_name,''),' ',COALESCE(d.last_name,'')) AS doctor_name, d.phone AS doctor_phone, d.email AS doctor_email,rt.type_name AS report_type_name, rc.category_name, DATE_FORMAT(med.ordered_date,'%d-%m-%Y %H:%i:%s') AS ordered_date, sc.center_name, sc.contact_person, sc.phone AS center_phone, sc.email AS center_email, sp.margin_percent, med.base_price, COALESCE(NULLIF(med.margin_price,0), COALESCE(med.base_price,0) * COALESCE(sp.margin_percent,0) / 100) AS margin_price, med.is_paid FROM medical_reports med JOIN patients p ON p.id = med.patient_id LEFT JOIN medical_records mr ON mr.id = med.mr_id LEFT JOIN doctors d ON d.id = mr.doctor_id LEFT JOIN report_types rt ON rt.id = med.report_type_id LEFT JOIN report_category rc ON rc.id = rt.category_id LEFT JOIN scan_centers sc ON sc.id = med.center_id LEFT JOIN scan_pricing sp ON sp.scan_center_id = med.center_id AND sp.report_type_id = med.report_type_id AND sp.hospital_id = p.hospital_id WHERE p.hospital_id=:hospital_id AND med.is_active=1 ORDER BY med.id DESC", nativeQuery = true)
	List<Map<String, Object>> getMedicalReportsDetailed(@Param("hospital_id") int hospital_id);
	
	@Query(value = "SELECT      concat((select hostname from server_ips),med.file_path,med.file_name) as file,concat('/var/www/html/h_reports/',med.file_path,med.file_name) as f_location,med.is_completed,med.is_created,med.id,      CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name,   p.id as patient_id,  p.phone AS patient_phone,      CONCAT(COALESCE(d.first_name,''),' ',COALESCE(d.last_name,'')) AS doctor_name,     d.phone AS doctor_phone,     d.email AS doctor_email,      rt.type_name AS report_type_name,     rc.category_name,      DATE_FORMAT(med.ordered_date,'%d-%m-%Y %H:%i:%s') AS ordered_date,      sc.center_name,     sc.contact_person,     sc.phone AS center_phone,     sc.email AS center_email,      sp.margin_percent,      scp.base_price,     scp.gst_percent,     scp.total_price,\n"
			+ "    med.is_paid,med.impression,med.notes,      CASE          WHEN med.scanned_by IS NULL OR med.scanned_by = 0          THEN ''         ELSE CONCAT(COALESCE(rad.first_name,''),' ',COALESCE(rad.last_name,''))     END AS scanned_by_name  FROM medical_reports med  JOIN patients p      ON p.id = med.patient_id  LEFT JOIN medical_records mr      ON mr.id = med.mr_id  LEFT JOIN doctors d      ON d.id = mr.doctor_id  LEFT JOIN report_types rt      ON rt.id = med.report_type_id  LEFT JOIN report_category rc      ON rc.id = rt.category_id  LEFT JOIN scan_centers sc      ON sc.id = med.center_id  LEFT JOIN scan_pricing sp      ON sp.scan_center_id = med.center_id      AND sp.report_type_id = med.report_type_id      AND sp.hospital_id = p.hospital_id  LEFT JOIN scan_centers_pricing scp     ON scp.scan_center_id = med.center_id     AND scp.report_type_id = med.report_type_id     AND scp.report_category_id = rt.category_id     AND scp.is_active = 1  LEFT JOIN radiologists rad     ON rad.id = med.scanned_by     AND rad.scan_center_id = med.center_id  WHERE med.center_id=:center_id AND med.is_active = 1  ORDER BY med.id DESC",nativeQuery = true)
	List<Map<String, Object>> getMedicalReportsDetailedByCenterId(@Param("center_id") Integer center_id);
	
	//@Query(value = "SELECT sc.id AS center_id, sc.center_name, sc.contact_person, sc.phone, sc.email, sc.address, COUNT(mr.id) AS total_orders, SUM(CASE WHEN mr.is_uploaded = 0 THEN 1 ELSE 0 END) AS pending_orders, SUM(CASE WHEN mr.is_paid = 0 THEN COALESCE(mr.margin_price,0) ELSE 0 END) AS pending_amount, SUM(COALESCE(mr.margin_price,0)) AS total_margin_amount FROM scan_centers sc LEFT JOIN medical_reports mr ON mr.center_id = sc.id AND mr.is_active = 1 WHERE sc.hospital_id=:hospital_id AND sc.is_active=1 GROUP BY sc.id, sc.center_name, sc.contact_person, sc.phone, sc.email, sc.address, sc.rating ORDER BY total_orders DESC", nativeQuery = true)
	//List<Map<String, Object>> getScanCenterDashboard(@Param("hospital_id") int hospital_id);

	@Query(value = "SELECT " +
	        "sc.id AS center_id, " +
	        "sc.center_name, " +
	        "sc.contact_person, " +
	        "sc.phone, " +
	        "sc.email, " +
	        "sc.address, " +
	        "COUNT(mr.id) AS total_orders, " +
	        "SUM(CASE WHEN mr.is_uploaded = 0 THEN 1 ELSE 0 END) AS pending_orders, " +
	        "SUM(CASE WHEN mr.is_paid = 0 THEN COALESCE(NULLIF(mr.margin_price,0), COALESCE(mr.base_price,0) * COALESCE(spm.margin_percent,0) / 100) ELSE 0 END) AS pending_amount, " +
	        "SUM(COALESCE(NULLIF(mr.margin_price,0), COALESCE(mr.base_price,0) * COALESCE(spm.margin_percent,0) / 100)) AS total_margin_amount " +
	        "FROM scan_centers sc " +
	        "LEFT JOIN medical_reports mr ON mr.center_id = sc.id AND mr.is_active = 1 " +
	        "LEFT JOIN patients p ON p.id = mr.patient_id " +
	        "LEFT JOIN scan_pricing spm ON spm.scan_center_id = mr.center_id AND spm.report_type_id = mr.report_type_id AND spm.hospital_id = p.hospital_id AND spm.is_active = 1 " +
	        "WHERE sc.is_active = 1 " +
	        "AND (p.hospital_id IS NULL OR p.hospital_id = :hospital_id) " +
	        "AND EXISTS ( " +
	        "    SELECT 1 " +
	        "    FROM scan_pricing sp " +
	        "    WHERE sp.scan_center_id = sc.id " +
	        "    AND sp.hospital_id = :hospital_id " +
	        "    AND sp.is_active = 1 " +
	        ") " +
	        "GROUP BY sc.id, sc.center_name, sc.contact_person, sc.phone, sc.email, sc.address, sc.rating " +
	        "ORDER BY total_orders DESC",
	        nativeQuery = true)
	List<Map<String, Object>> getScanCenterDashboard(@Param("hospital_id") int hospital_id);
	
	@Query(value =
		    "SELECT COUNT(med.id) AS total_orders, " +
		    "COALESCE(SUM(med.base_price),0) AS total_base_price, " +
		    "COALESCE(SUM(COALESCE(NULLIF(med.margin_price,0), COALESCE(med.base_price,0) * COALESCE(sp.margin_percent,0) / 100)),0) AS total_margin_price, " +
		    "COALESCE(SUM(CASE WHEN med.is_paid=1 THEN COALESCE(NULLIF(med.margin_price,0), COALESCE(med.base_price,0) * COALESCE(sp.margin_percent,0) / 100) ELSE 0 END),0) AS paid_margin_price, " +
		    "COALESCE(SUM(CASE WHEN med.is_paid=0 THEN COALESCE(NULLIF(med.margin_price,0), COALESCE(med.base_price,0) * COALESCE(sp.margin_percent,0) / 100) ELSE 0 END),0) AS pending_margin_price " +
		    "FROM medical_reports med " +
		    "JOIN patients p ON p.id=med.patient_id " +
		    "LEFT JOIN scan_pricing sp ON sp.scan_center_id=med.center_id AND sp.report_type_id=med.report_type_id AND sp.hospital_id=p.hospital_id AND sp.is_active=1 " +
		    "WHERE med.is_active=1 " +
		    "AND med.center_id=:center_id",
		    nativeQuery = true)
		Map<String, Object> getScanMarginPriceSummary(@Param("center_id") int center_id);
	
	
	@Query(value =
		    "SELECT med.id AS report_id, med.patient_id, " +
		    "CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name, " +
		    "med.center_id, sc.center_name, " +
		    "'SCAN' AS source_type, " +
		    "med.report_type_id, rt.type_name AS report_type_name, rc.category_name, " +
		    "DATE_FORMAT(med.ordered_date,'%d-%m-%Y %H:%i:%s') AS ordered_date, " +
		    "COALESCE(NULLIF(med.margin_price,0), COALESCE(med.base_price,0) * COALESCE(sp.margin_percent,0) / 100) AS margin_price, med.is_paid, " +
		    "CASE WHEN med.is_paid=1 THEN 'paid' ELSE 'pending' END AS payment_status " +
		    "FROM medical_reports med " +
		    "JOIN patients p ON p.id=med.patient_id " +
		    "LEFT JOIN report_types rt ON rt.id=med.report_type_id " +
		    "LEFT JOIN report_category rc ON rc.id=rt.category_id " +
		    "LEFT JOIN scan_centers sc ON sc.id=med.center_id " +
		    "LEFT JOIN scan_pricing sp ON sp.scan_center_id=med.center_id AND sp.report_type_id=med.report_type_id AND sp.hospital_id=p.hospital_id AND sp.is_active=1 " +
		    "WHERE med.is_active=1 " +
		    "AND med.center_id=:center_id " +
		    "ORDER BY med.id DESC",
		    nativeQuery = true)
		List<Map<String, Object>> getScanMarginPriceDetails(@Param("center_id") int center_id);
		
	
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE medical_reports SET is_paid=true WHERE id=:id AND is_active=1", nativeQuery = true)
	int updateMedicalReportPaymentStatus(@Param("id") int id);
	
}
