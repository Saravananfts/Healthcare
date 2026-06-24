package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.PrescriptionMedicines;

public interface PrescriptionMedicinesRepository extends JpaRepository<PrescriptionMedicines, Integer>{

	@Query(value = "select count(id) from prescription_medicines where medicine_id=:medicine_id and prescription_id=:prescription_id",nativeQuery = true)
	Integer isAvilableByPrescriptionId(int medicine_id,int prescription_id);
	
	@Modifying
    @Transactional
	@Query(value = "update prescription_medicines set dosage=:dosage,timing=:timing,duration_days=:duration_days,frequency=:frequency where medicine_id=:medicine_id and prescription_id=:prescription_id",nativeQuery = true)
	void updateMedicineByPrescriptionId(String dosage,String timing,Integer duration_days,String frequency,int medicine_id,int prescription_id); 
	
	
	
}
 