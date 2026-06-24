package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.Billing;

public interface BillingRepository extends JpaRepository<Billing, Integer>{

	Billing findTopByOrderByIdDesc();
	 
	@Query(value = "SELECT COALESCE(MAX(CAST(SUBSTRING(billing_no, 8) AS UNSIGNED)),0) FROM billing as b , patients as p WHERE b.patient_id=p.id and billing_no LIKE CONCAT(:yearMonth, '-%') and p.hospital_id=:hospital_id",nativeQuery = true)
	Integer findLastBillNoOfMonth(String yearMonth,int hospital_id);

//	@Query(value = "select h.name as hospital_name,billing_no,billing_date,concat(p.first_name,' ',p.last_name) as patient_name,concat(d.first_name,' ',d.last_name) as doctor_name,b.amount,b.tax,b.total_amount,if(b.is_paid is true,'PAID','PENDING') as payment_status from billing as b,patients as p, doctors as d,medical_records as mr,hospitals as h where h.id=d.hospital_id and p.id=b.patient_id and d.id=mr.doctor_id and b.mr_id=mr.id and is_paid=true and mr.is_close=true and mr_id=:mr_id",nativeQuery = true)
	@Query(value = "select d.inc_gst,if((select count(id) as count from billing_refunds where billing_id=b.id)>0,true,false) as is_refund,h.name as hospital_name,billing_no,billing_date,concat(p.first_name,' ',p.last_name) as patient_name,p.health_id,concat(d.first_name,' ',d.last_name) as doctor_name,b.amount,b.tax,b.total_amount,if(b.is_paid is true,'PAID','PENDING') as payment_status from billing as b,patients as p, doctors as d,medical_records as mr,hospitals as h where h.id=d.hospital_id and p.id=b.patient_id and d.id=mr.doctor_id and b.mr_id=mr.id and is_paid=true and mr_id=:mr_id",nativeQuery = true)
	Map<String,Object> getBillingInfoByMrId(int mr_id);
	
	
	
	@Query(value = "select * from billing where patient_id=:patient_id and is_paid=false order by id desc limit 1",nativeQuery = true)
	Billing getBillingByPatientIdUnpaid(int patient_id);
	
	Boolean existsByMrId(int mrId);
	
	//for dashboard count
//	@Query(value = "SELECT COALESCE(SUM(CASE WHEN b.is_paid = 1 AND b.status = 'ACTIVE' AND b.billing_date BETWEEN :fromdate AND :todate THEN b.total_amount ELSE 0 END),0) AS collected_amount,COALESCE(SUM(CASE WHEN b.is_paid = 0 AND b.status = 'ACTIVE' AND b.billing_date BETWEEN :fromdate AND :todate THEN b.total_amount ELSE 0 END),0) AS pending_amount,COALESCE(SUM(CASE WHEN r.refund_date BETWEEN :fromdate AND :todate THEN r.refund_amount ELSE 0 END),0) AS refunded_amount,(COALESCE(SUM(CASE WHEN b.is_paid = 1 AND b.status = 'ACTIVE' AND b.billing_date BETWEEN :fromdate AND :todate THEN b.total_amount ELSE 0 END),0)-COALESCE(SUM(CASE WHEN r.refund_date BETWEEN :fromdate AND :todate THEN r.refund_amount ELSE 0 END),0)) AS net_revenue FROM billing b JOIN patients p ON p.id = b.patient_id LEFT JOIN billing_refunds r ON r.billing_id = b.id WHERE p.hospital_id = :hospital_id",nativeQuery = true)
	@Query(value = "SELECT COALESCE(SUM(CASE WHEN b.is_paid = 1 AND b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END),0) AS collected_amount,COALESCE(SUM(CASE WHEN b.is_paid = 0 AND b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END),0) AS pending_amount,COALESCE(SUM(CASE WHEN date(r.refund_date)>=:fromdate AND date(r.refund_date)<=:todate THEN r.refund_amount ELSE 0 END),0) AS refunded_amount,(COALESCE(SUM(CASE WHEN b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END),0)-COALESCE(SUM(CASE WHEN date(r.refund_date)>=:fromdate AND date(r.refund_date)<=:todate THEN r.refund_amount ELSE 0 END),0)) AS net_revenue FROM billing b JOIN patients p ON p.id = b.patient_id JOIN medical_records mr ON mr.id=b.mr_id LEFT JOIN billing_refunds r ON r.billing_id = b.id WHERE p.hospital_id = :hospital_id and (:doctor_id=0 or mr.doctor_id=:doctor_id)",nativeQuery = true)
	Map<String, Object> getDashboardRevenueCount(String fromdate,String todate,int hospital_id,int doctor_id);
	
