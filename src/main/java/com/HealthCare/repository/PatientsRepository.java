package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.DTO.MedicalRecordsDTO;
import com.HealthCare.DTO.PatientDTO;
import com.HealthCare.model.MedicalRecords;
import com.HealthCare.model.Patients;

public interface PatientsRepository extends JpaRepository<Patients, Integer>{
	
	Boolean existsByEmail(String email);
	
	Boolean existsByPhone(String phone);
	
	Boolean existsByFisrtName(String first_name);
	
	Boolean existsByLastName(String last_name); 
	
	Boolean existsByEmailAndId(String email,Integer id);
	
	List<Patients> findByHospitalId(Integer hospitalId);
		
	@Query(value = "select hospital_id from patients where id=:id",nativeQuery = true)
	Integer getHospitalId(int id);
	
	@Query(value = "select health_id from patients where id=:id",nativeQuery = true)
	String getHealthId(int id);
	
	@Query(value = "SELECT count(id) from patients where health_id=:health_id",nativeQuery = true)
	Integer isHealthIdExist(String health_id);
	
	@Query(value = "SELECT ispassword_set from patients where health_id=:health_id",nativeQuery = true)
	Integer isPasswordSet(String health_id);
	
	@Query(value ="select concat('DR.',d.first_name,' ',d.last_name) as consulted_by,concat(p.first_name,' ',p.last_name) as patient_name,TIMESTAMPDIFF(YEAR, p.dob, CURDATE()) as age,p.gender as gender,p.phone,symptoms,if(is_close is true,'Closed','Open') as status,m.id as mr_id,diagnosis,if(is_close is false,concat('10%'),concat('100%')) as progress,concat('OP') as treatment_plan,DATE_FORMAT(m.visit_date,'%d-%m-%Y') as visit_date from patients as p , medical_records as m,doctors as d where d.id=m.doctor_id and p.id=m.patient_id and m.visit_date>=:from_date and m.visit_date<=:to_date",nativeQuery = true)
	List<Map<String,Object>> getPatientHistoryforPDF(String from_date,String to_date);
	
//	@Query(value ="select p.id,m.id as mr_id,concat('DR.',d.first_name,' ',d.last_name) as consulted_by,concat(p.first_name,' ',p.last_name) as patient_name,p.phone,symptoms,if(is_close is true,'Closed','Open') as status,diagnosis,if(is_close is false,concat('10%'),concat('100%')) as progress,concat('OP') as treatment_plan,m.visit_date from patients as p , medical_records as m,doctors as d where d.id=m.doctor_id and p.id=m.patient_id and m.visit_date>=:from_date and m.visit_date<=:to_date and d.user_id=:user_id",nativeQuery = true)
	@Query(value = "SELECT p.id,m.id AS mr_id,CONCAT('DR.', d.first_name, ' ', d.last_name) AS consulted_by,CONCAT(p.first_name, ' ', p.last_name) AS patient_name,p.phone,m.symptoms,IF(m.is_close = TRUE, 'Closed', 'Open') AS status,m.diagnosis,IF(m.is_close = FALSE, '10%', '100%') AS progress,'OP' AS treatment_plan,m.visit_date FROM medical_records m JOIN patients p ON p.id = m.patient_id JOIN doctors d ON d.id = m.doctor_id WHERE m.visit_date >= :from_date AND m.visit_date <= :to_date AND p.hospital_id = :hospital_id AND (:doctor_id = 0 OR m.doctor_id = :doctor_id)",nativeQuery = true)
	List<Map<String,Object>> getPatientHistoryByUserId(String from_date,String to_date,int hospital_id,int doctor_id);

	@Query(value = "SELECT p.id AS patient_id, p.hospital_id, p.first_name, p.last_name, p.gender, p.phone, p.email, p.address, p.created_at, mr.id AS report_id, mr.mr_id AS medical_record_id, mr.report_type_id, rt.type_name AS report_type_name, mr.report_name, mr.file_name, mr.file_path, mr.remarks, mr.is_uploaded, mr.uploaded_date FROM patients p LEFT JOIN medical_reports mr ON mr.patient_id = p.id AND mr.is_active = 1 LEFT JOIN report_types rt ON rt.id = mr.report_type_id WHERE p.hospital_id = :hospital_id AND p.phone = :phone ORDER BY mr.uploaded_date DESC", nativeQuery = true)
	List<Map<String, Object>> getPatientDetailsByMobile(int hospital_id, String phone);
	
