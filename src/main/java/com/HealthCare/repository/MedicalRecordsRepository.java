package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import javax.print.DocFlavor.STRING;

import org.hibernate.type.TrueFalseType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.DTO.PatientDTO;
import com.HealthCare.DTO.PatientVisitDTO;
import com.HealthCare.model.MedicalRecords;
import com.HealthCare.model.MedicineMaster;

public interface MedicalRecordsRepository extends JpaRepository<MedicalRecords, Integer>{
	
	 
	
	//get all active patient list for appointment
//	@Query(value="select first_name,last_name,phone,symptoms,is_close from patients as p , medical_records as m where p.id=m.patient_id and is_close=false",nativeQuery = true)
	@Query(value = "select m.token as token,p.id as id,m.id as mr_id,first_name,last_name,phone,symptoms,is_close,if(is_close is true,'Recovering','Stable') as status,diagnosis,concat('') as room,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m where m.isactive=true and p.id=m.patient_id and is_close=false and p.hospital_id=:hospital_id and (:doctor_id=0 OR m.doctor_id=:doctor_id) and m.status='CONFIRMED' and m.visit_date=date(now()) order by m.token",nativeQuery = true)
	List<Map<String, Object>> getMedicalRecordsList(int hospital_id,int doctor_id);
	
	@Query(value = "select p.id as id,m.id as mr_id,p.first_name,p.last_name,p.phone,symptoms,is_close,if(is_close is true,'Recovering','Stable') as status,diagnosis,concat('') as room,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m,doctors as d where p.id=m.patient_id and is_close=false and d.id=m.doctor_id and d.user_id=:user_id",nativeQuery = true)
	List<Map<String, Object>> getMedicalRecordsListByUserId(int user_id);
	
	
	@Query(value="SELECT \n" 
			+ "    p.id AS id,\n"
			+ "    m.id AS mr_id,\n"
			+ "    p.first_name,\n"
			+ "    p.last_name,\n" 
			+ "    p.phone,\n"
			+ "    m.symptoms,\n"
			+ "    m.is_close,\n"
			+ "    IF(m.is_close = 1, 'Recovering', 'Stable') AS status,\n"
			+ "    pr.diagnosis,\n"
			+ "    '' AS room,\n"
			+ "    'vitals: { bpm:0; temp:0; bp:0; sugar:0 }' AS vitals,\n"
			+ "    JSON_ARRAYAGG(\n"
			+ "        JSON_OBJECT(\n"
			+ "            'medicine_name', mm.medicine_name,\n"
			+ "            'dosage', pm.dosage,\n"
			+ "            'frequency_per_day', pm.frequency_per_day,\n"
			+ "            'timing', pm.timing,\n"
			+ "            'duration_days', pm.duration_days,\n"
			+ "            'instructions', pm.instructions\n"
			+ "        )\n"
			+ "    ) AS medications,\n"
			+ "    IF(m.is_close = 0, 10, 100) AS progress,\n"
			+ "    'OP' AS treatment_plan\n"
			+ "FROM patients p\n"
			+ "JOIN medical_records m ON p.id = m.patient_id\n"
			+ "JOIN prescriptions pr ON pr.mr_id = m.id\n"
			+ "LEFT JOIN prescription_medicines pm ON pm.prescription_id = pr.id\n"
			+ "LEFT JOIN medicine_master mm ON mm.id = pm.medicine_id\n"
			+ "WHERE m.is_close = 1\n"
			+ "GROUP BY p.id, m.id;",nativeQuery = true)
	List<Map<String, Object>> getMedicalClosedRecordsList();
	
	MedicineMaster save(MedicineMaster mobj);
	
	@Modifying
    @Transactional
	@Query(value = "update medical_records set is_close=true,status='COMPLETED',diagnosis=:diagnosis,prescription=:prescription,updated_at=now() where id=:id",nativeQuery = true)
	 int updateMedicalRecordsById(
	            @Param("diagnosis") String diagnosis,
	            @Param("prescription") String prescription,
	            @Param("id") int id
	    );

	@Modifying
    @Transactional
	@Query(value = "update medical_records set height_cm=:height_cm,weight_kg=:weight_kg,bp_systolic=:bp_systolic,bp_diastolic=:bp_diastolic,sugar_level=:sugar_level,sugar_type=:sugar_type,temp=:temp,pulse_rate=:pulse_rate,spo2=:spo2,respiratory_rate=:respiratory_rate,bmi=:bmi,updated_at=now() where id=:id",nativeQuery = true)
	 int updateVitalsById(
	            @Param("height_cm") double height_cm,
	            @Param("weight_kg") double weight_kg,
	            @Param("bp_systolic") int bp_systolic,
	            @Param("bp_diastolic") int bp_diastolic,
	            @Param("sugar_level") double sugar_level,
	            @Param("sugar_type") String sugar_type,
	            @Param("temp") String temp,
	            @Param("pulse_rate") int pulse_rate,
	            @Param("spo2") int spo2,
	            @Param("respiratory_rate") int respiratory_rate,
	            @Param("bmi") double bmi,
	            @Param("id") int id
	    );
	
//	@Query(value = " select d.consultation_fee,p.id as id,m.id as mr_id,concat(first_name,' ',last_name) as patient,phone,symptoms,if(is_close is true,'Recovering','Stable') as status,diagnosis,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m where p.id=m.patient_id and is_close=true and m.id not in(select mr_id from billing where is_paid=true)",nativeQuery = true)
//	@Query(value = "select is_paid as payment_status,d.consultation_fee,p.id as id,m.id as mr_id,concat(p.first_name,' ',p.last_name) as patient,p.phone,symptoms,if(is_close is true,'Recovering','Stable') as status,diagnosis,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m,doctors as d where d.id=m.doctor_id and p.id=m.patient_id and is_close=true and m.id not in(select mr_id from billing)",nativeQuery = true)
	@Query(value ="select concat('0') as payment_status,d.consultation_fee,p.id as id,m.id as mr_id,concat(p.first_name,' ',p.last_name) as patient,p.phone,symptoms,if(is_close is true,'Recovering','Stable') as status,diagnosis,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m,doctors as d where d.id=m.doctor_id and p.id=m.patient_id and is_close=true and m.id not in(select mr_id from billing where is_paid=true) union select is_paid as payment_status,b.amount as consultation_fee,p.id as id,m.id as mr_id,concat(p.first_name,' ',p.last_name) as patient,p.phone,symptoms,if(is_close is true,'Recovering','Stable') as status,diagnosis,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m,doctors as d,billing as b where d.id=m.doctor_id and p.id=m.patient_id and is_close=true and b.mr_id=m.id",nativeQuery = true)
	List<Map<String,Object>> getPendingPaymentList();
	
	@Query(value ="select concat('0') as payment_status,d.consultation_fee,p.id as id,m.id as mr_id,concat(p.first_name,' ',p.last_name) as patient,p.phone,symptoms,if(is_close is true,'Recovering','Stable') as status,diagnosis,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m,doctors as d where d.id=m.doctor_id and p.id=m.patient_id and is_close=true and m.id not in(select mr_id from billing where is_paid=true) union select is_paid as payment_status,b.amount as consultation_fee,p.id as id,m.id as mr_id,concat(p.first_name,' ',p.last_name) as patient,p.phone,symptoms,if(is_close is true,'Recovering','Stable') as status,diagnosis,if(is_close is false,concat(10),concat(100)) as progress,concat('OP') as treatment_plan from patients as p , medical_records as m,doctors as d,billing as b where d.id=m.doctor_id and p.id=m.patient_id and is_close=true and b.mr_id=m.id and d.user_id=:user_id",nativeQuery = true)
	List<Map<String,Object>> getPendingPaymentListByUserId(int user_id);
	
	@Query(value = "select * from medical_records where id=:id",nativeQuery = true)
	MedicalRecords getDoctorIdByMrid(int id);
	 
