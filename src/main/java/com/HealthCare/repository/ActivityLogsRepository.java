package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HealthCare.model.ActivityLogs;

public interface ActivityLogsRepository extends JpaRepository<ActivityLogs,Integer>{
	
	

}
