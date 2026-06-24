package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.MedicalReport;

public interface MedicalReportsRepository extends JpaRepository<MedicalReport, Integer>{

	@Query(value = "select id,category_name from report_category where is_active=true",nativeQuery = true)
	List<Map<String, Object>> getReportCategory();
	
	@Query(value = "SELECT DISTINCT rc.id, rc.category_name FROM report_category rc JOIN scan_centers_pricing sp ON sp.report_category_id = rc.id WHERE sp.scan_center_id=:scan_center_id AND sp.is_active=1 AND rc.is_active=1 ORDER BY rc.category_name ASC", nativeQuery = true)
	List<Map<String, Object>> getReportCategoryByScanCenter(@Param("scan_center_id") Integer scan_center_id);
	
	@Query(value = "select id,type_name from report_types where is_active=true",nativeQuery = true)
	List<Map<String, Object>> getReportTypes();
	
	@Query(value = "select id,type_name,preparation,sample_type,description from report_types where is_active=true and category_id=:category_id",nativeQuery = true)
	List<Map<String, Object>> getReportTypesByCategory(Integer category_id);
	
//	@Query(value = "SELECT rt.id, rt.type_name, rt.preparation, rt.sample_type, rt.description FROM report_types rt JOIN scan_pricing sp ON sp.report_type_id = rt.id WHERE sp.scan_center_id=:scan_center_id AND sp.report_category_id=rt.category_id AND rt.category_id=:category_id AND rt.is_active=1 AND sp.is_active=1 ORDER BY rt.type_name ASC", nativeQuery = true)
//	List<Map<String, Object>> getReportTypesByCategory(@Param("scan_center_id") int scan_center_id, @Param("category_id") int category_id);
	
//	@Query(value = "SELECT rt.id, rt.type_name, rt.preparation, rt.sample_type, rt.description, sp.base_price,((sp.base_price * sp.margin_percent)/100) AS margin_price,sp.id as service_id FROM report_types rt JOIN scan_pricing sp ON sp.report_type_id = rt.id WHERE sp.scan_center_id=:scan_center_id AND sp.report_category_id=rt.category_id AND rt.category_id=:category_id AND rt.is_active=1 AND sp.is_active=1 ORDER BY rt.type_name ASC", nativeQuery = true)
	@Query(value = "SELECT rt.id, rt.type_name, rt.preparation, rt.sample_type, rt.description, scp.base_price, scp.gst_percent, scp.total_price, scp.estimated_time, scp.id AS service_id FROM report_types rt JOIN scan_centers_pricing scp ON scp.report_type_id = rt.id WHERE scp.scan_center_id = :scan_center_id AND scp.report_category_id = rt.category_id AND rt.category_id = :category_id AND rt.is_active = 1 AND scp.is_active = 1 ORDER BY rt.type_name ASC", nativeQuery = true)
	List<Map<String, Object>> getReportTypesByCategory(@Param("scan_center_id") Integer scan_center_id, @Param("category_id") Integer category_id);

	@Query(value = "select mrr.id as report_id,concat(DATE_FORMAT(visit_date, '%b %d,%Y'),'-',concat('Dr.',d.first_name,' ',d.last_name),'-',type_name,if(mrr.is_uploaded is true,'(Completed)','(Pending)')) as remarks,mr.id as mr_id from medical_records as mr,doctors as d,medical_reports as mrr,report_types as rt where rt.id=mrr.report_type_id and mrr.mr_id=mr.id and mr.doctor_id=d.id and (mrr.is_uploaded=false or mrr.is_uploaded is null) and mr.patient_id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getPendingMedicalReportsByPatientId(int patient_id);
	
	@Modifying
    @Transactional
	@Query(value = "update medical_reports set report_name=:report_name,file_path=:file_path,file_name=:file_name,remarks=:remarks,priority=:priority,test_number=:test_number,is_uploaded=true,uploaded_by=:user_id,uploaded_date=now(), ordered_date=now(),impression=:impression,notes=:notes,scanned_by=:scanned_by,is_created=false,is_completed=true where id=:id",nativeQuery = true)
	void updateReportStatus(String report_name,String file_path,String file_name,String remarks,int user_id, int id, String priority, String test_number,String impression,String notes,int scanned_by);
	
	@Query(value = "select count(id) from medical_reports where patient_id=:patient_id and report_type_id=:report_type_id and (is_uploaded=false or is_uploaded is null)",nativeQuery = true)
	Integer isTestOrderedAlready(int patient_id,int report_type_id);

	@Query(value = "SELECT CONCAT('LAB-', DATE_FORMAT(NOW(),'%Y%m%d'), '-', LPAD(COALESCE(MAX(id)+1,1),5,'0')) FROM medical_reports", nativeQuery = true)
	String generateTestNumber();	
	
	@Query(value = "select "
	        + "mr.id as report_id, "
	        + "mr.patient_id, "
	        + "mr.report_type_id, "
	        + "mr.center_id "
	        + "from medical_reports mr "
	        + "join scan_centers sc "
	        + "on sc.id = mr.center_id "
	        + "where mr.center_id = :scan_center_id "
	        + "and mr.is_active = 1",
	        nativeQuery = true)
	List<Map<String, Object>> getBillableReportsForCenter(
	        @Param("scan_center_id") int scanCenterId
	);
	
	@Modifying
	@Transactional
	@Query(value =
	       "UPDATE medical_reports " +
	       "SET scanned_by = :scanned_by, " +
	       "impression = :impression, " +
	       "notes = :notes, " +
	       "is_created=true, "+
	       "is_completed=true "+
	       "WHERE id = :report_id",
	       nativeQuery = true)
	void updateReport(
	        @Param("scanned_by") int scanned_by,
	        @Param("impression") String impression,
	        @Param("notes") String notes,
	        @Param("report_id") int report_id);
	

}
