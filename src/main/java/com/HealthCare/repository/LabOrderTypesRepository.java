package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.LabOrderTypes;

public interface LabOrderTypesRepository extends JpaRepository<LabOrderTypes, Integer>{
	
	@Query(value = "select id,order_type_code from lab_order_types where active_flag=true",nativeQuery = true)
	List<Map<String, Object>> getLabOrderTypes();
	
}
