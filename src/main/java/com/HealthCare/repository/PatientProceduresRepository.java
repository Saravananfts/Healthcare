package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.PatientProcedures;

public interface PatientProceduresRepository extends JpaRepository<PatientProcedures, Integer>{

	@Query(value = "select * from patient_procedures where encounter_id=:encounter_id and patient_id=:patient_id",nativeQuery = true)
	List<PatientProcedures> getPatientProcedures(int encounter_id,int patient_id);
	
	@Query(value = "SELECT dp.procedure_name, pp.planned_date, pp.notes, pp.advice, pp.is_closed FROM patient_procedures pp JOIN dental_procedures dp ON pp.procedure_id = dp.id WHERE pp.patient_id = :patient_id and pp.encounter_id=:encounter_id",nativeQuery = true)
	List<Map<String, Object>> getPatientProceduresByEncounter(int patient_id,int encounter_id);
	
	@Modifying
    @Transactional
    @Query(value = "update patient_procedures set consent_form_path=:path, updated_at=now() " +
                   "where id=:procedure_record_id and patient_id=:patient_id", nativeQuery = true)
    int updateConsentFormPathByPatientAndRecord(@Param("patient_id") int patientId,
                                               @Param("procedure_record_id") int procedureRecordId,
                                               @Param("path") String path);

	@Modifying
	@Transactional
	@Query(value = "UPDATE patient_procedures " +
	        "SET status = :status, " +
	        "planned_date = :planned_date, " +
	        "completed_date = :completed_date, " +
	        "updated_at = NOW() " +
	        "WHERE id = :procedureRecordId AND patient_id = :patient_id",
	        nativeQuery = true)
	int updateProcedureStatus(
	        @Param("procedureRecordId") int procedureRecordId,
	        @Param("patient_id") int patientId,
	        @Param("status") String status,
	        @Param("planned_date") String plannedDate,
	        @Param("completed_date") String completedDate);
	
	
	
}
