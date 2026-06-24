package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.PatientEncounter;

public interface PatientEncounterRepository extends JpaRepository<PatientEncounter, Integer>{
	
	@Query(value = "select * from patient_encounter where patient_id=:patient_id and id=:id",nativeQuery = true)
	PatientEncounter getPatientEncounter(int patient_id,int id);
	
	@Query(value = "SELECT id,CONCAT(DATE_FORMAT(encounter_date, '%d %b %Y'), ' | ', DATE_FORMAT(encounter_date, '%h:%i %p'), ' | ', chief_complaint) AS encounters FROM patient_encounter WHERE patient_id = :patient_id",nativeQuery = true)
	List<Map<String, Object>> getPatientEncounters(int patient_id);
	
	@Query(value = "select count(id) as count from patient_encounter where patient_id=:patient_id and doctor_id=:doctor_id and chief_complaint=:chief_complaint and date(encounter_date)=date(now()) and status=false",nativeQuery = true)
	Integer isEncounterOpen(int patient_id,int doctor_id,String chief_complaint);
	
	@Query(value = "SELECT pe.id AS encounter_id, pe.patient_id, pe.doctor_id, "
			+ "CONCAT('Dr. ', d.first_name, ' ', d.last_name) AS doctor_name, "
			+ "pe.encounter_date, "
			+ "CASE WHEN pe.status = 1 THEN 'CLOSED' ELSE 'ACTIVE' END AS status "
			+ "FROM patient_encounter pe "
			+ "LEFT JOIN doctors d ON d.id = pe.doctor_id "
			+ "WHERE pe.patient_id = :patient_id "
			+ "ORDER BY pe.id DESC", nativeQuery = true)
	List<Map<String, Object>> getEncounterHeadersByPatientId(@Param("patient_id") int patient_id);
	
	@Query(value = "SELECT pp.id, t.tooth_no, dp.procedure_name, pp.advice, pp.notes, DATE(pp.planned_date) AS planned_date, CASE WHEN pp.completed_date IS NULL THEN 0 ELSE 1 END AS completed FROM patient_procedures pp JOIN patient_tooth_procedures ptp ON ptp.procedure_id = pp.id LEFT JOIN dental_teeth_master t ON t.id = ptp.tooth_id JOIN dental_procedures dp ON dp.id = pp.procedure_id WHERE pp.encounter_id = :encounter_id ORDER BY t.tooth_no, pp.id", nativeQuery = true)
	List<Map<String, Object>> getEncounterToothChart(@Param("encounter_id") int encounter_id);

	@Query(value = "SELECT DISTINCT dp.id AS id, dp.procedure_name AS procedure_name "
			+ "FROM patient_procedures pp "
			+ "JOIN dental_procedures dp ON dp.id = pp.procedure_id "
			+ "WHERE pp.encounter_id = :encounter_id "
			+ "ORDER BY dp.procedure_name", nativeQuery = true)
	List<Map<String, Object>> getEncounterProcedures(int encounter_id);
}