	@Modifying
    @Transactional
	@Query(value = "update medical_records set isactive=false,is_close=true,status='CANCELLED',reason=:reason,updated_at=now() where id=:id",nativeQuery = true)
	void cancelAppointment(String reason,int id);
	
	@Modifying
    @Transactional
	@Query(value = "update medical_records set status='CONFIRMED',token=:token where id=:id",nativeQuery = true)
	void updateAppointmentStatus(int token,int id);
	
	@Query(value = "select count(id) as count from medical_records where patient_id=:patient_id and is_close=false and isactive=1 and visit_date=:appointment_date",nativeQuery = true)
	Integer isAppointmentAdded(int patient_id,String appointment_date);
	
	@Query(value = "select count(id) as count from medical_records where patient_id=:patient_id and is_close=false and isactive=1 and id=:id",nativeQuery = true)
	Integer isAppointmentAddedReschedule(int patient_id,int id); 
	
	@Query(value = "SELECT COALESCE((SELECT CASE WHEN (hs.max_patients - COUNT(mr.id)) > 0 THEN 1 ELSE 0 END AS booking_allowed FROM hospital_sessions hs LEFT JOIN medical_records mr ON mr.visit_date = :appointment_date AND mr.isactive = 1 AND time(mr.appointment_time) >= :slot_start AND time(mr.appointment_time) < :slot_end LEFT JOIN patients p ON p.id = mr.patient_id AND p.hospital_id = hs.hospital_id WHERE hs.id = :session_id AND hs.hospital_id = :hospital_id AND hs.is_active = 1 AND hs.is_delete = 0 GROUP BY hs.id,hs.hospital_id,hs.max_patients),0)",nativeQuery = true)
	Integer isBooked(String appointment_date,String slot_start,String slot_end,int session_id,int hospital_id);
	
	@Query(value = "SELECT     COALESCE(MAX(mr.token), 0) AS last_token FROM medical_records mr JOIN patients p ON p.id = mr.patient_id WHERE p.hospital_id = :hospital_id AND mr.doctor_id=:doctor_id  AND mr.visit_date = date(:appointment_date)   AND mr.isactive = 1   AND time(mr.appointment_time)>=:slot_start AND time(mr.appointment_time)<=:slot_end",nativeQuery = true)
	Integer getToken(String appointment_date,String slot_start,String slot_end,int hospital_id,int doctor_id);
		
	@Query(value = "SELECT max(id) from medical_records where patient_id=:patient_id",nativeQuery = true)
	Integer getMaxMrIdByPatientId(int patient_id);
 
	@Query(value = "SELECT patient_id from medical_records where id=:id",nativeQuery = true)  
	Integer getPatientIdByMrId(int id);
	 
	@Modifying
    @Transactional
	@Query(value = "update medical_records set visit_date=date(:appointment_time),appointment_time=:appointment_time,slot_start_time=:slot_start_time,slot_end_time=:slot_end_time,token=:token,status=:status,is_close=false,isactive=true where id=:id",nativeQuery = true)
	void reschduleAppointment(String appointment_time,String slot_start_time,String slot_end_time,int token,String status,int id);
	
