package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.MedicineTaper;

public interface MedicineTaperRepository extends JpaRepository<MedicineTaper, Integer>{

	@Query(value = "select id,sequence_order,dosage,frequency,days,timing,prescription_medicine_id from medicine_taper where prescription_medicine_id=:prescription_medicine_id",nativeQuery = true)
	List<Map<String, Object>> getTaperByPrescriptionMedicineId(Integer prescription_medicine_id);
	
	@Query(value = "select count(id) from medicine_tapper where id=:id",nativeQuery = true)
	Integer isTaperExist(int id);
	
	@Modifying
    @Transactional
	@Query(value = "update medicine_taper set dosage=:dosage,timing=:timing,days=:days,frequency=:frequency where id=:id",nativeQuery = true)
	void updateMedicineByPrescriptionId(String dosage,String timing,Integer days,String frequency,int id);
	
	
} 
