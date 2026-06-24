package com.HealthCare.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.ScanAssistants;

public interface ScanAssistantsRepository extends JpaRepository<ScanAssistants, Integer>{

	@Query(value = "select concat(first_name,' ',last_name) from scan_assistants where user_id=:user_id",nativeQuery = true)
	String getProfileByUserId(long user_id);
	
	@Query(value = "select scan_center_id from scan_assistants where user_id=:user_id",nativeQuery = true)
	Integer getCenterIdByUserId(int user_id);

	@Query(value = "select user_id from scan_assistants where scan_center_id=:centerId", nativeQuery = true)
	List<Integer> getUserIdsByScanCenterId(@Param("centerId") Integer centerId);

	@Modifying
	@Transactional
	@Query(value = "update scan_assistants set isactive = 0 where scan_center_id = :id", nativeQuery = true)
	int deactiveEmployeeByScanCenterId(@Param("id") Integer id);
	
	@Modifying
	@Transactional
	@Query(value = "update scan_assistants set isactive = 1 where scan_center_id = :centerId", nativeQuery = true)
	int activeEmployeeByScanCenterId(@Param("centerId") Integer centerId);

	
}