	@Query(value = "select mr.id as mr_id,mr.status,sm.specialization_name as specialization,symptoms,concat('Dr.',d.first_name,' ',d.last_name) as doctor_name,concat(DATE_FORMAT(mr.appointment_time, '%b %d,%Y')) as appointment_date,mr.slot_start_time as slot_start from medical_records as mr,patients as p,doctors as d,specialization_master as sm where sm.id=d.specialization_id and d.id=mr.doctor_id and mr.patient_id=p.id and appointment_time>now() and is_close=false and mr.isactive=true and p.id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getUpcomingAppointments(int patient_id);
	
	@Query(value = "select mr.id as mr_id,mr.prescription as clinical_notes,mr.diagnosis,if(mr.is_close is true,'Completed','Pending') as status,sm.specialization_name as specialization,symptoms,concat('Dr.',d.first_name,' ',d.last_name) as doctor_name,concat(DATE_FORMAT(mr.appointment_time, '%b %d,%Y')) as appointment_date,mr.slot_start_time as slot_start from medical_records as mr,patients as p,doctors as d,specialization_master as sm where sm.id=d.specialization_id and d.id=mr.doctor_id and mr.patient_id=p.id and appointment_time<now() and mr.isactive=true and p.id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getPastAppointments(int patient_id);
	
//	@Query(value = " SELECT      'Upcoming Appointment' AS section_header,     CASE          WHEN DATEDIFF(appointment_time, CURDATE()) = 0 THEN 'Today'         ELSE CONCAT(DATEDIFF(appointment_time, CURDATE()), ' days')      END AS sub_text,     CONCAT('You have an appointment with Dr. ID: ', doctor_id, ' on ', DATE_FORMAT(appointment_time, '%b %e, %Y at %l:%i %p')) AS main_message FROM medical_records WHERE patient_id = :patient_id    AND status = 'CONFIRMED'    AND appointment_time >= NOW()  UNION ALL   SELECT      'Medication Reminder' AS section_header,     'Daily' AS sub_text,     CONCAT('Take ', mm.medicine_name, ' ', IFNULL(mm.strength, ''), ' - ', pm.frequency, ' ', REPLACE(pm.timing, '_', ' ')) AS main_message FROM prescription_medicines pm JOIN medicine_master mm ON pm.medicine_id = mm.id JOIN prescriptions p ON\n"
//			+ "pm.prescription_id = p.id WHERE p.patient_id = :patient_id    AND mm.active = 1  UNION ALL   SELECT      'Pending Test' AS section_header,     'Pending' AS sub_text,     CONCAT(rt.type_name, ' - Pending completion') AS main_message FROM medical_reports mr JOIN report_types rt ON mr.report_type_id = rt.id WHERE mr.patient_id = :patient_id    AND (mr.is_uploaded = 0 or mr.is_uploaded is null)   AND mr.is_active = 1",nativeQuery = true)
//	@Query(value = "SELECT       'Upcoming Appointment' AS section_header,     CASE           WHEN DATEDIFF(mr.appointment_time, CURDATE()) = 0 THEN 'Today'         ELSE CONCAT(DATEDIFF(mr.appointment_time, CURDATE()), ' days')     END AS sub_text,     CONCAT(         'You have an appointment with Dr. ',         d.first_name, ' ', d.last_name,         ' on ',         DATE_FORMAT(mr.appointment_time, '%b %e, %Y at %l:%i %p')     ) AS main_message FROM medical_records mr JOIN doctors d ON mr.doctor_id = d.id WHERE mr.patient_id = :patient_id   AND mr.status = 'CONFIRMED'   AND mr.appointment_time >= NOW()  UNION ALL  SELECT       'Medication Reminder' AS section_header,     'Daily' AS sub_text,     CONCAT(         'Take ',         mm.medicine_name, ' ',         IFNULL(mm.strength, ''), ' - ',         pm.frequency, ' ',         REPLACE(pm.timing, '_', ' ')     ) AS main_message FROM prescription_medicines pm JOIN medicine_master mm ON pm.medicine_id = mm.id JOIN prescriptions p ON pm.prescription_id = p.id WHERE p.patient_id = :patient_id   AND mm.active = 1  UNION ALL  SELECT       'Pending Test' AS section_header,     'Pending' AS sub_text,     CONCAT(rt.type_name, ' - Pending completion') AS main_message FROM medical_reports mr JOIN report_types rt ON mr.report_type_id = rt.id WHERE mr.patient_id = :patient_id   AND (mr.is_uploaded = 0 OR mr.is_uploaded IS NULL)   AND mr.is_active = 1",nativeQuery = true)
//	@Query(value = "SELECT       'Upcoming Appointment' AS section_header,     CASE           WHEN DATEDIFF(mr.appointment_time, CURDATE()) = 0 THEN 'Today'         ELSE CONCAT(DATEDIFF(mr.appointment_time, CURDATE()), ' days')     END AS sub_text,     CONCAT(         'You have an appointment with Dr. ',         d.first_name, ' ', d.last_name,         ' on ',         DATE_FORMAT(mr.appointment_time, '%b %e, %Y at %l:%i %p')     ) AS main_message FROM medical_records mr JOIN doctors d ON mr.doctor_id = d.id WHERE mr.patient_id = ':patient_id'   AND mr.status = 'CONFIRMED'   AND mr.appointment_time >= NOW()  UNION ALL   SELECT      'Medication Reminder' AS section_header,     pm.frequency AS sub_text,     CONCAT(         'Take ',         mm.medicine_name, ' ',         pm.dosage, 'mg ',         REPLACE(pm.timing, '_', ' '),         ' (', pm.frequency, ')'     ) AS main_message FROM prescriptions p JOIN medical_records mr      ON mr.id = p.mr_id JOIN prescription_medicines pm      ON pm.prescription_id = p.id JOIN medicine_master mm      ON mm.id = pm.medicine_id WHERE p.id = (     SELECT p2.id     FROM prescriptions p2     JOIN medical_records mr2          ON mr2.id = p2.mr_id     WHERE p2.patient_id = ':patient_id'       AND mr2.is_close = 1     ORDER BY p2.prescription_date DESC, p2.id DESC     LIMIT 1 ) AND CURDATE() BETWEEN p.prescription_date                   AND DATE_ADD(p.prescription_date,                                 INTERVAL pm.duration_days-1 DAY)  UNION ALL  SELECT       'Pending Test' AS section_header,     'Pending' AS sub_text,     CONCAT(rt.type_name, ' - Pending completion') AS main_message FROM medical_reports mr JOIN report_types rt ON mr.report_type_id = rt.id WHERE mr.patient_id = ':patient_id'   AND (mr.is_uploaded = 0 OR mr.is_uploaded IS NULL)   AND mr.is_active = 1",nativeQuery = true)
	@Query(value = "SELECT      'Follow-Up Reminder' AS section_header,     CASE          WHEN DATEDIFF(pf.followup_date, CURDATE()) = 0 THEN 'Today'         ELSE CONCAT(DATEDIFF(pf.followup_date, CURDATE()), ' days')     END AS sub_text,     CONCAT(         'Follow-up visit scheduled on ',         DATE_FORMAT(pf.followup_date, '%b %e, %Y')     ) AS main_message FROM patient_followups pf WHERE pf.patient_id = :patient_id   AND pf.status = 'PENDING'   AND pf.followup_date >= CURDATE() UNION ALL SELECT       'Upcoming Appointment' AS section_header,     CASE           WHEN DATEDIFF(mr.appointment_time, CURDATE()) = 0 THEN 'Today'         ELSE CONCAT(DATEDIFF(mr.appointment_time, CURDATE()), ' days')     END AS sub_text,     CONCAT(         'You have an appointment with Dr. ',         d.first_name, ' ', d.last_name,         ' on ',         DATE_FORMAT(mr.appointment_time, '%b %e, %Y at %l:%i %p')     ) AS main_message FROM medical_records mr JOIN doctors d ON mr.doctor_id = d.id WHERE mr.patient_id = :patient_id   AND mr.status = 'CONFIRMED'   AND mr.appointment_time >= NOW() AND mr.isactive=true AND mr.is_close=false  UNION ALL   SELECT      'Medication Reminder' AS section_header,     pm.frequency AS sub_text,     CONCAT(         'Take ',         mm.medicine_name, ' ',         pm.dosage, 'mg ',         REPLACE(pm.timing, '_', ' '),         ' (', pm.frequency, ')'     ) AS main_message FROM prescriptions p JOIN medical_records mr      ON mr.id = p.mr_id JOIN prescription_medicines pm      ON pm.prescription_id = p.id JOIN medicine_master mm      ON mm.id = pm.medicine_id WHERE p.id = (     SELECT p2.id     FROM prescriptions p2     JOIN medical_records mr2          ON mr2.id = p2.mr_id     WHERE p2.patient_id =:patient_id       AND mr2.is_close = 1     ORDER BY p2.prescription_date DESC, p2.id DESC     LIMIT 1 ) AND CURDATE() BETWEEN p.prescription_date                   AND DATE_ADD(p.prescription_date,                                 INTERVAL pm.duration_days-1 DAY)  UNION ALL  SELECT       'Pending Test' AS section_header,     'Pending' AS sub_text,     CONCAT(rt.type_name, ' - Pending completion') AS main_message FROM medical_reports mr JOIN report_types rt ON mr.report_type_id = rt.id WHERE mr.patient_id = :patient_id   AND (mr.is_uploaded = 0 OR mr.is_uploaded IS NULL)   AND mr.is_active = 1",nativeQuery = true)
	List<Map<String, Object>> getReminders(int patient_id);
	
	@Query(value = " SELECT      'Medication Reminder' AS section_header,     pm.frequency AS sub_text,     CONCAT(         'Take ',         mm.medicine_name, ' ',         pm.dosage, 'mg ',         REPLACE(pm.timing, '_', ' '),         ' (', pm.frequency, ')'     ) AS main_message FROM prescriptions p JOIN medical_records mr      ON mr.id = p.mr_id JOIN prescription_medicines pm      ON pm.prescription_id = p.id JOIN medicine_master mm      ON mm.id = pm.medicine_id WHERE p.id = (     SELECT p2.id     FROM prescriptions p2     JOIN medical_records mr2          ON mr2.id = p2.mr_id     WHERE p2.patient_id = :patient_id       AND mr2.is_close = 1     ORDER BY p2.prescription_date DESC, p2.id DESC     LIMIT 1 ) AND CURDATE() BETWEEN p.prescription_date                   AND DATE_ADD(p.prescription_date,                                 INTERVAL pm.duration_days-1 DAY)",nativeQuery = true)
	List<Map<String, Object>> getMedicationReminder(int patient_id);
	
//	@Query(value = "SELECT      p.patient_id,     p.id AS prescription_id,     pm.medicine_id,     mm.medicine_name,     pm.dosage,     pm.frequency,     pm.duration_days,     p.prescription_date FROM prescriptions p JOIN medical_records mr ON mr.id = p.mr_id JOIN prescription_medicines pm ON pm.prescription_id = p.id JOIN medicine_master mm ON mm.id = pm.medicine_id WHERE mr.is_close = 1 AND p.id IN (     SELECT p2.id     FROM prescriptions p2     JOIN medical_records mr2 ON mr2.id = p2.mr_id     WHERE mr2.is_close = 1     GROUP BY p2.patient_id     ORDER BY p2.prescription_date DESC, p2.id DESC ) AND DATEDIFF(CURDATE(), p.prescription_date) >= 0 AND DATEDIFF(CURDATE(), p.prescription_date) < pm.duration_days",nativeQuery = true)
//	@Query(value = "SELECT      pns.hospital_id,     p.patient_id,     p.id AS prescription_id,     pm.medicine_id,     mm.medicine_name,     pm.dosage,     pm.frequency,     pm.duration_days,     p.prescription_date,     pns.notify_email,     pns.notify_whatsapp,     pns.notify_sms FROM prescriptions p JOIN medical_records mr      ON mr.id = p.mr_id JOIN prescription_medicines pm      ON pm.prescription_id = p.id JOIN medicine_master mm      ON mm.id = pm.medicine_id JOIN patient_notification_settings pns      ON pns.patient_id = p.patient_id WHERE      mr.is_close = 1     AND pns.reminder_type = 'MEDICATIONS'     AND pns.is_active = 1               AND p.id = (         SELECT p2.id         FROM prescriptions p2         JOIN medical_records mr2 ON mr2.id = p2.mr_id         WHERE p2.patient_id = p.patient_id         AND mr2.is_close = 1         ORDER BY p2.prescription_date DESC, p2.id DESC         LIMIT 1     )           AND DATEDIFF(CURDATE(), p.prescription_date) >= 0     AND DATEDIFF(CURDATE(), p.prescription_date) < pm.duration_days           AND (         CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value MINUTE                 )             WHEN 'HOURS' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value HOUR                 )             WHEN 'DAYS' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value DAY                 )         END     ) BETWEEN DATE_SUB(NOW(), INTERVAL 1 MINUTE) AND NOW()",nativeQuery = true)
//	@Query(value = " SELECT           pns.hospital_id,     pt.id AS patient_id,     CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,     p.id AS prescription_id,     pm.medicine_id,     mm.medicine_name,     pm.dosage,     pm.frequency,     pm.duration_days,     p.prescription_date,     pns.notify_email,     pns.notify_whatsapp,     pns.notify_sms  FROM prescriptions p  JOIN patients pt      ON pt.id = p.patient_id  JOIN medical_records mr           ON mr.id = p.mr_id   JOIN prescription_medicines pm           ON pm.prescription_id = p.id   JOIN medicine_master mm           ON mm.id = pm.medicine_id   JOIN patient_notification_settings pns           ON pns.patient_id = p.patient_id   WHERE           mr.is_close = 1     AND pns.reminder_type = 'MEDICATIONS'     AND pns.is_active = 1                    AND p.id = (         SELECT p2.id         FROM prescriptions p2         JOIN medical_records mr2              ON mr2.id = p2.mr_id         WHERE p2.patient_id = p.patient_id         AND mr2.is_close = 1         ORDER BY p2.prescription_date DESC, p2.id DESC         LIMIT 1     )                AND DATEDIFF(CURDATE(), p.prescription_date) >= 0     AND DATEDIFF(CURDATE(), p.prescription_date) < pm.duration_days                AND (         CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value MINUTE                 )             WHEN 'HOURS' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value HOUR                 )             WHEN 'DAYS' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value DAY                 )         END     ) BETWEEN DATE_SUB(NOW(), INTERVAL 1 MINUTE) AND NOW()",nativeQuery = true)
//	@Query(value = " SELECT            pns.hospital_id,     h.name AS hospital_name,      pt.id AS patient_id,     CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,      mr.doctor_id,     CONCAT(d.first_name,\n"
//			+ "' ', d.last_name) AS doctor_name,      p.id AS prescription_id,     pm.medicine_id,     mm.medicine_name,     pm.dosage,     pm.frequency,     pm.duration_days,     p.prescription_date,      pns.notify_email,     pns.notify_whatsapp,     pns.notify_sms,pt.email as email_id,pt.phone  FROM prescriptions p    JOIN patients pt           ON pt.id = p.patient_id    JOIN hospitals h     ON h.id = pt.hospital_id  JOIN medical_records mr\n"
//			+ "       ON mr.id = p.mr_id    LEFT JOIN doctors d     ON d.id = mr.doctor_id  JOIN prescription_medicines pm           ON pm.prescription_id = p.id    JOIN medicine_master mm           ON mm.id = pm.medicine_id    JOIN patient_notification_settings pns           ON pns.patient_id = p.patient_id    WHERE           mr.is_close = 1     AND pns.reminder_type = 'MEDICATIONS'     AND pns.is_active = 1\n"
//			+ "           AND p.id = (         SELECT p2.id         FROM prescriptions p2         JOIN medical_records mr2              ON mr2.id = p2.mr_id         WHERE p2.patient_id = p.patient_id         AND mr2.is_close = 1         ORDER BY p2.prescription_date DESC, p2.id DESC         LIMIT 1     )                AND DATEDIFF(CURDATE(), p.prescription_date) >= 0     AND DATEDIFF(CURDATE(), p.prescription_date) < pm.duration_days                AND (         CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value MINUTE                 )             WHEN 'HOURS' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value HOUR                 )             WHEN 'DAYS' THEN                  DATE_SUB(                     DATE_ADD(p.prescription_date, INTERVAL pm.duration_days DAY),                     INTERVAL pns.reminder_before_value DAY                 )         END     ) BETWEEN DATE_SUB(NOW(), INTERVAL 1 MINUTE) AND NOW()",nativeQuery = true)
	@Query(value = "SELECT            pns.hospital_id,     h.name AS hospital_name,      pt.id AS patient_id,     CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,      mr.doctor_id,     CONCAT(d.first_name,' ', d.last_name) AS doctor_name,      p.id AS prescription_id,     p.prescription_date,           CASE         WHEN TIME(NOW()) BETWEEN '08:00:00' AND '08:05:00' THEN 'morning'         WHEN TIME(NOW()) BETWEEN '13:00:00' AND '13:05:00' THEN 'afternoon'         WHEN TIME(NOW()) BETWEEN '17:00:00' AND '17:05:00' THEN 'evening'         WHEN TIME(NOW()) BETWEEN '20:00:00' AND '20:05:00' THEN 'night'     END AS current_slot,           CASE         WHEN TIME(NOW()) BETWEEN '08:00:00' AND '08:05:00'              THEN TIMESTAMP(CURDATE(), '08:00:00')         WHEN TIME(NOW()) BETWEEN '13:00:00' AND '13:05:00'              THEN TIMESTAMP(CURDATE(), '13:00:00')         WHEN TIME(NOW()) BETWEEN '17:00:00' AND '17:05:00'              THEN TIMESTAMP(CURDATE(), '18:00:00')         WHEN TIME(NOW()) BETWEEN '20:00:00' AND '20:05:00'              THEN TIMESTAMP(CURDATE(), '21:00:00')     END AS trigger_time,           GROUP_CONCAT(         CONCAT(mm.medicine_name, ' ', pm.dosage)         SEPARATOR ', '     ) AS slot_medicines,          pt.email AS email_id,     pt.phone,     pns.notify_email,     pns.notify_whatsapp,     pns.notify_sms       FROM prescriptions p    JOIN patients pt                ON pt.id = p.patient_id    JOIN hospitals h          ON h.id = pt.hospital_id    JOIN medical_records mr      ON mr.id = p.mr_id      LEFT JOIN doctors d          ON d.id = mr.doctor_id    JOIN prescription_medicines pm                ON pm.prescription_id = p.id    JOIN medicine_master mm                ON mm.id = pm.medicine_id    JOIN patient_notification_settings pns                ON pns.patient_id = p.patient_id    WHERE           mr.is_close = 1       AND pns.reminder_type = 'MEDICATIONS'       AND pns.is_active = 1             AND p.id = (         SELECT p2.id         FROM prescriptions p2         JOIN medical_records mr2              ON mr2.id = p2.mr_id         WHERE p2.patient_id = p.patient_id           AND mr2.is_close = 1         ORDER BY p2.prescription_date DESC, p2.id DESC         LIMIT 1     )           AND CURDATE() BETWEEN p.prescription_date                       AND DATE_ADD(p.prescription_date, INTERVAL pm.duration_days - 1 DAY)           AND (         (TIME(NOW()) BETWEEN '08:00:00' AND '08:30:00'              AND FIND_IN_SET('morning', pm.frequency) > 0)         OR         (TIME(NOW()) BETWEEN '13:00:00' AND '13:30:00'              AND FIND_IN_SET('afternoon', pm.frequency) > 0)         OR         (TIME(NOW()) BETWEEN '17:00:00' AND '17:30:00'              AND FIND_IN_SET('evening', pm.frequency) > 0)         OR         (TIME(NOW()) BETWEEN '20:00:00' AND '20:30:00'              AND FIND_IN_SET('night', pm.frequency) > 0)     )  GROUP BY      pns.hospital_id,     h.name,     pt.id,     patient_name,     mr.doctor_id,     doctor_name,     p.id,     p.prescription_date,     pt.email,     pt.phone",nativeQuery = true)
	List<Map<String, Object>> findActivePrescriptions();
	
//	@Query(value = " SELECT * FROM (           SELECT          pf.id AS reference_id,         pf.patient_id,         'FOLLOWUP' AS reminder_type,         'Follow-Up Reminder' AS section_header,          CASE              WHEN DATEDIFF(pf.followup_date, CURDATE()) = 0 THEN 'Today'             ELSE CONCAT(DATEDIFF(pf.followup_date, CURDATE()), ' days')         END AS sub_text,          CONCAT('Follow-up visit scheduled on ',                DATE_FORMAT(pf.followup_date, '%b %e, %Y')) AS main_message,          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,                   CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value MINUTE)             WHEN 'HOURS'   THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value HOUR)             WHEN 'DAYS'    THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value DAY)         END AS trigger_time      FROM patient_followups pf     JOIN patient_notification_settings pns           ON pf.patient_id = pns.patient_id          AND pns.reminder_type = 'FOLLOWUP'          AND pns.is_active = 1      WHERE pf.status = 'PENDING'     AND pf.followup_date >= NOW()        UNION ALL             SELECT          mr.id,         mr.patient_id,         'APPOINTMENT',         'Upcoming Appointment',          CASE              WHEN DATEDIFF(mr.appointment_time, CURDATE()) = 0 THEN 'Today'             ELSE CONCAT(DATEDIFF(mr.appointment_time, CURDATE()), ' days')         END,          CONCAT('You have an appointment with Dr. ',                d.first_name, ' ', d.last_name,                ' on ',                DATE_FORMAT(mr.appointment_time, '%b %e, %Y at %l:%i %p')),          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,          CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value MINUTE)             WHEN 'HOURS'   THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value HOUR)             WHEN 'DAYS'    THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value DAY)         END      FROM medical_records mr     JOIN doctors d ON mr.doctor_id = d.id     JOIN patient_notification_settings pns          ON mr.patient_id = pns.patient_id          AND pns.reminder_type = 'APPOINTMENT'          AND pns.is_active = 1      WHERE mr.status = 'CONFIRMED'     AND mr.appointment_time >= NOW()        UNION ALL             SELECT          mr.id,         mr.patient_id,         'REPORT',         'Pending Test',         'Pending',          CONCAT(rt.type_name, ' - Pending completion'),          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,          NOW() AS trigger_time      FROM medical_reports mr     JOIN report_types rt ON mr.report_type_id = rt.id     JOIN patient_notification_settings pns          ON mr.patient_id = pns.patient_id          AND pns.reminder_type = 'REPORT'          AND pns.is_active = 1      WHERE (mr.is_uploaded = 0 OR mr.is_uploaded IS NULL)     AND mr.is_active = 1  ) reminders   WHERE reminders.trigger_time  BETWEEN DATE_SUB(NOW(), INTERVAL 1 MINUTE) AND NOW()",nativeQuery = true)
//	@Query(value = "SELECT * FROM (           SELECT         pf.id AS reference_id,         pt.id AS patient_id,         CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,         pt.hospital_id,         h.name AS hospital_name,         mr.doctor_id,         CONCAT(d.first_name, ' ', d.last_name) AS doctor_name,         'FOLLOWUP' AS reminder_type,         'Follow-Up Reminder' AS section_header,          CASE              WHEN DATEDIFF(pf.followup_date, CURDATE()) = 0 THEN 'Today'             ELSE CONCAT(DATEDIFF(pf.followup_date, CURDATE()), ' days')         END AS sub_text,          CONCAT('Follow-up visit scheduled on ',                DATE_FORMAT(pf.followup_date, '%b %e, %Y')) AS main_message,          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,         pt.email as email_id,         pt.phone as phone,          CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value MINUTE)             WHEN 'HOURS'   THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value HOUR)             WHEN 'DAYS'    THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value DAY)         END AS trigger_time      FROM patient_followups pf     JOIN medical_records mr          ON mr.id = pf.medical_record_id     JOIN patients pt          ON pt.id = pf.patient_id     JOIN hospitals h         ON h.id = pt.hospital_id\n"
//			+ " LEFT JOIN doctors d         ON d.id = mr.doctor_id     JOIN patient_notification_settings pns           ON pf.patient_id = pns.patient_id         AND pns.reminder_type = 'FOLLOWUP'         AND pns.is_active = 1      WHERE pf.status = 'PENDING'       AND pf.followup_date >= NOW()       UNION ALL            SELECT           mr.id AS reference_id,         pt.id AS patient_id,         CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,         pt.hospital_id,         h.name AS hospital_name,         mr.doctor_id,         CONCAT(d.first_name, ' ', d.last_name) AS doctor_name,         'APPOINTMENT',\n"
//			+ "       'Upcoming Appointment',          CASE              WHEN DATEDIFF(mr.appointment_time, CURDATE()) = 0 THEN 'Today'             ELSE CONCAT(DATEDIFF(mr.appointment_time, CURDATE()), ' days')\n"
//			+ " END,          CONCAT('You have an appointment with Dr. ',                d.first_name, ' ', d.last_name,                ' on ',                DATE_FORMAT(mr.appointment_time, '%b %e, %Y at %l:%i %p')),          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,         pt.email as email_id,         pt.phone as phone,          CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value MINUTE)             WHEN 'HOURS'   THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value HOUR)             WHEN 'DAYS'    THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value DAY)         END      FROM medical_records mr     JOIN patients pt          ON pt.id = mr.patient_id     JOIN hospitals h\n"
//			+ "   ON h.id = pt.hospital_id     LEFT JOIN doctors d          ON d.id = mr.doctor_id     JOIN patient_notification_settings pns          ON mr.patient_id = pns.patient_id         AND pns.reminder_type = 'APPOINTMENT'         AND pns.is_active = 1      WHERE mr.status = 'CONFIRMED' AND mr.isactive=true AND mr.appointment_time >= NOW()       UNION ALL            SELECT           mr.id AS reference_id,         pt.id AS patient_id,         CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,         pt.hospital_id,         h.name AS hospital_name,         mr.doctor_id,         CONCAT(d.first_name, ' ', d.last_name) AS doctor_name,         'REPORT',         'Pending Test',         'Pending',          CONCAT(rt.type_name, ' - Pending completion'),          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,         pt.email as email_id,         pt.phone as phone,          NOW() AS trigger_time      FROM medical_reports r     JOIN medical_records mr         ON mr.id = r.mr_id     JOIN patients pt\n"
//			+ "       ON pt.id = mr.patient_id     JOIN hospitals h         ON h.id = pt.hospital_id     LEFT JOIN doctors d         ON d.id = mr.doctor_id     JOIN report_types rt          ON r.report_type_id = rt.id\n"
//			+ "    JOIN patient_notification_settings pns          ON mr.patient_id = pns.patient_id         AND pns.reminder_type = 'REPORT'         AND pns.is_active = 1      WHERE (r.is_uploaded = 0 OR r.is_uploaded IS NULL)       AND r.is_active = 1  ) reminders  WHERE reminders.trigger_time   BETWEEN DATE_SUB(NOW(), INTERVAL 1 MINUTE) AND NOW()",nativeQuery = true)
	@Query(value = "SELECT * FROM (           SELECT           pf.id AS reference_id,         pt.id AS patient_id,         CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,         pt.hospital_id,         h.name AS hospital_name,         mr.doctor_id,         CONCAT(d.first_name, ' ', d.last_name) AS doctor_name,         'FOLLOWUP' AS reminder_type,         'Follow-Up Reminder' AS section_header,          CASE              WHEN DATEDIFF(pf.followup_date, CURDATE()) = 0 THEN 'Today'             ELSE CONCAT(DATEDIFF(pf.followup_date, CURDATE()), ' days')         END AS sub_text,          CONCAT('Follow-up visit scheduled on ',                DATE_FORMAT(pf.followup_date, '%b %e, %Y')) AS main_message,          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,         pt.email as email_id,         pt.phone as phone,          CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value MINUTE)             WHEN 'HOURS'   THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value HOUR)             WHEN 'DAYS'    THEN DATE_SUB(pf.followup_date, INTERVAL pns.reminder_before_value DAY)         END AS trigger_time,DATE_FORMAT(pf.followup_date, '%b %e- %Y') as sch_date,concat('-') as sch_time      FROM patient_followups pf     JOIN medical_records mr          ON mr.id = pf.medical_record_id     JOIN patients pt          ON pt.id = pf.patient_id     JOIN hospitals h         ON h.id = pt.hospital_id LEFT JOIN doctors d         ON d.id = mr.doctor_id     JOIN patient_notification_settings pns           ON pf.patient_id = pns.patient_id         AND pns.reminder_type = 'FOLLOWUP'         AND pns.is_active = 1      WHERE pf.status = 'PENDING'       AND pf.followup_date >= NOW() UNION ALL            SELECT           mr.id AS reference_id,         pt.id AS patient_id,         CONCAT(pt.first_name, ' ', pt.last_name) AS patient_name,         pt.hospital_id,         h.name AS hospital_name,         mr.doctor_id,         CONCAT(d.first_name, ' ', d.last_name) AS doctor_name,         'APPOINTMENT',      'Upcoming Appointment',          CASE              WHEN DATEDIFF(mr.appointment_time, CURDATE()) = 0 THEN 'Today'             ELSE CONCAT(DATEDIFF(mr.appointment_time, CURDATE()), ' days') END,          CONCAT('You have an appointment with Dr. ',                d.first_name, ' ', d.last_name,                ' on ',                DATE_FORMAT(mr.appointment_time, '%b %e- %Y at %l:%i %p')),          pns.notify_email,         pns.notify_whatsapp,         pns.notify_sms,         pt.email as email_id,         pt.phone as phone,          CASE pns.reminder_before_unit             WHEN 'MINUTES' THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value MINUTE)             WHEN 'HOURS'   THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value HOUR)             WHEN 'DAYS'    THEN DATE_SUB(mr.appointment_time, INTERVAL pns.reminder_before_value DAY)         END,DATE_FORMAT(mr.appointment_time, '%b %e- %Y') as sch_date,DATE_FORMAT(mr.appointment_time, '%l:%i %p') as sch_time      FROM medical_records mr     JOIN patients pt          ON pt.id = mr.patient_id     JOIN hospitals h ON h.id = pt.hospital_id     LEFT JOIN doctors d          ON d.id = mr.doctor_id     JOIN patient_notification_settings pns          ON mr.patient_id = pns.patient_id         AND pns.reminder_type = 'APPOINTMENT'         AND pns.is_active = 1      WHERE mr.status = 'CONFIRMED' AND mr.isactive=true AND mr.appointment_time >= NOW()) reminders  WHERE reminders.trigger_time   BETWEEN DATE_SUB(NOW(), INTERVAL 1 MINUTE) AND NOW()",nativeQuery = true)
	List<Map<String, Object>> findActiveReminders();
	
	
	@Query(value = "SELECT max(id) from medical_records where is_close=true and patient_id=:patient_id and id!=:current_mr_id",nativeQuery = true)
	Integer getLastVisitMrId(int patient_id,int current_mr_id);
	
	@Query(value =
		    "WITH RECURSIVE user_scope AS ( " +
		    "  SELECT 'PATIENT' AS user_type, p.hospital_id AS hospital_id, p.id AS patient_id, NULL AS doctor_id FROM patients p WHERE p.user_id = :userId " +
		    "  UNION ALL " +
		    "  SELECT 'DOCTOR' AS user_type, d2.hospital_id AS hospital_id, NULL AS patient_id, d2.id AS doctor_id FROM doctors d2 WHERE d2.user_id = :userId " +
		    "  UNION ALL " +
		    "  SELECT 'RECEPTIONIST' AS user_type, r.hospital_id AS hospital_id, NULL AS patient_id, NULL AS doctor_id FROM receptionist r WHERE r.user_id = :userId " +
		    "  UNION ALL " +
		    "  SELECT 'TOKEN_OP' AS user_type, t.hospital_id AS hospital_id, NULL AS patient_id, NULL AS doctor_id FROM tokenist t WHERE t.user_id = :userId " +
		    "), " +

		    /* ---------- hospital-wide summary, computed once per hospital ---------- */
		    "hosp_summary AS ( " +
		    "  SELECT DISTINCT us.hospital_id AS h_id, " +
		    "  (SELECT COUNT(DISTINCT hs2.doctor_id) FROM hospital_sessions hs2 " +
		    "   WHERE hs2.hospital_id = us.hospital_id AND hs2.is_active = 1 AND hs2.is_delete = 0" +
		    "  ) AS hosp_total_doctors, " +
		    "  (SELECT COUNT(DISTINCT hs3.doctor_id) FROM hospital_sessions hs3 " +
		    "   WHERE hs3.hospital_id = us.hospital_id AND hs3.is_active = 1 AND hs3.is_delete = 0 " +
		    "   AND CURTIME() BETWEEN hs3.session_start AND hs3.session_end" +
		    "  ) AS hosp_active_doctors, " +
		    "  (SELECT COUNT(*) FROM medical_records mrw " +
		    "   JOIN doctors dw ON dw.id = mrw.doctor_id " +
		    "   WHERE dw.hospital_id = us.hospital_id AND mrw.visit_date = CURDATE() " +
		    "   AND mrw.status = 'CONFIRMED' " +
		    "   AND mrw.token > COALESCE(( " +
		    "     SELECT MAX(token) FROM medical_records mlcw " +
		    "     WHERE mlcw.doctor_id = mrw.doctor_id AND mlcw.visit_date = CURDATE() AND mlcw.status = 'COMPLETED' " +
		    "   ), 0)" +
		    "  ) AS hosp_total_waiting, " +
		    "  (SELECT COUNT(*) FROM medical_records mrt " +
		    "   JOIN doctors dt ON dt.id = mrt.doctor_id " +
		    "   WHERE dt.hospital_id = us.hospital_id AND mrt.visit_date = CURDATE()" +
		    "  ) AS hosp_tokens_issued, " +
		    "  (SELECT COUNT(*) FROM medical_records mrc " +
		    "   JOIN doctors dc ON dc.id = mrc.doctor_id " +
		    "   WHERE dc.hospital_id = us.hospital_id AND mrc.visit_date = CURDATE() " +
		    "   AND mrc.status = 'COMPLETED'" +
		    "  ) AS hosp_completed_today " +
		    "  FROM user_scope us " +
		    "), " +

		    /* ---------- TOKEN-MODE sessions ---------- */
		    "token_rows AS ( " +
		    "  SELECT " +
		    "  us.user_type, d.id AS doctor_id, " +
		    "  CONCAT('Dr. ', d.first_name, ' ', d.last_name) AS doctor_name, " +
		    "  sm.specialization_name AS doctor_specialization, " +
		    "  hs.session_name, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN 'ACTIVE' ELSE 'INACTIVE' END AS doctor_status, " +
		    "  CONCAT(TIME_FORMAT(hs.session_start, '%h:%i %p'), ' - ', TIME_FORMAT(hs.session_end, '%h:%i %p')) AS session_time, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT MAX(token) FROM medical_records m1 " +
		    "    WHERE m1.doctor_id = d.id AND m1.visit_date = CURDATE() AND m1.status = 'COMPLETED') ELSE NULL END AS last_completed_token, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT MIN(token) FROM medical_records m2 " +
		    "    WHERE m2.doctor_id = d.id AND m2.visit_date = CURDATE() AND m2.status = 'CONFIRMED' " +
		    "    AND m2.token > COALESCE((SELECT MAX(token) FROM medical_records mlc " +
		    "      WHERE mlc.doctor_id = d.id AND mlc.visit_date = CURDATE() AND mlc.status = 'COMPLETED'), 0) " +
		    "  ) ELSE NULL END AS currently_visiting_token, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT MIN(token) FROM medical_records m3 " +
		    "    WHERE m3.doctor_id = d.id AND m3.visit_date = CURDATE() " +
		    "    AND m3.status = 'CONFIRMED' " +
		    "    AND m3.token > COALESCE(( " +
		    "      SELECT MIN(token) FROM medical_records mcv " +
		    "      WHERE mcv.doctor_id = d.id AND mcv.visit_date = CURDATE() " +
		    "      AND mcv.status = 'CONFIRMED' " +
		    "      AND mcv.token > COALESCE((SELECT MAX(token) FROM medical_records mlc2 " +
		    "        WHERE mlc2.doctor_id = d.id AND mlc2.visit_date = CURDATE() AND mlc2.status = 'COMPLETED'), 0) " +
		    "    ), 0) " +
		    "  ) ELSE NULL END AS next_in_queue_token, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT COUNT(*) FROM medical_records m4 " +
		    "    WHERE m4.doctor_id = d.id AND m4.visit_date = CURDATE() " +
		    "    AND m4.status = 'CONFIRMED' " +
		    "    AND m4.token > COALESCE(( " +
		    "      SELECT MIN(token) FROM medical_records mcv2 " +
		    "      WHERE mcv2.doctor_id = d.id AND mcv2.visit_date = CURDATE() " +
		    "      AND mcv2.status = 'CONFIRMED' " +
		    "      AND mcv2.token > COALESCE((SELECT MAX(token) FROM medical_records mlc3 " +
		    "        WHERE mlc3.doctor_id = d.id AND mlc3.visit_date = CURDATE() AND mlc3.status = 'COMPLETED'), 0) " +
		    "    ), 0) " +
		    "  ) ELSE NULL END AS total_waiting, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT COUNT(*) FROM medical_records m5 " +
		    "    WHERE m5.doctor_id = d.id AND m5.visit_date = CURDATE() AND m5.status = 'CANCELLED') ELSE NULL END AS total_cancelled, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT COUNT(*) FROM medical_records m8 " +
		    "    WHERE m8.doctor_id = d.id AND m8.visit_date = CURDATE() AND m8.status = 'COMPLETED') ELSE NULL END AS total_completed, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT COUNT(*) FROM medical_records m9 " +
		    "    WHERE m9.doctor_id = d.id AND m9.visit_date = CURDATE()) ELSE NULL END AS tokens_issued, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN ROUND(( " +
		    "    (SELECT COUNT(*) FROM medical_records m8b " +
		    "     WHERE m8b.doctor_id = d.id AND m8b.visit_date = CURDATE() AND m8b.status = 'COMPLETED') " +
		    "    / NULLIF((SELECT COUNT(*) FROM medical_records m9b " +
		    "     WHERE m9b.doctor_id = d.id AND m9b.visit_date = CURDATE()), 0) " +
		    "  ) * 100, 2) ELSE NULL END AS completion_percentage, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN (SELECT COALESCE(MAX(token), 0) + 1 FROM medical_records m6 " +
		    "    WHERE m6.doctor_id = d.id AND m6.visit_date = CURDATE()) ELSE NULL END AS next_available_token, " +
		    "  CASE WHEN hs.id IS NOT NULL THEN GREATEST(hs.max_patients - COALESCE((" +
		    "    SELECT COUNT(*) FROM medical_records m7 " +
		    "    WHERE m7.doctor_id = d.id AND m7.visit_date = CURDATE() " +
		    "    AND m7.isactive = 1 AND m7.status <> 'CANCELLED' " +
		    "    AND TIME(m7.appointment_time) >= hs.session_start AND TIME(m7.appointment_time) < hs.session_end" +
		    "  ), 0), 0) ELSE NULL END AS remaining_tokens, " +
		    "  hsum.hosp_total_doctors, hsum.hosp_active_doctors, hsum.hosp_total_waiting, " +
		    "  hsum.hosp_tokens_issued, hsum.hosp_completed_today " +
		    "  FROM user_scope us " +
		    "  JOIN doctors d ON d.hospital_id = us.hospital_id AND (us.doctor_id IS NULL OR d.id = us.doctor_id) " +
		    "  LEFT JOIN specialization_master sm ON sm.id = d.specialization_id " +
		    "  LEFT JOIN medical_records mr ON mr.patient_id = us.patient_id AND mr.doctor_id = d.id AND mr.visit_date = CURDATE() " +
		    "  LEFT JOIN hospital_sessions hs ON hs.doctor_id = d.id AND hs.appointment_mode = 'TOKEN' " +
		    "    AND hs.is_active = 1 AND hs.is_delete = 0 " +
		    "    AND ( " +
		    "      (us.user_type = 'PATIENT' AND TIME(mr.appointment_time) BETWEEN hs.session_start AND hs.session_end) " +
		    "      OR (us.user_type <> 'PATIENT' AND CURTIME() BETWEEN hs.session_start AND hs.session_end) " +
		    "    ) " +
		    "  JOIN hosp_summary hsum ON hsum.h_id = us.hospital_id " +
		    "  WHERE hs.id IS NOT NULL " +
		    "), " +

		    /* ---------- TIME-MODE sessions ---------- */
		    "session_list AS ( " +
		    "  SELECT us.user_type, us.hospital_id, us.patient_id, hs.id AS session_id, hs.session_name, hs.doctor_id, " +
		    "  CONCAT('Dr. ', d.first_name, ' ', d.last_name) AS doctor_name, sm.specialization_name AS doctor_specialization, " +
		    "  hs.session_start, hs.session_end, hs.slot_duration_minutes, hs.max_patients " +
		    "  FROM user_scope us " +
		    "  JOIN hospital_sessions hs ON hs.hospital_id = us.hospital_id AND hs.appointment_mode = 'TIME' AND hs.is_active = 1 AND hs.is_delete = 0 " +
		    "  JOIN doctors d ON d.id = hs.doctor_id " +
		    "  LEFT JOIN specialization_master sm ON sm.id = d.specialization_id " +
		    "  WHERE (us.doctor_id IS NULL OR hs.doctor_id = us.doctor_id) " +
		    "), " +
		    "time_slots AS ( " +
		    "  SELECT user_type, hospital_id, patient_id, session_id, session_name, doctor_id, doctor_name, doctor_specialization, " +
		    "  session_start, session_start AS slot_start, ADDTIME(session_start, SEC_TO_TIME(slot_duration_minutes * 60)) AS slot_end, " +
		    "  session_end, slot_duration_minutes, max_patients " +
		    "  FROM session_list " +
		    "  UNION ALL " +
		    "  SELECT ts.user_type, ts.hospital_id, ts.patient_id, ts.session_id, ts.session_name, ts.doctor_id, ts.doctor_name, ts.doctor_specialization, " +
		    "  ts.session_start, ts.slot_end AS slot_start, ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)) AS slot_end, " +
		    "  ts.session_end, ts.slot_duration_minutes, ts.max_patients " +
		    "  FROM time_slots ts " +
		    "  WHERE ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)) <= ts.session_end " +
		    "), " +
		    "time_rows AS ( " +
		    "  SELECT ts.user_type, ts.doctor_id, ts.doctor_name, ts.doctor_specialization, " +
		    "  ts.session_name, " +
		    "  CASE WHEN CURTIME() >= ts.slot_start AND CURTIME() < ts.slot_end THEN 'ACTIVE' ELSE 'INACTIVE' END AS doctor_status, " +
		    "  CONCAT(TIME_FORMAT(ts.session_start, '%h:%i %p'), ' - ', TIME_FORMAT(ts.session_end, '%h:%i %p')) AS session_time, " +
		    "  (SELECT (SELECT COUNT(*) FROM medical_records mx " +
		    "   WHERE mx.doctor_id = ts.doctor_id AND mx.visit_date = CURDATE() AND mx.isactive = 1 AND mx.status <> 'CANCELLED' " +
		    "   AND TIME(mx.appointment_time) >= ts.session_start AND TIME(mx.appointment_time) < ts.session_end " +
		    "   AND (ts.user_type <> 'PATIENT' OR mx.patient_id = ts.patient_id) " +
		    "   AND (mx.appointment_time < m1.appointment_time OR (mx.appointment_time = m1.appointment_time AND mx.id <= m1.id))) FROM medical_records m1 " +
		    "   WHERE m1.doctor_id = ts.doctor_id AND m1.visit_date = CURDATE() AND m1.isactive = 1 AND m1.status = 'COMPLETED' " +
		    "   AND TIME(m1.appointment_time) >= ts.session_start AND TIME(m1.appointment_time) < ts.session_end " +
		    "   AND (ts.user_type <> 'PATIENT' OR m1.patient_id = ts.patient_id) " +
		    "   ORDER BY m1.appointment_time DESC, m1.id DESC LIMIT 1) AS last_completed_token, " +
		    "  (SELECT (SELECT COUNT(*) FROM medical_records mx " +
		    "   WHERE mx.doctor_id = ts.doctor_id AND mx.visit_date = CURDATE() AND mx.isactive = 1 AND mx.status <> 'CANCELLED' " +
		    "   AND TIME(mx.appointment_time) >= ts.session_start AND TIME(mx.appointment_time) < ts.session_end " +
		    "   AND (ts.user_type <> 'PATIENT' OR mx.patient_id = ts.patient_id) " +
		    "   AND (mx.appointment_time < m2.appointment_time OR (mx.appointment_time = m2.appointment_time AND mx.id <= m2.id))) FROM medical_records m2 " +
		    "   WHERE m2.doctor_id = ts.doctor_id AND m2.visit_date = CURDATE() AND m2.isactive = 1 AND m2.status = 'CONFIRMED' " +
		    "   AND TIME(m2.appointment_time) >= ts.session_start AND TIME(m2.appointment_time) < ts.session_end " +
		    "   AND (ts.user_type <> 'PATIENT' OR m2.patient_id = ts.patient_id) " +
		    "   ORDER BY m2.appointment_time ASC, m2.id ASC LIMIT 1) AS currently_visiting_token, " +
		    "  (SELECT (SELECT COUNT(*) FROM medical_records mx " +
		    "   WHERE mx.doctor_id = ts.doctor_id AND mx.visit_date = CURDATE() AND mx.isactive = 1 AND mx.status <> 'CANCELLED' " +
		    "   AND TIME(mx.appointment_time) >= ts.session_start AND TIME(mx.appointment_time) < ts.session_end " +
		    "   AND (ts.user_type <> 'PATIENT' OR mx.patient_id = ts.patient_id) " +
		    "   AND (mx.appointment_time < m3.appointment_time OR (mx.appointment_time = m3.appointment_time AND mx.id <= m3.id))) FROM medical_records m3 " +
		    "   WHERE m3.doctor_id = ts.doctor_id AND m3.visit_date = CURDATE() AND m3.isactive = 1 AND m3.status = 'CONFIRMED' " +
		    "   AND TIME(m3.appointment_time) >= ts.session_start AND TIME(m3.appointment_time) < ts.session_end " +
		    "   AND (ts.user_type <> 'PATIENT' OR m3.patient_id = ts.patient_id) " +
		    "   ORDER BY m3.appointment_time ASC, m3.id ASC LIMIT 1 OFFSET 1) AS next_in_queue_token, " +
		    "  GREATEST(SUM(CASE WHEN mr.status = 'CONFIRMED' THEN 1 ELSE 0 END) - 1, 0) AS total_waiting, " +
		    "  SUM(CASE WHEN mr.status = 'CANCELLED' THEN 1 ELSE 0 END) AS total_cancelled, " +
		    "  SUM(CASE WHEN mr.status = 'COMPLETED' THEN 1 ELSE 0 END) AS total_completed, " +
		    "  COUNT(mr.id) AS tokens_issued, " +
		    "  ROUND((SUM(CASE WHEN mr.status = 'COMPLETED' THEN 1 ELSE 0 END) / NULLIF(COUNT(mr.id), 0)) * 100, 2) AS completion_percentage, " +
		    "  (SELECT CONCAT(TIME_FORMAT(ta.slot_start, '%h:%i %p'), ' - ', TIME_FORMAT(ta.slot_end, '%h:%i %p')) " +
		    "   FROM time_slots ta " +
		    "   WHERE ta.session_id = ts.session_id AND ta.doctor_id = ts.doctor_id " +
		    "   AND ta.slot_start >= ts.slot_start " +
		    "   AND NOT EXISTS (SELECT 1 FROM medical_records ma " +
		    "     WHERE ma.doctor_id = ts.doctor_id AND ma.visit_date = CURDATE() AND ma.isactive = 1 AND ma.status <> 'CANCELLED' " +
		    "     AND TIME(ma.appointment_time) >= ta.slot_start AND TIME(ma.appointment_time) < ta.slot_end) " +
		    "   ORDER BY ta.slot_start ASC LIMIT 1) AS next_available_token, " +
		    "  GREATEST(ts.max_patients - COUNT(mr.id), 0) AS remaining_tokens, " +
		    "  MAX(hsum.hosp_total_doctors) AS hosp_total_doctors, " +
		    "  MAX(hsum.hosp_active_doctors) AS hosp_active_doctors, " +
		    "  MAX(hsum.hosp_total_waiting) AS hosp_total_waiting, " +
		    "  MAX(hsum.hosp_tokens_issued) AS hosp_tokens_issued, " +
		    "  MAX(hsum.hosp_completed_today) AS hosp_completed_today " +
		    "  FROM time_slots ts " +
		    "  LEFT JOIN medical_records mr ON mr.doctor_id = ts.doctor_id AND mr.visit_date = CURDATE() AND mr.isactive = 1 " +
		    "  AND TIME(mr.appointment_time) >= ts.session_start AND TIME(mr.appointment_time) < ts.session_end " +
		    "  AND (ts.user_type <> 'PATIENT' OR mr.patient_id = ts.patient_id) " +
		    "  JOIN hosp_summary hsum ON hsum.h_id = ts.hospital_id " +
		    "  WHERE CURTIME() >= ts.slot_start AND CURTIME() < ts.slot_end " +
		    "  GROUP BY ts.user_type, ts.patient_id, ts.doctor_id, ts.doctor_name, ts.doctor_specialization, ts.session_name, ts.session_start, ts.session_end, ts.slot_start, ts.slot_end, ts.max_patients " +
			    ") " +

			    /* ---------- combine both ---------- */
			    "SELECT 'TOKEN' AS appointment_type, user_type, doctor_id, doctor_name, doctor_specialization, session_name, doctor_status, session_time, last_completed_token, currently_visiting_token, next_in_queue_token, total_waiting, total_cancelled, total_completed, tokens_issued, completion_percentage, next_available_token, remaining_tokens, hosp_total_doctors, hosp_active_doctors, hosp_total_waiting, hosp_tokens_issued, hosp_completed_today FROM token_rows " +
			    "UNION ALL " +
			    "SELECT 'TIME' AS appointment_type, user_type, doctor_id, doctor_name, doctor_specialization, session_name, doctor_status, session_time, last_completed_token, currently_visiting_token, next_in_queue_token, total_waiting, total_cancelled, total_completed, tokens_issued, completion_percentage, next_available_token, remaining_tokens, hosp_total_doctors, hosp_active_doctors, hosp_total_waiting, hosp_tokens_issued, hosp_completed_today FROM time_rows",
			    nativeQuery = true
			)
		List<Map<String, Object>> getTokenDashboard(@Param("userId") Integer userId);
	
} 
