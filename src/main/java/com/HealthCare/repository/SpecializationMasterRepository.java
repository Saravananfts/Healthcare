package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.SpecializationMaster;

public interface SpecializationMasterRepository extends JpaRepository<SpecializationMaster, Integer>{
	
	//@Query(value = "select id,specialization_name from specialization_master where active=true",nativeQuery = true)
	//List<Map<String,Object>> getSpecializationList();
	
	/*@Query(value =
		    "SELECT sm.id, sm.specialization_name" +
		    " FROM specialization_master sm" +
		    " JOIN role_specialization_mapping rsm ON sm.id = rsm.specialization_id" +
		    " JOIN roles r ON r.id = rsm.role_id" +
		    " WHERE r.role = :role AND sm.active = 1 AND rsm.active = 1" +
		    " ORDER BY sm.specialization_name",
		    nativeQuery = true)
		List<Map<String, Object>> getSpecializationList(@Param("role") String role);*/
	
	@Query(value =
		    "SELECT sm.id, sm.specialization_name " +
		    "FROM specialization_qualification_mapping qsm " +
		    "JOIN specialization_master sm " +
		    "ON sm.id = qsm.specialization_id " +
		    "WHERE qsm.qualification_id = :qualificationId " +
		    "AND qsm.active = 1 " +
		    "AND sm.active = 1 " +
		    "ORDER BY sm.specialization_name",
		    nativeQuery = true)
		List<Map<String,Object>> getSpecializationList(
		        @Param("qualificationId") int qualificationId);
	
	@Query(value = "select specialization_name from specialization_master where id=:id",nativeQuery = true)
	String getSpecializationName(int id);

}
