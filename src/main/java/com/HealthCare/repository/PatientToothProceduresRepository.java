package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.PatientToothProcedures;

public interface PatientToothProceduresRepository extends JpaRepository<PatientToothProcedures, Integer>{
	
	@Query(value = "select count(pp.id) from patient_tooth_procedures as pt,patient_procedures as pp where pt.procedure_id=pp.id and pt.patient_id=:patient_id and pp.procedure_id=:procedure_id and pt.tooth_id=:tooth_id and status='PLANNED'",nativeQuery = true)
	Integer isProcedurePlannedByTeethAndPatient(int patient_id,int procedure_id,int tooth_id);
	
	@Query(value = "SELECT ptp.id,p.id AS patient_id,CONCAT(p.first_name,' ',p.last_name) AS patient_name,p.phone,d.id AS doctor_id,CONCAT(d.first_name,' ',d.last_name) AS doctor_name,t.id AS tooth_id,t.tooth_no,t.name AS tooth_name,dp.id AS procedure_id,dp.procedure_name,dp.category,ptp.planned_date,ptp.completed_date,ptp.diagnosis,ptp.advice,ptp.status,CASE WHEN ptp.is_closed=1 THEN 'Closed' ELSE 'Open' END AS is_closed,ptp.created_at FROM patient_tooth_procedures ptp JOIN patients p ON p.id=ptp.patient_id LEFT JOIN doctors d ON d.id=ptp.doctor_id JOIN dental_teeth_master t ON t.id=ptp.tooth_id JOIN dental_procedures dp ON dp.id=ptp.procedure_id WHERE ptp.is_active=1 AND ptp.patient_id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getProcedureHistoryByPatient(int patient_id);
	
	@Query(value = "select * from patient_tooth_procedures as ptp where patient_id=:patient_id and procedure_id=:procedure_id",nativeQuery = true)
	List<PatientToothProcedures> getPatientToothProcedures(int patient_id,int procedure_id);
	
	
	
	

}
