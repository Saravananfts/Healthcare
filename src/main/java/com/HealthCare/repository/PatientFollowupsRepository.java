package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.FStatus;
import com.HealthCare.model.PatientFollowups;

public interface PatientFollowupsRepository extends JpaRepository<PatientFollowups, Integer>{
	
	
	@Modifying
    @Transactional
	@Query(value = "update patient_followups set status = 'COMPLETED' where medical_record_id=:medical_record_id",nativeQuery = true)
	void updateFollowupCompleteStatus(int medical_record_id);
	
	@Modifying
    @Transactional
    @Query(value = "UPDATE patient_followups SET status = 'MISSED' WHERE status = 'PENDING' AND followup_date <= CURRENT_DATE",nativeQuery = true)
    int markMissedFollowups();
	
	@Query(value = "select count(id) from patient_followups where medical_record_id=:medical_record_id",nativeQuery = true)
	int isFollowupAdded(int medical_record_id);
	
	@Modifying
    @Transactional
	@Query(value = "update patient_followups set followup_date=:followup_date,status = 'PENDING' where medical_record_id=:medical_record_id",nativeQuery = true)
	void updateFollowupDate(String followup_date,int medical_record_id);
	
}
