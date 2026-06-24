package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HealthCare.model.ScanCenterBilling;

public interface ScanCenterBillingRepository extends JpaRepository<ScanCenterBilling, Integer>{

	@Query(value = "select "
	        + "base_price, "
	        + "gst_percent, "
	        + "total_price "
	        + "from scan_centers_pricing "
	        + "where report_type_id = :report_type_id "
	        + "and scan_center_id = :scan_center_id "
	        + "and is_active = 1 "
	        + "limit 1",
	        nativeQuery = true)
	Map<String, Object> getPricingByReportTypeAndCenter(
	        @Param("report_type_id") int reportTypeId,
	        @Param("scan_center_id") int scanCenterId
	);
	
    @Query(value = "SELECT MAX(CAST(SUBSTRING_INDEX(bill_no,'-',-1) AS UNSIGNED)) "
            + "FROM scan_center_billing "
            + "WHERE bill_no LIKE CONCAT(:year_month,'-%')",
            nativeQuery = true)
    Integer findLastBillNoOfMonth(@Param("year_month") String yearMonth);

	
    @Query(value = "select "
            + "COALESCE(SUM(b.paid_amount),0) as total_revenue, "
            + "COALESCE(SUM(b.balance_amount),0) as pending_payments, "
            + "COUNT(b.id) as total_billings, "
            + "COALESCE(SUM(case when date(b.bill_date)=curdate() then b.total_amount else 0 end),0) as today_billing, "
            + "COALESCE(SUM(case when date(b.bill_date)=curdate() and b.status='PAID' then b.total_amount else 0 end),0) as today_revenue "
            + "from scan_center_billing b "
            + "join scan_centers sc on sc.id=b.scan_center_id "
            + "where b.is_active=1 "
            + "and b.scan_center_id=:scan_center_id",
            nativeQuery = true)
    Map<String, Object> getBillingSummary(
            @Param("scan_center_id") int scan_center_id
    );
    
    @Query(value = "select "
            + "b.id as billing_id, "
            + "b.bill_no, "
            + "b.bill_date, "
            + "b.status, "
            + "b.base_amount, "
            + "b.gst_amount, "
            + "b.total_amount, "
            + "b.paid_amount, "
            + "b.balance_amount, "
            + "b.report_id, "
            + "concat('ORD-',lpad(b.report_id,3,'0')) as order_code, "
            + "concat(p.first_name,' ',p.last_name) as patient_name, "
            + "concat('PAT-',p.id) as patient_code, "
            + "rt.type_name as scan_name, "
            + "mr.priority, "
            + "mr.ordered_date "
            + "from scan_center_billing b "
            + "join scan_centers sc on sc.id=b.scan_center_id "
            + "join patients p on p.id=b.patient_id "
            + "join medical_reports mr on mr.id=b.report_id "
            + "left join report_types rt on rt.id=mr.report_type_id "
            + "where b.is_active=1 "
            + "and b.scan_center_id=:scan_center_id "
            + "order by b.bill_date desc, b.id desc",
            nativeQuery = true)
    List<Map<String, Object>> getBillingList(
            @Param("scan_center_id") int scan_center_id
    );
    
    
}
