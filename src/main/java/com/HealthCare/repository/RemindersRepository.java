package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.Reminders;

public interface RemindersRepository extends JpaRepository<Reminders, Integer>{

	@Query(value = "select count(id) from reminders where patient_id=:patient_id and reminder_type=:reminder_type and reminder_mode=:reminder_mode and reminder_date=:reminder_date",nativeQuery = true)
	Integer existsByPatientAndReminderType(Long patient_id,String reminder_type,String reminder_mode,String reminder_date);
	
}