	//for dashboard list
//	@Query(value = "SELECT b.id AS billing_id,b.billing_no,b.billing_date,r.refund_date,b.total_amount,r.refund_amount,CONCAT(p.first_name, ' ', p.last_name) AS patient_name,CASE WHEN :type = 'REFUNDED' THEN 'REFUND' WHEN b.is_paid = 1 THEN 'PAID' ELSE 'PENDING' END AS payment_status FROM billing b JOIN patients p ON p.id = b.patient_id LEFT JOIN billing_refunds r ON r.billing_id = b.id WHERE p.hospital_id = :hospital_id AND((:type = 'COLLECTED' AND b.is_paid = 1 AND b.status = 'ACTIVE' AND b.billing_date BETWEEN :fromdate AND :todate) OR (:type = 'PENDING' AND b.is_paid = 0 AND b.status = 'ACTIVE' AND b.billing_date BETWEEN :fromdate AND :todate) OR (:type = 'REFUNDED' AND r.refund_date BETWEEN :fromdate AND :todate) OR (:type = 'REVENUE' AND b.is_paid = 1 AND b.status = 'ACTIVE' AND b.billing_date BETWEEN :fromdate AND :todate)) ORDER BY CASE WHEN :type = 'REFUNDED' THEN r.refund_date ELSE b.billing_date END",nativeQuery = true)
	@Query(value = "SELECT b.id AS billing_id,b.billing_no,b.billing_date,r.refund_date,b.total_amount,r.refund_amount,CONCAT(p.first_name, ' ', p.last_name) AS patient_name,CASE WHEN :type = 'REFUNDED' THEN 'REFUND' WHEN b.is_paid = 1 THEN 'PAID' ELSE 'PENDING' END AS payment_status FROM billing b JOIN patients p ON p.id = b.patient_id JOIN medical_records mr ON mr.id=b.mr_id LEFT JOIN billing_refunds r ON r.billing_id = b.id WHERE p.hospital_id = :hospital_id AND (:doctor_id=0 or mr.doctor_id=:doctor_id) AND((:type = 'COLLECTED' AND b.is_paid = 1 AND b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate) OR (:type = 'PENDING' AND b.is_paid = 0 AND b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate) OR (:type = 'REFUNDED' AND date(r.refund_date)>=:fromdate AND date(r.refund_date)<=:todate) OR (:type = 'REVENUE' AND b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate)) ORDER BY CASE WHEN :type = 'REFUNDED' THEN r.refund_date ELSE b.billing_date END",nativeQuery = true)
	List<Map<String, Object>> getDashboardRevenueList(String fromdate,String todate,int hospital_id,int doctor_id,String type);
	
	//for dashboard doctor wise revenue top 5
	@Query(value = "SELECT CONCAT('Dr.',d.first_name, ' ', d.last_name) AS doctor_name,COALESCE(SUM(CASE WHEN b.is_paid = 1 AND b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END),0) AS collected_amount,COALESCE(SUM(CASE WHEN b.is_paid = 0 AND b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END),0) AS pending_amount,COALESCE(SUM(CASE WHEN date(r.refund_date)>=:fromdate AND date(r.refund_date)<=:todate THEN r.refund_amount ELSE 0 END),0) AS refunded_amount,(COALESCE(SUM(CASE WHEN b.status = 'ACTIVE' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END),0)-COALESCE(SUM(CASE WHEN date(r.refund_date)>=:fromdate AND date(r.refund_date)<=:todate THEN r.refund_amount ELSE 0 END),0)) AS net_revenue from billing b JOIN medical_records mr ON mr.id=b.mr_id JOIN doctors d ON d.id=mr.doctor_id JOIN patients p ON p.id = b.patient_id LEFT JOIN billing_refunds r ON r.billing_id = b.id WHERE p.hospital_id = :hospital_id group by d.id,d.first_name,d.last_name limit 5",nativeQuery = true)
	List<Map<String, Object>> getDashboardRevenueByDoctor(String fromdate,String todate,int hospital_id);
	
