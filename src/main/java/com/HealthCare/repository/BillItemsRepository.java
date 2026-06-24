package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.BillItems;

public interface BillItemsRepository extends JpaRepository<BillItems, Integer>{
	
	@Query(value = "select sum(amount) from bill_items where billing_id=:billing_id",nativeQuery = true)
	double getTotalAmountByBillingId(int billing_id);
	
	@Query(value = "SELECT COALESCE(COUNT(id), 0) FROM bill_items WHERE billing_id = :billing_id AND procedure_id = :procedure_id", nativeQuery = true)
	Integer isBillAdded(int billing_id,int procedure_id);
	
}
