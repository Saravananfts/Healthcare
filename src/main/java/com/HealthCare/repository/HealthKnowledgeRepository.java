package com.HealthCare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.HealthKnowledgeBase;

public interface HealthKnowledgeRepository extends JpaRepository<HealthKnowledgeBase, Integer> {

	 List<HealthKnowledgeBase> findByIsactive(boolean isactive);
	 
	 @Query(value = "SELECT h.keywords FROM health_knowledge_base h",nativeQuery = true)
	 List<String> getAllKeywords();
	 
}