	 //for payment mode wise collection for dashboard
	@Query(value = "SELECT COALESCE(SUM(CASE WHEN b.is_paid = 1 AND b.status = 'ACTIVE' AND b.payment_mode = 'CASH' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END), 0) AS cash,COALESCE(SUM(CASE WHEN b.is_paid = 1 AND b.status = 'ACTIVE' AND b.payment_mode = 'CARD' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END), 0) AS card,COALESCE(SUM(CASE WHEN b.is_paid = 1 AND b.status = 'ACTIVE' AND b.payment_mode = 'UPI' AND date(b.billing_date)>=:fromdate AND date(b.billing_date)<=:todate THEN b.total_amount ELSE 0 END), 0) AS upi FROM billing b JOIN patients p ON p.id = b.patient_id WHERE p.hospital_id = :hospital_id",nativeQuery = true)
	Map<String, Object> getRevenueByPaymentMode(String fromdate,String todate,int hospital_id);
	
	@Query(value = "select is_paid from billing where id=:id",nativeQuery = true)
	Integer isPaid(int id);
	
	@Query(value = "select total_amount from billing where id=:id",nativeQuery = true)
	double getRefundAmount(int id);
	
	@Query(value = "select is_paid from billing where mr_id=:mr_id",nativeQuery = true)
	Integer isPaidByMrId(int mr_id);
	
	@Query(value = "select doctor_id from medical_records where id=:mr_id",nativeQuery = true)
	Integer getDoctorIdByMrId(int mr_id);
	
	//using in billing for total hospital
	@Query(value = "SELECT CASE WHEN br.id IS NOT NULL THEN 'REFUNDED' WHEN b.status = 'CANCELLED' THEN 'CANCELLED' WHEN b.is_paid = 1 THEN 'PAID' ELSE 'UNPAID' END AS payment_status,CASE WHEN br.id IS NOT NULL THEN 'NONE' WHEN b.status = 'CANCELLED' THEN 'NONE' WHEN b.is_paid = 1 THEN 'REFUND' ELSE 'NEED_TO_PAY' END AS action_required,b.payment_mode AS payment_mode,COALESCE(b.amount, d.consultation_fee) AS consultation_fee,b.billing_date,p.id AS patient_id,m.id AS mr_id,CONCAT(p.first_name, ' ', p.last_name) AS patient,p.phone,m.symptoms,CASE WHEN m.is_close = 1 THEN 'Recovering' ELSE 'Stable' END AS status,m.diagnosis,CASE WHEN m.is_close = 1 THEN 100 ELSE 10 END AS progress,'OP' AS treatment_plan FROM medical_records m JOIN patients p ON p.id = m.patient_id JOIN doctors d ON d.id = m.doctor_id LEFT JOIN billing b ON b.mr_id = m.id LEFT JOIN billing_refunds br ON br.billing_id = b.id WHERE p.hospital_id = :hospital_id AND m.status='CONFIRMED' AND (:doctor_id=0 OR d.id=:doctor_id)"+"ORDER BY b.billing_date DESC",nativeQuery = true)
	List<Map<String,Object>> getPaymentListByHospitalId(int hospital_id,int doctor_id);
	
	
	@Modifying
    @Transactional
	@Query(value = "update billing set status='CANCELLED' where id=:id",nativeQuery = true)
	 void updateBillingCancel(int id);
	
	@Modifying
    @Transactional
	@Query(value = "update billing set amount=:amount,payment_mode=:payment_mode,billing_date=date(now()),is_paid=true,billing_no=:billing_no,tax=:tax,total_amount=:total_amount where mr_id=:mr_id",nativeQuery = true)
	 void updateBilling(double amount,String payment_mode,String billing_no,double tax,double total_amount,int mr_id);
	
	
	@Query(value = "select id from billing where mr_id=:mr_id",nativeQuery = true)
	Integer getBillingIdByMrid(int mr_id);
} 
