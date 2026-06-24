package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.MasterBloodGroups;

public interface MasterBloodGroupsRepository extends JpaRepository<MasterBloodGroups, Integer>{

	@Query(value ="select id,group_name from master_blood_groups",nativeQuery = true)
	List<Map<String, Object>> getMasterBloodGroups();

	@Query(value = "select id from master_blood_groups where lower(group_name)=lower(:group_name) limit 1", nativeQuery = true)
	Integer getIdByGroupName(String group_name);
	
}
