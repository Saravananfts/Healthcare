package com.HealthCare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HealthCare.model.SynonymDictionary;

public interface SynonymRepository extends JpaRepository<SynonymDictionary,Integer>{

	
	List<SynonymDictionary> findByIsActive(Boolean isActive);
	
}
