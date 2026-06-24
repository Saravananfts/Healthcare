package com.HealthCare.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.Radiologists;

public interface RadiologistsRepository extends JpaRepository<Radiologists, Integer>{

	@Query(value = "select concat('Dr.',first_name,' ',last_name) from radiologists where user_id=:user_id",nativeQuery = true)
	String getProfileByUserId(long user_id);

	@Query(value = "select scan_center_id from radiologists where user_id=:user_id",nativeQuery = true)
	Integer getCenterIdByUserId(int user_id);

	@Query(value = "select user_id from radiologists where scan_center_id=:centerId", nativeQuery = true)
	List<Integer> getUserIdsByScanCenterId(@Param("centerId") Integer centerId);

	@Modifying
	@Transactional
	@Query(value = "update radiologists set isactive = 0 where scan_center_id =:id", nativeQuery = true)
	int deactiveEmployeeByScanCenterId(@Param("id") Integer id);
	
	@Modifying
	@Transactional
	@Query(value = "update radiologists set isactive = 1 where scan_center_id = :centerId", nativeQuery = true)
	int activeEmployeeByScanCenterId(@Param("centerId") Integer centerId);

	Radiologists findByEmail(String username);
	Radiologists findByUserId(int userId);

	
}
