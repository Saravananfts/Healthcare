package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.OrganizationType;

public interface OrganizationTypeRepository extends JpaRepository<OrganizationType, Integer>{

	@Query(value ="select id,type_code from organization_type where is_active=true",nativeQuery = true)
	List<Map<String, Object>> getOrganizationTypes();
	
} 
 