	@Query(value = "select id,hospital_id,first_name,last_name,gender,phone,email,address,created_at from patients where hospital_id=:hospital_id and fist_name=:name",nativeQuery = true)
	List<Map<String, Object>> getPatientDetails(int hospital_id,String name);
	
//	@Query(value ="select p.id as patient_id,mr.id as mr_id,first_name,last_name,gender,phone,email,address,visit_date,height_cm,weight_kg,bp_systolic,bp_diastolic,sugar_level,sugar_type,symptoms,diagnosis,prescription,temp as temperature from patients as p,medical_records as mr where mr.patient_id=p.id and p.id=:patient_id and mr.id=:mr_id",nativeQuery = true)
//	@Query(value = "select pulse_rate,spo2,respiratory_rate,p.id as patient_id,mr.id as mr_id,CASE WHEN mr.isactive = 0 THEN 'Cancelled' WHEN mr.is_close = 1 THEN 'Closed' ELSE 'Open' END AS status,first_name,last_name,gender,phone,email,address,visit_date,height_cm,weight_kg,bp_systolic,bp_diastolic,sugar_level,sugar_type,symptoms,diagnosis,prescription,temp as temperature from patients as p,medical_records as mr where mr.patient_id=p.id and p.id=:patient_id and mr.id=:mr_id",nativeQuery = true)
	@Query(value = "SELECT " +
		       "COALESCE(mr.pulse_rate, 0) AS pulse_rate, " +
		       "COALESCE(mr.spo2, 0) AS spo2, " +
		       "COALESCE(mr.respiratory_rate, 0) AS respiratory_rate, " +
		       "p.id AS patient_id, " +
		       "mr.id AS mr_id, " +
		       "CASE WHEN mr.isactive = 0 THEN 'Cancelled' " +
		       "     WHEN mr.is_close = 1 THEN 'Closed' " +
		       "     ELSE 'Open' END AS status, " +
		       "p.first_name, p.last_name, p.gender, p.phone, p.email, p.address,p.blood_group_id,COALESCE((select group_name from master_blood_groups where id=p.blood_group_id),'Not Mentioned') as blood_group,p.health_id,p.emergency_contact,p.alternate_contact as alt_phone,p.dob," +
		       "p.existing_medical_conditions,p.current_medications,p.past_surgeries_hospitalizations,p.family_medical_history,"+
		       "DATE_FORMAT(mr.visit_date,'%d-%m-%Y') as visit_date, " +
		       "COALESCE(mr.height_cm, 0) AS height_cm, " +
		       "COALESCE(mr.weight_kg, 0) AS weight_kg, " +
		       "COALESCE(mr.bmi, 0) AS bmi, " +
		       "COALESCE(mr.bp_systolic, 0) AS bp_systolic, " +
		       "COALESCE(mr.bp_diastolic, 0) AS bp_diastolic, " +
		       "COALESCE(mr.sugar_level, 0) AS sugar_level, " + 
		       "COALESCE(mr.sugar_type, '') AS sugar_type, " +
		       "COALESCE(mr.symptoms, '') AS symptoms, " +
		       "COALESCE(mr.diagnosis, '') AS diagnosis, " +
		       "COALESCE(mr.prescription, '') AS prescription, " +
		       "COALESCE(mr.temp, 0) AS temperature ," +
		       "COALESCE(DATE_FORMAT(pf.followup_date,'%d-%m-%Y'), '') AS followup_date, " +
               "COALESCE(pf.status, '') AS followup_status " + 
		       "FROM patients AS p " +
		       "INNER JOIN medical_records AS mr ON mr.patient_id = p.id " +
		       "LEFT JOIN patient_followups AS pf ON pf.patient_id = p.id AND pf.medical_record_id = mr.id " +
		       "WHERE p.id = :patient_id AND mr.id = :mr_id", nativeQuery = true)
	List<Map<String, Object>> getPatientDetails(int patient_id,int mr_id);
	
//	@Query(value ="select pulse_rate,spo2,respiratory_rate,concat('DR.',d.first_name,' ',d.last_name) as consulted_by,concat(p.first_name,' ',p.last_name) as patient_name,p.phone,symptoms,CASE WHEN m.isactive = 0 THEN 'Cancelled' WHEN m.is_close = 1 THEN 'Closed' ELSE 'Open' END AS status,diagnosis,m.visit_date,height_cm,weight_kg,concat(bp_systolic,'/',bp_diastolic) as bp,concat(sugar_level,'-',sugar_type) as sugar,temp as temperature,m.id as mr_id from patients as p , medical_records as m,doctors as d where d.id=m.doctor_id and p.id=m.patient_id and p.id=:patient_id",nativeQuery = true)
	@Query(value ="SELECT      COALESCE(CAST(DATE_FORMAT(pf.followup_date,'%d-%m-%Y') AS CHAR), '-') AS followup_date,COALESCE(CAST(pf.status AS CHAR), '-') AS followup_status,     pulse_rate,     spo2,     respiratory_rate,     CONCAT('DR.', d.first_name, ' ', d.last_name) AS consulted_by,     CONCAT(p.first_name, ' ', p.last_name) AS patient_name,     p.phone,     symptoms,     CASE          WHEN m.isactive = 0 THEN 'Cancelled'          WHEN m.is_close = 1 THEN 'Closed'          ELSE 'Open'      END AS status,     diagnosis,     DATE_FORMAT(m.visit_date,'%d-%m-%Y') as visit_date,     height_cm,     weight_kg,     CONCAT(bp_systolic, '/', bp_diastolic) AS bp,     CONCAT(sugar_level, '-', sugar_type) AS sugar,     temp AS temperature,     m.id AS mr_id  FROM patients AS p JOIN medical_records AS m ON p.id = m.patient_id JOIN doctors AS d ON d.id = m.doctor_id LEFT JOIN patient_followups AS pf ON pf.medical_record_id = m.id WHERE p.id =:patient_id",nativeQuery = true)
	List<Map<String, Object>> getPatientHistoryByPatientId(int patient_id);
	
//	@Query(value = "SELECT COUNT(CASE WHEN mr.is_close = 0 THEN 1 END) AS open_visits,COUNT(CASE WHEN mr.is_close = 1 THEN 1 END) AS closed_visits,COUNT(mr.id) AS total_visits,COUNT(CASE WHEN pf.followup_date BETWEEN :fromdate AND :todate THEN 1 END) AS followups FROM medical_records mr JOIN patients p ON p.id = mr.patient_id LEFT JOIN patient_followups pf ON pf.medical_record_id = mr.id WHERE p.hospital_id = :hospital_id AND (:doctor_id=0 OR mr.doctor_id = :doctor_id) AND mr.visit_date>=:fromdate AND mr.visit_date<=:todate",nativeQuery = true)
	@Query(value = "SELECT COUNT(DISTINCT CASE WHEN mr.is_close = 0 THEN mr.id END) AS open_visits,COUNT(DISTINCT CASE WHEN mr.is_close = 1 THEN mr.id END) AS closed_visits,COUNT(DISTINCT mr.id) AS total_visits,(SELECT COUNT(pf.id) FROM patient_followups pf JOIN medical_records mr2 ON mr2.id = pf.medical_record_id JOIN patients p2 ON p2.id = mr2.patient_id WHERE p2.hospital_id = :hospital_id AND (:doctor_id = 0 OR mr2.doctor_id = :doctor_id) AND pf.followup_date >= :fromdate AND pf.followup_date<= :todate) AS followups FROM medical_records mr JOIN patients p ON p.id = mr.patient_id WHERE p.hospital_id = :hospital_id AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id) AND mr.visit_date>=:fromdate AND mr.visit_date<=:todate",nativeQuery = true)
	Map<String, Object> getDashboardPatientCount(String fromdate,String todate,int hospital_id,int doctor_id);
	
	
//	@Query(value = "SELECT CASE WHEN pf.status = 'MISSED' THEN 'FOLLOWUP MISSED' WHEN pf.status = 'COMPLETED' THEN 'FOLLOWUP COMPLETED' WHEN pf.status='PENDING' THEN 'FOLLOWUP PENDING' WHEN mr.is_close = 1 THEN 'CLOSED' WHEN mr.is_close = 0 AND mr.isactive = 0 THEN 'CANCELLED' WHEN mr.is_close = 0 AND mr.isactive = 1 THEN 'OPEN' ELSE 'UNKNOWN' END AS status,p.id,mr.id AS medical_record_id,mr.visit_date,mr.is_close,CONCAT(p.first_name, ' ', p.last_name) AS patient_name,CONCAT(d.first_name, ' ', d.last_name) AS doctor_name,if(pf.followup_date is null,'-',pf.followup_date) as followup_date FROM medical_records mr JOIN patients p ON p.id = mr.patient_id LEFT JOIN doctors d ON d.id = mr.doctor_id LEFT JOIN patient_followups pf ON pf.medical_record_id = mr.id WHERE p.hospital_id = :hospital_id AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id) AND ((:type = 'OPEN_VISITS'   AND mr.is_close = 0 AND mr.visit_date BETWEEN :fromdate AND :todate) OR (:type = 'CLOSED_VISITS' AND mr.is_close = 1 AND mr.visit_date BETWEEN :fromdate AND :todate) OR (:type = 'TOTAL_VISITS'  AND mr.visit_date BETWEEN :fromdate AND :todate) OR (:type = 'FOLLOWUPS' AND pf.followup_date BETWEEN :fromdate AND :todate)) ORDER BY CASE WHEN :type = 'FOLLOWUPS' THEN pf.followup_date ELSE mr.visit_date END DESC",nativeQuery = true)
	@Query(value = "SELECT      mr.status,     d.is_prepaid,      CASE          WHEN pf.status = 'MISSED' THEN 'FOLLOWUP MISSED'         WHEN pf.status = 'COMPLETED' THEN 'FOLLOWUP COMPLETED'         WHEN pf.status = 'PENDING' THEN 'FOLLOWUP PENDING'         WHEN mr.is_close = 1 THEN 'CLOSED'         WHEN mr.is_close = 0 AND mr.isactive = 0 THEN 'CANCELLED'         WHEN mr.is_close = 0 AND mr.isactive = 1 THEN 'OPEN'         ELSE 'UNKNOWN'     END AS visit_status,      p.id,     mr.id AS medical_record_id,     DATE_FORMAT(mr.visit_date,'%d-%m-%Y') AS visit_date,     mr.is_close,      CONCAT(p.first_name, ' ', p.last_name) AS patient_name,     CONCAT(d.first_name, ' ', d.last_name) AS doctor_name,     IF(pf.followup_date IS NULL, '-', DATE_FORMAT(pf.followup_date,'%d-%m-%Y')) AS followup_date,           CASE         WHEN b.is_paid = 0 AND mr.status = 'CONFIRMED' AND d.is_prepaid = 1 THEN 'Pay'         WHEN b.is_paid = 0 AND mr.status = 'HOLD' AND d.is_prepaid = 1 THEN 'Pay'         WHEN b.is_paid = 0 AND mr.status = 'HOLD' AND d.is_prepaid = 0 THEN 'Confirm'\n"
			+ "    ELSE '-'     END AS action  FROM medical_records mr JOIN patients p      ON p.id = mr.patient_id LEFT JOIN doctors d      ON d.id = mr.doctor_id LEFT JOIN patient_followups pf      ON pf.medical_record_id = mr.id LEFT JOIN billing b      ON b.mr_id = mr.id      AND b.status = 'ACTIVE'  WHERE      p.hospital_id = :hospital_id     AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id)     AND (         (:type = 'OPEN_VISITS'   AND mr.is_close = 0 AND mr.visit_date BETWEEN :fromdate AND :todate)         OR (:type = 'CLOSED_VISITS' AND mr.is_close = 1 AND mr.visit_date BETWEEN :fromdate AND :todate)\n"
			+ "      OR (:type = 'TOTAL_VISITS'  AND mr.visit_date BETWEEN :fromdate AND :todate)         OR (:type = 'FOLLOWUPS' AND pf.followup_date BETWEEN :fromdate AND :todate)\n"
			+ ")  ORDER BY      CASE          WHEN 'OPEN_VISITS' = 'FOLLOWUPS' THEN pf.followup_date          ELSE mr.visit_date      END DESC",nativeQuery = true)
	List<Map<String, Object>> getDashboardPatientList(String fromdate,String todate,int hospital_id,int doctor_id,String type);
	
