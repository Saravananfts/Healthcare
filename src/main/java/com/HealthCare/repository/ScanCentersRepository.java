package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.ScanCenters;

public interface ScanCentersRepository extends JpaRepository<ScanCenters, Integer>{

//	boolean existsByHospitalIdAndCenterNameAndIsActive(int hospitalId,String centerName,boolean isActive);
	boolean existsByHospitalIdAndCenterNameAndIsActive(
	        int hospitalId,
	        String centerName,
	        boolean isActive
	);
	ScanCenters findByIdAndIsActive(int id, boolean isActive);
	
	@Query(value = "SELECT MIN(t.is_active) FROM ( " +
	        "SELECT CASE WHEN sc.is_active = 1 AND sc.status = 'ACTIVE' THEN 1 ELSE 0 END AS is_active FROM scan_centers sc JOIN users u ON (LOWER(u.username) = LOWER(sc.email) OR LOWER(u.email) = LOWER(sc.email)) WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) " +
	        "UNION ALL " +
	        "SELECT CASE WHEN sc.is_active = 1 AND sc.status = 'ACTIVE' THEN 1 ELSE 0 END AS is_active FROM radiologists r JOIN scan_centers sc ON sc.id = r.scan_center_id JOIN users u ON u.id = r.user_id WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) AND r.scan_center_id IS NOT NULL " +
	        "UNION ALL " +
	        "SELECT CASE WHEN sc.is_active = 1 AND sc.status = 'ACTIVE' THEN 1 ELSE 0 END AS is_active FROM scan_assistants sa JOIN scan_centers sc ON sc.id = sa.scan_center_id JOIN users u ON u.id = sa.user_id WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) AND sa.scan_center_id IS NOT NULL " +
	        ") t",
	        nativeQuery = true)
	Integer findScanCenterActiveFlagByUsername(@Param("username") String username);

	
//	@Query(value = "select status,id,hospital_id,center_name,contact_person,phone,email,address,rating,notes,is_active,created_at from scan_centers where hospital_id=:hospital_id and is_active=true", nativeQuery = true)
//	List<Map<String, Object>> getScanCenters(int hospital_id);
	
	@Query(value = "select status,id,hospital_id,center_name,contact_person,phone,email,address,rating,notes,is_active,created_at from scan_centers where is_active=true", nativeQuery = true)
	List<Map<String, Object>> getActiveScanCenters();
	
	/*@Query(value = "SELECT status,id,hospital_id,center_name,contact_person,phone,email,address,rating,notes,is_active,created_at " +
	        "FROM scan_centers",
	nativeQuery = true)
	List<Map<String, Object>> getScanCenters();	*/
	
	@Query(value = "SELECT status,id,hospital_id,center_name,contact_person,phone,email,address,rating,notes,is_active,created_at " +
            "FROM scan_centers " +
            "ORDER BY id DESC",
    nativeQuery = true)
List<Map<String, Object>> getScanCenters();
	
	
	
	
	
}
