package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.PrescriptionTemplateMedicines;

public interface PrescriptionTemplateMedicinesRepository extends JpaRepository<PrescriptionTemplateMedicines, Integer>{

	@Transactional
	@Modifying
	void deleteByTemplateId(int templateId);
	
	@Query(value = " select medicine_name as name,dosage,duration_days as duration,instructions as frequency,timing from medicine_master as mm,prescription_template_medicines as ptm where mm.id=ptm.medicine_id and ptm.template_id=:template_id",nativeQuery = true)
	List<Map<String, Object>> getMedicinesByTemplateId(int template_id);
	
	
	
}
 