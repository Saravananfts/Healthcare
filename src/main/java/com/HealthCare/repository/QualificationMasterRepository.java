package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.QualificationMaster;

public interface QualificationMasterRepository extends JpaRepository<QualificationMaster, Integer>{
	
	//@Query(value = "select id,qualification_name from qualification_master where active=true",nativeQuery = true)
	//List<Map<String,Object>> getQualificationList();
	
	@Query(value =
		    "SELECT qm.id, qm.qualification_name" +
		    " FROM qualification_master qm" +
		    " JOIN role_qualification_mapping rqm ON qm.id = rqm.qualification_id" +
		    " JOIN roles r ON r.id = rqm.role_id" +
		    " WHERE r.role = :role AND qm.active = 1 AND rqm.active = 1" +
		    " ORDER BY qm.qualification_name",
		    nativeQuery = true)
		List<Map<String, Object>> getQualificationList(@Param("role") String role);
	 
	
	
}
