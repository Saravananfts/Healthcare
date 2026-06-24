package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.PatientNotificationSettings;

public interface PatientNotificationSettingsRepository extends JpaRepository<PatientNotificationSettings, Integer>{


	@Modifying
    @Transactional
	@Query(value = "update patient_notification_settings set reminder_type = :reminder_type,reminder_before_value=:reminder_before_value,reminder_before_unit=:reminder_before_unit,notify_email=:notify_email,notify_whatsapp=:notify_whatsapp,notify_sms=:notify_sms,is_active=:is_active,updated_at=now() where id=:id",nativeQuery = true)
	void updateNotificationSettings(String reminder_type,int reminder_before_value,String reminder_before_unit,boolean notify_email,boolean notify_whatsapp,boolean notify_sms,boolean is_active,int id); 
	
	@Query(value = "SELECT count(id) from patient_notification_settings where reminder_type=:reminder_type and patient_id=:patient_id",nativeQuery = true)
	Integer isReminderExist(String reminder_type,int patient_id);
	
	@Query(value = "SELECT id,hospital_id,patient_id,reminder_type,reminder_before_value,reminder_before_unit,notify_email,notify_whatsapp,notify_sms,is_active from patient_notification_settings where patient_id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getNotificationSettings(int patient_id);
	
}
