package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.PatientAllergies;

public interface PatientAllergiesRepository extends JpaRepository<PatientAllergies, Integer>{

	@Query(value = "select allergy_on,allergy_type,reaction,severity from patient_allergies where patient_id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getPatientAllergy(int patient_id);
	
}