	//dashboard recent patient list
	@Query(value = "SELECT p.id as patient_id,mr.id AS mr_id,DATE_FORMAT(mr.visit_date,'%d-%m-%Y') as visit_date,CASE WHEN mr.is_close = 1 THEN 'CLOSE' WHEN mr.isactive=1 THEN 'OPEN' ELSE 'CANCELLED' END AS visit_status,CONCAT(p.first_name, ' ', p.last_name) AS patient_name,CONCAT('Dr.',d.first_name, ' ', d.last_name) AS doctor_name FROM medical_records mr JOIN patients p ON p.id = mr.patient_id LEFT JOIN doctors d ON d.id = mr.doctor_id WHERE p.hospital_id = :hospital_id AND mr.visit_date =CURDATE() AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id) ORDER BY mr.visit_date DESC",nativeQuery = true)
	List<Map<String, Object>> getDashboardRecentPatientList(int hospital_id,int doctor_id);
	
	//search key
//	@Query(value="SELECT concat(phone,'-',first_name,' ',last_name) as key_value FROM patients p WHERE p.phone LIKE %:mobile% and hospital_id=:hospital_id",nativeQuery = true)
    @Query(value = " SELECT concat(phone,'-',first_name,' ',last_name,'-',p.id) as key_value FROM patients p WHERE (p.phone LIKE CONCAT('%',:search_key,'%') or p.first_name LIKE CONCAT ('%',:search_key,'%') or p.last_name LIKE CONCAT( '%',:search_key,'%')) and hospital_id=:hospital_id",nativeQuery = true)
	List<Map<String, Object>> searchByMobile(String search_key,int hospital_id);
	
