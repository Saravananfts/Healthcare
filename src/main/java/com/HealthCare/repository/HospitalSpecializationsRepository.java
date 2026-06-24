package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.HospitalSpecialization;

public interface HospitalSpecializationsRepository extends JpaRepository<HospitalSpecialization, Long> {

	@Modifying
	@Transactional
	@Query(value = "INSERT IGNORE INTO hospital_specializations (hospital_id, specialization_id, is_active) " +
			"VALUES (:hospital_id, :specialization_id, 1)", nativeQuery = true)
	void insertIgnore(@Param("hospital_id") int hospital_id, @Param("specialization_id") int specialization_id);

	@Modifying
	@Transactional
	@Query(value = "DELETE FROM hospital_specializations WHERE hospital_id = :hospital_id", nativeQuery = true)
	void deleteByHospitalId(@Param("hospital_id") int hospital_id);

	/*@Query(value = "SELECT hs.specialization_id, sm.specialization_name " +
			"FROM hospital_specializations hs " +
			"JOIN specialization_master sm ON sm.id = hs.specialization_id " +
			"WHERE hs.hospital_id = :hospital_id AND hs.is_active = 1 AND sm.active = 1 " +
			"ORDER BY sm.specialization_name", nativeQuery = true)
	List<Map<String, Object>> getSpecializationsByHospital(@Param("hospital_id") int hospital_id);*/
	
	@Query(value =
	        "SELECT DISTINCT " +
	        "       sm.id, " +
	        "       sm.specialization_name " +
	        "FROM doctors d " +
	        "JOIN specialization_master sm " +
	        "     ON sm.id = d.specialization_id " +
	        "WHERE d.hospital_id = :hospitalId " +
	        "  AND d.isactive = 1 " +
	        "  AND sm.active = 1 " +
	        "ORDER BY sm.specialization_name",
	        nativeQuery = true)
	List<Map<String,Object>> getSpecializationsByHospital(
	        @Param("hospitalId") int hospitalId);
}

