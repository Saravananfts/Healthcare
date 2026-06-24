package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.MedicineMaster;

public interface MedicineMasterRepository extends JpaRepository<MedicineMaster, Integer>{

//	Boolean existsByMedicineName(String medicineName);
	
	Boolean existsByMedicineNameAndHospitalId(String medicineName,Integer hospitalId);
	 
	MedicineMaster getMedicineByMedicineNameAndHospitalId(String medicineName,Integer hospitalId); 
	
	List<MedicineMaster> findByHospitalId(Integer hospitalId);
	
	@Query(value = "select count(id) from medicine_master where medicine_name=:medicine_name and hospital_id=:hospital_id",nativeQuery = true)
	Integer isMedicineExist(String medicine_name,int hospital_id);
	
	@Query(value ="select if((select count(id) from medicine_taper where prescription_medicine_id=pm.id)>0,1,0) as is_taper,pm.id as prescription_medicine_id,medicine_name,dosage,if(frequency is null,'Morning',frequency) as frequency,if(timing is null,'After Food',timing) as timing,duration_days from prescription_medicines as pm,medicine_master as m,prescriptions as p where p.id=pm.prescription_id and pm.medicine_id=m.id and p.mr_id=:mr_id",nativeQuery = true)
	List<Map<String,Object>> getMedicineRecords(int mr_id);
	
	
	@Query(value = "select report_name,type_name,concat((select hostname from server_ips),file_path,file_name) as file,remarks,if(is_uploaded is true,'Completed','Pending') as status from medical_reports as mr,report_types as rt where mr.report_type_id=rt.id and mr.patient_id=:patient_id",nativeQuery = true)
	List<Map<String, Object>> getMedicalReports(int patient_id);
	
	@Query(value = "select report_name,type_name,concat((select hostname from server_ips),file_path,file_name) as file,concat('/var/www/html/h_reports/',file_path,file_name) as f_location,remarks,if(is_uploaded is true,'Completed','Pending') as status from medical_reports as mr,report_types as rt where mr.report_type_id=rt.id and mr.mr_id=:mr_id",nativeQuery = true)
	List<Map<String, Object>> getMedicalReportsByMrId(int mr_id);
	
	@Query(value = "select report_name,type_name,remarks,if(is_uploaded is true,'Completed','Pending') as status from medical_reports as mr,report_types as rt where mr.report_type_id=rt.id and mr.mr_id=:mr_id",nativeQuery = true)
	List<Map<String, Object>> getMedicalReportsforPDFByMrId(int mr_id);
	
	//search key
	@Query(value="SELECT concat(phone,'-',first_name,' ',last_name) as key_value FROM patients p WHERE p.phone LIKE CONCAT('%', :mobile,'%' )and hospital_id=:hospital_id",nativeQuery = true)
    List<Map<String, Object>> searchByMobile(String mobile,int hospital_id);
}