	@Query(value = "SELECT COALESCE(MAX(CAST(SUBSTRING(health_id, 8) AS UNSIGNED)),0) as max_id FROM patients WHERE health_id LIKE CONCAT(:year, '-%') and hospital_id=:hospital_id",nativeQuery = true)
	Integer findLastUHIDofYear(String year,int hospital_id);
	
	@Modifying
    @Transactional
	@Query(value = "update patients set first_name=:first_name,last_name=:last_name,gender=:gender,dob=:dob,phone=:phone,email=:email,address=:address,emergency_contact=:emergency_contact,alternate_contact=:alternate_contact,blood_group_id=:blood_group_id where id=:id",nativeQuery = true)
	 int updatePatientsById(
	            @Param("first_name") String first_name,
	            @Param("last_name") String last_name,
	            @Param("gender") String gender,
	            @Param("dob") String dob,
	            @Param("phone") String phone,
	            @Param("email") String email,
	            @Param("address") String address,
	            @Param("emergency_contact") String emergency_contact,
	            @Param("alternate_contact") String alternate_contact,
	            @Param("blood_group_id") int blood_group_id,
	            @Param("id") int id
	    );
	
	@Modifying
    @Transactional
	@Query(value = "update patients set user_id=:user_id where id=:id",nativeQuery = true)
	int updateUserIdById(long user_id,int id);
	
//	@Query(value = "SELECT CONCAT(p.first_name,' ',p.last_name) AS patient_name, mr.visit_date AS visit_date, pf.followup_date AS followup_date, pf.status AS followup_status, CONCAT(d.first_name,' ',d.last_name) AS consultated_by, mr.symptoms AS disease, mr.diagnosis AS diagnosis, mr.id AS mr_id, p.id AS patient_id FROM patient_followups pf JOIN medical_records mr ON mr.id = pf.medical_record_id JOIN patients p ON p.id = pf.patient_id JOIN doctors d ON d.id = mr.doctor_id LEFT JOIN receptionist rec ON rec.user_id = :userId LEFT JOIN hospitals h ON h.user_id = :userId WHERE pf.followup_date = :date AND ((:role = 'ROLE_DOCTOR' AND d.user_id = :userId) OR (:role = 'ROLE_RECEPTION' AND p.hospital_id = rec.hospital_id) OR (:role = 'ROLE_CLINIC' AND p.hospital_id = h.id))", nativeQuery = true)
//	List<Map<String, Object>> getFollowupByDate(@Param("userId") String date, @Param("role") Integer hospital_id, @Param("date") Integer doctor_id);



