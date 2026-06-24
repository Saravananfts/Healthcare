package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HealthCare.model.AgentSessions;
import java.util.List;
import java.util.Optional;


public interface AgentSessionsRepository extends JpaRepository<AgentSessions, Integer>{
	
	Optional<AgentSessions> findByHospitalIdAndUserId(Integer hospitalId, Integer userId);
	
}
 