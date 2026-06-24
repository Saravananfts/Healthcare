package com.HealthCare.repository;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.DTO.PrescriptionpdfDTO;
import com.HealthCare.model.Prescriptions;


public interface PrescriptionsRepository extends JpaRepository<Prescriptions, Integer>{

	@Query(value = "select is_close from medical_records where id=:mr_id",nativeQuery = true)
	Integer isPrecrptionClosed(int mr_id);
	
	@Modifying
    @Transactional
	@Query(value = "update prescriptions set diagnosis=:diagnosis,advice=:advice where mr_id=:mr_id",nativeQuery = true)
	 int updatePrescriptionByMRId(
	            @Param("diagnosis") String diagnosis,
	            @Param("advice") String advice,
	            @Param("mr_id") int mrId
	    );
	
	@Query(value = "select id from prescriptions where mr_id=:mr_id",nativeQuery = true)
	int getIdByMrId(int mr_id);
	
	@Query(value = "select DATE_FORMAT(m.visit_date,'%d-%m-%Y') as prescription_date,TIMESTAMPDIFF(YEAR, dob, CURDATE()) AS age,p.gender as gender,p.health_id,qm.qualification_code as qualification_code,d.email as email,m.diagnosis as diagnosis,m.id as mr_id,sm.specialization_name as specialization_name,h.name as hospital_name,concat(d.first_name,' ',d.last_name) as doctor_name,concat(p.first_name,' ',p.last_name) as patient_name,d.phone as doctor_contact,p.phone as patient_contact,m.prescription as prescription,symptoms,concat('OP') as treatment_plan from patients as p , medical_records as m,doctors as d,hospitals as h,specialization_master as sm,qualification_master as qm where sm.id=d.specialization_id and qm.id=d.qualification_id and h.id=d.hospital_id and p.id=m.patient_id and m.doctor_id=d.id and m.id=:mr_id",nativeQuery = true)
	Map<String,Object> getPrescriptionByMrId(int mr_id);
	
	@Query(value = "select DATE_FORMAT(followup_date,'%d-%m-%Y') as followup_date from patient_followups where medical_record_id=:mr_id",nativeQuery = true)
	String getFollowupDate(int mr_id);
	
	@Query(value = "select user_id from medical_records as m,doctors as d where d.id=m.doctor_id and m.id=:mr_id",nativeQuery = true)
	Integer getDoctorUserIdByMrId(int mr_id);
	
}