	@Query(value = "SELECT CONCAT(p.first_name,' ',p.last_name) AS patient_name, DATE_FORMAT(mr.visit_date,'%d-%m-%Y') AS visit_date, pf.followup_date AS followup_date, pf.status AS followup_status, CONCAT(d.first_name,' ',d.last_name) AS consultated_by, mr.symptoms AS disease, mr.diagnosis AS diagnosis, mr.id AS mr_id, p.id AS patient_id FROM patient_followups pf JOIN medical_records mr ON mr.id = pf.medical_record_id JOIN patients p ON p.id = pf.patient_id JOIN doctors d ON d.id = mr.doctor_id WHERE pf.followup_date = :date AND (:hospitalId IS NULL OR p.hospital_id = :hospitalId) AND (:doctorId IS NULL OR d.id = :doctorId)", nativeQuery = true)
	List<Map<String, Object>> getFollowupByDate(@Param("date") String date, @Param("hospitalId") Integer hospitalId, @Param("doctorId") Integer doctorId);

//	@Query(value = "SELECT al.activity_type AS activity_type, al.activity_message AS content, al.created_at AS happened_on, mr.file_path AS attachment, CONCAT(u.username,' (',al.role,')') AS done_by FROM activity_logs al LEFT JOIN users u ON u.id = al.performed_by LEFT JOIN medical_reports mr ON mr.mr_id = al.medical_record_id AND mr.is_active = 1 WHERE al.patient_id = :patientId AND al.medical_record_id = :mrId ORDER BY al.created_at DESC", nativeQuery = true)
//    List<Map<String, Object>> getActivityByPatientVisit(@Param("patientId") Long patientId,@Param("mrId") Long mrId);
	
//	 @Query(value = "SELECT al.activity_type AS activity_type, al.activity_message AS content, al.created_at AS happened_on, mr.file_path AS attachment, CONCAT(u.username,' (',al.role,')') AS done_by FROM activity_logs al LEFT JOIN users u ON u.id = al.performed_by LEFT JOIN medical_reports mr ON mr.mr_id = al.medical_record_id AND mr.is_active = 1 WHERE al.patient_id = :patientId AND (:mrId IS NULL OR :mrId = 0 OR al.medical_record_id = :mrId) ORDER BY al.created_at DESC", nativeQuery = true)
	@Query(value = "SELECT     al.activity_type AS activity_type,     al.activity_message AS content,    al.created_at AS happened_on,     mr.file_path AS attachment,     CONCAT(         CASE             WHEN al.role = 'DOCTOR' THEN CONCAT(d.first_name,' ',d.last_name,'-Doctor')             WHEN al.role = 'RECEPTION' THEN CONCAT(r.first_name,' ',r.last_name,'-Reception')             WHEN al.role = 'PATIENT' THEN CONCAT(p.first_name,' ',p.last_name,'-Patient')             WHEN al.role = 'HOSPITAL' THEN CONCAT(h.name,'-Clinic')             ELSE u.username         END,         ' (', al.role, ')'     ) AS done_by FROM activity_logs al LEFT JOIN users u ON u.id = al.performed_by LEFT JOIN doctors d ON d.user_id = u.id AND al.role = 'DOCTOR' LEFT JOIN patients p ON p.user_id = u.id AND al.role = 'PATIENT' LEFT JOIN receptionist r ON r.user_id = u.id AND al.role = 'RECEPTION' LEFT JOIN hospitals h ON h.user_id = u.id AND al.role = 'HOSPITAL' LEFT JOIN (     SELECT mr_id, file_path     FROM medical_reports     WHERE is_active = 1     GROUP BY mr_id ) mr ON mr.mr_id = al.medical_record_id WHERE al.patient_id = :patientId   AND (:mrId IS NULL OR :mrId = 0 OR al.medical_record_id = :mrId) ORDER BY al.id DESC",nativeQuery = true)
	List<Map<String, Object>> getActivityByPatientVisit(@Param("patientId") Long patientId,@Param("mrId") Long mrId);

	@Query(value = "select CONCAT(first_name,' ',last_name) from patients where user_id=:user_id",nativeQuery = true)
	String getProfileByUserId(long user_id);


	@Query(value = "select id from patients where user_id=:user_id",nativeQuery = true)
	Integer getPatientIdByUserId(long user_id);



	
}
