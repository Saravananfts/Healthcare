package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.ProcedurePricing;

public interface ProcedurePricingRepository extends JpaRepository<ProcedurePricing, Integer>{
	
	@Query(value = "select final_amount from procedure_pricing where doctor_id=:doctor_id and procedure_id=:procedure_id",nativeQuery = true)
	Double getFinalAmount(int doctor_id,int procedure_id);
	
	@Query(value = "SELECT pp.id,dp.procedure_name, dp.category, dp.description, pp.base_cost, pp.gst_percent, pp.final_amount FROM procedure_pricing pp JOIN dental_procedures dp ON pp.procedure_id = dp.id WHERE pp.doctor_id=:doctor_id",nativeQuery = true)
	List<Map<String, Object>> getProcedurePricingByDoctorId(int doctor_id);
	
	@Modifying
    @Transactional
	@Query(value = "update procedure_pricing set base_cost=:base_cost,gst_percent=:gst_percent,final_amount=:final_amount where id=:id",nativeQuery = true)
	 int updatePricingById(
	            @Param("base_cost") double base_cost,
	            @Param("gst_percent") double gst_percent,
	            @Param("final_amount") double final_amount,
	            @Param("id") int id
	    );
	
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO procedure_pricing (procedure_id, doctor_id, base_cost, final_amount) SELECT dp.id, :doctorId, dp.default_cost, dp.default_cost FROM dental_procedures dp WHERE NOT EXISTS (SELECT 1 FROM procedure_pricing pp WHERE pp.procedure_id = dp.id AND pp.doctor_id = :doctorId)", nativeQuery = true)
	int insertProcedurePricing(@Param("doctorId") int doctorId);
}
