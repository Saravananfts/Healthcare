package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.LabMaster;

public interface LabMasterRepository extends JpaRepository<LabMaster, Integer>{

	boolean existsByHospitalIdAndLabNameAndIsActive(int hospitalId,String labName,boolean isActive);
    
	LabMaster findByIdAndIsActive(int labId, boolean isActive);
	
	//@Query(value = "select status,id,hospital_id,lab_name,contact_person,phone,email,address,turnaround_time_days,rating,notes,is_active,created_at from lab_master where hospital_id=:hospital_id and is_active=true",nativeQuery = true)
	//List<Map<String, Object>> getLabs(int hospital_id);
	
	@Query(value = "SELECT status, id, hospital_id, lab_name, contact_person, phone, email, " +
	        "address, turnaround_time_days, rating, notes, is_active, created_at " +
	        "FROM lab_master " +
	        "WHERE hospital_id = :hospital_id " +
	        "AND status IN ('PENDING', 'ACTIVE') " +
	        "ORDER BY id DESC",
	        nativeQuery = true)
	List<Map<String, Object>> getLabs(@Param("hospital_id") int hospital_id);
	
}
