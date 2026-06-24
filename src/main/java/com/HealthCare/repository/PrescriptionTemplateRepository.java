package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.PrescriptionTemplate;

public interface PrescriptionTemplateRepository extends JpaRepository<PrescriptionTemplate, Integer>{
	
	@Modifying
    @Transactional
	@Query(value = "update prescription_template set template_name=:template_name,description=:description,is_active=:is_active,updated_date=:updated_date where id=:id",nativeQuery = true)
	void updateTemplate(String template_name,String description,boolean is_active,String updated_date,int id);

	@Query(value = "select p.id,template_name,description,p.created_date,p.is_active,if(p.updated_date is null,'-',p.updated_date) as updated_date,concat('Dr.',d.first_name,' ',d.last_name) as created_by from prescription_template as p,doctors as d where d.id=p.doctor_id and p.doctor_id=:doctor_id",nativeQuery = true)
	List<Map<String, Object>> getTemplateListByDoctorId(int doctor_id);
	
	@Query(value = "select p.id,template_name,description,p.created_date,p.is_active,if(p.updated_date is null,'-',p.updated_date) as updated_date,concat('Dr.',d.first_name,' ',d.last_name) as created_by from prescription_template as p,doctors as d where d.id=p.doctor_id and d.hospital_id=:hospital_id",nativeQuery = true)
	List<Map<String, Object>> getTemplateListByHospitalId(int hospital_id);
	
	@Query(value = "select id,template_name from prescription_template where doctor_id=:doctor_id and is_active=true",nativeQuery = true)
	List<Map<String, Object>> getActiveTemplateList(int doctor_id);
	
	@Query(value = "select p.id,template_name from prescription_template as p,doctors as d where d.id=p.doctor_id and d.hospital_id=:hospital_id and p.is_active=true",nativeQuery = true)
	List<Map<String, Object>> getActiveTemplateListByHospitalId(int hospital_id);
	
	@Query(value = 
		    "SELECT p.id, p.template_name, p.description, p.created_date, p.is_active, " +
		    "IF(p.updated_date IS NULL, '-', p.updated_date) as updated_date, " +
		    "CONCAT('Dr.', d.first_name, ' ', d.last_name) as created_by " +
		    "FROM prescription_template p " +
		    "JOIN doctors d ON d.id = p.doctor_id " +
		    "JOIN hospitals h ON h.id = d.hospital_id " +
		    "WHERE h.id = :hospital_id",
		    nativeQuery = true)
		List<Map<String, Object>> getTemplateListByHospitalId1(int hospital_id);
	
	@Query(value = "select * from prescription_template where doctor_id=:doctor_id and lower(template_name)=lower(:template_name) order by id desc limit 1", nativeQuery = true)
	PrescriptionTemplate getLatestTemplateByDoctorIdAndName(int doctor_id, String template_name);
	
	
}
