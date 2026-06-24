package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.DentalToothMaster;

public interface DentalToothMasterRepository extends JpaRepository<DentalToothMaster, Long> {

	
//	@Query(value = "select concat('false') as is_complient,tooth_no,name,concat('http://192.168.1.229',image_url) as image_url from dental_teeth_master as dt,patient_tooth_chart as pt where pt.tooth_id=dt.id and pt.patient_id=:patient_id union select concat('false') as is_complient,tooth_no,name,concat('http://192.168.1.229',image_url) as image_url from dental_teeth_master as dt where dt.id not in(select tooth_id from patient_tooth_chart)",nativeQuery = true)
//	@Query(value = "SELECT 'true' COLLATE utf8mb4_general_ci AS is_complient, dt.tooth_no, dt.name, CONCAT((SELECT SUBSTRING_INDEX(hostname, '/h_reports', 1) FROM server_ips LIMIT 1), dt.image_url) COLLATE utf8mb4_general_ci AS image_url, dt.sequence_no FROM dental_teeth_master dt INNER JOIN patient_tooth_procedures pt ON pt.tooth_id = dt.id WHERE pt.patient_id = :patient_id UNION SELECT 'false' COLLATE utf8mb4_general_ci AS is_complient, dt.tooth_no, dt.name, CONCAT((SELECT SUBSTRING_INDEX(hostname, '/h_reports', 1) FROM server_ips LIMIT 1), dt.image_url) COLLATE utf8mb4_general_ci AS image_url, dt.sequence_no FROM dental_teeth_master dt WHERE dt.id NOT IN (SELECT tooth_id FROM patient_tooth_procedures WHERE patient_id = :patient_id) ORDER BY sequence_no",nativeQuery = true)
	@Query(value = "SELECT  dt.id,CASE WHEN COUNT(pt.id) > 0 THEN TRUE ELSE FALSE END AS is_compliant, COUNT(pt.id) AS total, dt.tooth_no, dt.name, CONCAT((SELECT SUBSTRING_INDEX(hostname,'/h_reports',1) FROM server_ips LIMIT 1), dt.image_url) AS image_url, dt.sequence_no FROM dental_teeth_master dt LEFT JOIN patient_tooth_procedures pt ON pt.tooth_id = dt.id AND pt.patient_id = :patient_id GROUP BY dt.id, dt.tooth_no,dt.name, dt.image_url, dt.sequence_no ORDER BY dt.sequence_no",nativeQuery = true)
	List<Map<String, Object>> getTeethWithComplaintFlag(@Param("patient_id") int patient_id);

	@Query(value = "select * from dental_teeth_master where id=:id",nativeQuery = true)
	DentalToothMaster getTeethMaster(int id); 
}
