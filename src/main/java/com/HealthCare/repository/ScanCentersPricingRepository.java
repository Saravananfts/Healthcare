package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.ScanCentersPricing;
 
public interface ScanCentersPricingRepository extends JpaRepository<ScanCentersPricing, Integer>{
	
	ScanCentersPricing findByIdAndIsActive(int id, boolean isActive);
	
	@Query(value = "select count(1) from scan_centers_pricing where scan_center_id=:scan_center_id and report_category_id=:report_category_id and report_type_id=:report_type_id and is_active=1 limit 1", nativeQuery = true)
	int countActiveDuplicate(
			@Param("scan_center_id") int scan_center_id,
			@Param("report_category_id") int report_category_id,
			@Param("report_type_id") int report_type_id);
	
	@Query(value = "SELECT scp.id, scp.scan_center_id, sc.center_name, "
			+ "scp.report_category_id, rc.category_name, "
			+ "scp.report_type_id, rt.type_name, rt.description, "
			+ "scp.base_price, scp.gst_percent,scp.total_price,scp.estimated_time "
			+ "FROM scan_centers_pricing scp "
			+ "JOIN scan_centers sc ON sc.id = scp.scan_center_id "
			+ "JOIN report_category rc ON rc.id = scp.report_category_id "
			+ "JOIN report_types rt ON rt.id = scp.report_type_id "
			+ "WHERE scp.scan_center_id = :scan_center_id "
			+ "AND scp.is_active = 1",
			nativeQuery = true)
	List<Map<String, Object>> getScanPricing(@Param("scan_center_id") int scan_center_id);
	
	@Query(value = "SELECT mr.id AS report_id, CONCAT('ORD-', LPAD(mr.id,3,'0')) AS order_code, DATE_FORMAT(mr.ordered_date,'%b %d, %Y at %h:%i %p') AS report_datetime, sc.center_name, sc.address, sc.phone AS center_phone, sc.email AS center_email, CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name, CONCAT('PAT-', p.id) AS patient_code, p.gender, h.name AS hospital_name, CONCAT('Dr. ',COALESCE(d.first_name,''),' ',COALESCE(d.last_name,'')) AS referring_doctor, rc.category_name AS examination_type, rt.type_name AS anatomical_region, CONCAT(COALESCE(rad.first_name,''),' ',COALESCE(rad.last_name,'')) AS technician_name, mrec.symptoms AS clinical_history, mr.notes, mr.impression, CONCAT('Dr. ',COALESCE(r.first_name,''),' ',COALESCE(r.last_name,'')) AS radiologist_name, r.qualification_id, r.register_number FROM medical_reports mr JOIN patients p ON p.id = mr.patient_id LEFT JOIN hospitals h ON h.id = p.hospital_id LEFT JOIN medical_records mrec ON mrec.id = mr.mr_id LEFT JOIN doctors d ON\n"
			+ "d.id = mrec.doctor_id LEFT JOIN report_types rt ON rt.id = mr.report_type_id LEFT JOIN report_category rc ON rc.id = rt.category_id LEFT JOIN scan_centers sc ON sc.id = mr.center_id LEFT JOIN radiologists r ON r.user_id = mr.scanned_by LEFT JOIN radiologists rad ON rad.user_id = mr.scanned_by WHERE mr.id = :report_id AND mr.is_active = 1",
			nativeQuery = true)
	List<Map<String, Object>> generateReport(@Param("report_id") int report_id);
	
	@Query(value = "select "
	        + "base_price, "
	        + "gst_percent, "
	        + "total_price "
	        + "from scan_centers_pricing "
	        + "where report_type_id = :report_type_id "
	        + "and scan_center_id = :scan_center_id "
	        + "and is_active = 1 "
	        + "limit 1",
	        nativeQuery = true)
	Map<String, Object> getPricingByReportTypeAndCenter(
	        @Param("report_type_id") int reportTypeId,
	        @Param("scan_center_id") int scanCenterId
	);
	
	@Query(value =
	        "SELECT " +
	        "med.id, " +
	        "CONCAT((SELECT hostname FROM server_ips),med.file_path,med.file_name) AS file, " +
	        "CONCAT('/var/www/html/h_reports/',med.file_path,med.file_name) AS f_location, " +
	        "med.is_completed, " +
	        "med.is_created, " +
	        "med.is_paid, " +
	        "med.impression, " +
	        "med.notes, " +
	        "DATE_FORMAT(med.ordered_date,'%d-%m-%Y %H:%i:%s') AS ordered_date, " +
	        "p.id AS patient_id, " +
	        "CONCAT(COALESCE(p.first_name,''),' ',COALESCE(p.last_name,'')) AS patient_name, " +
	        "rt.type_name AS report_type_name, " +
	        "rc.category_name, " +
	        "sc.center_name, " +
	        "sc.contact_person, " +
	        "sc.phone AS center_phone, " +
	        "sc.email AS center_email, " +
	        "CASE " +
	        "   WHEN med.scanned_by IS NULL OR med.scanned_by = 0 " +
	        "   THEN '' " +
	        "   ELSE CONCAT(COALESCE(rad.first_name,''),' ',COALESCE(rad.last_name,'')) " +
	        "END AS scanned_by_name " +
	        "FROM medical_reports med " +
	        "JOIN patients p ON p.id = med.patient_id " +
	        "LEFT JOIN report_types rt ON rt.id = med.report_type_id " +
	        "LEFT JOIN report_category rc ON rc.id = rt.category_id " +
	        "LEFT JOIN scan_centers sc ON sc.id = med.center_id " +
	        "LEFT JOIN radiologists rad ON rad.id = med.scanned_by " +
	        "WHERE med.patient_id = :patient_id " +
	        "AND p.hospital_id = :hospital_id " +
	        "AND med.is_active = 1 " +
	        "ORDER BY med.id DESC",
	        nativeQuery = true)
	List<Map<String, Object>> patientScanReports(
	        @Param("patient_id") Integer patient_id,
	        @Param("hospital_id") Integer hospital_id);
}
