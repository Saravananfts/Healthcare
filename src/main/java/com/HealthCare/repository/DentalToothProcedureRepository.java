package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.DentalToothProcedure;

public interface DentalToothProcedureRepository extends JpaRepository<DentalToothProcedure, Integer> {

	@Query(value = "SELECT tp.id, tp.procedure_date, tp.status, tp.tooth_no, tp.surfaces, tp.notes, tp.cost, " +
			"dp.procedure_name, CONCAT('Dr.', d.first_name,' ',d.last_name) AS doctor_name " +
			"FROM dental_tooth_procedures tp " +
			"LEFT JOIN dental_procedures dp ON dp.id = tp.procedure_id " +
			"LEFT JOIN doctors d ON d.id = tp.doctor_id " +
			"WHERE tp.hospital_id = :hospital_id AND tp.patient_id = :patient_id " +
			"ORDER BY tp.id DESC", nativeQuery = true)
	List<Map<String, Object>> getProcedureHistoryByPatient(int hospital_id, int patient_id);
	
	@Query(value = "SELECT ptp.id,p.id AS patient_id,CONCAT(p.first_name,' ',p.last_name) AS patient_name,p.phone,d.id AS doctor_id,CONCAT(d.first_name,' ',d.last_name) AS doctor_name,t.id AS tooth_id,t.tooth_no,t.name AS tooth_name,dp.id AS procedure_id,dp.procedure_name,dp.category,ptp.planned_date,ptp.completed_date,ptp.diagnosis,ptp.advice,ptp.status,CASE WHEN ptp.is_closed=1 THEN 'Closed' ELSE 'Open' END AS is_closed,ptp.created_at FROM patient_tooth_procedures ptp JOIN patients p ON p.id=ptp.patient_id LEFT JOIN doctors d ON d.id=ptp.doctor_id JOIN dental_teeth_master t ON t.id=ptp.tooth_id JOIN dental_procedures dp ON dp.id=ptp.procedure_id WHERE ptp.is_active=1 AND ptp.patient_id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getProcedureHistoryByPatient(int patient_id);
	
	@Query(value = "SELECT tp.id, tp.procedure_date, tp.status, tp.tooth_no, tp.surfaces, tp.notes, tp.cost, " +
			"dp.procedure_name, CONCAT('Dr.', d.first_name,' ',d.last_name) AS doctor_name " +
			"FROM dental_tooth_procedures tp " +
			"LEFT JOIN dental_procedures dp ON dp.id = tp.procedure_id " +
			"LEFT JOIN doctors d ON d.id = tp.doctor_id " +
			"WHERE tp.hospital_id = :hospital_id AND tp.patient_id = :patient_id AND tp.tooth_no = :tooth_no " +
			"ORDER BY tp.id DESC", nativeQuery = true)
	List<Map<String, Object>> getProcedureHistoryByPatientTooth(int hospital_id, int patient_id, String tooth_no);
}
