package com.HealthCare.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.PatientOrderPrice;

public interface PatientOrderPriceRepository extends JpaRepository<PatientOrderPrice, Integer>{

	@Modifying
	@Transactional
	@Query(value = "UPDATE patient_order_price pop JOIN lab_orders lo ON lo.id = pop.order_id SET pop.is_paid=true, pop.updated_at=NOW() WHERE pop.order_id=:order_id AND lo.hospital_id=:hospital_id", nativeQuery = true)
	int updatePatientOrderPricePayment(@Param("order_id") int order_id, @Param("hospital_id") int hospital_id);
	
}
