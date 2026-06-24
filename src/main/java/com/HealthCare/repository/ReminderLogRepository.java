package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.ReminderLog;

public interface ReminderLogRepository extends JpaRepository<ReminderLog, Integer> {
	
	@Query(value = "select count(id) from reminder_log where patient_id=:patient_id and slot=:slot and reminder_date=:reminder_date and reminder_mode=:reminder_mode",nativeQuery = true)
	Integer existsByPatientAndSlot(Long patient_id,String slot,String reminder_date,String reminder_mode);
	
}
