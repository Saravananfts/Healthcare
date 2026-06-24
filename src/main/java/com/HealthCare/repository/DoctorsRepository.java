package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.Doctors;
import com.HealthCare.request.DoctorProfileRequest;
import java.util.List;
import java.util.Map;


public interface DoctorsRepository extends JpaRepository<Doctors, Integer>{
	
	Boolean existsByEmail(String email);
	
	Boolean existsByPhone(String phone);	
	
	Boolean existsByRegistrationNumber(String register_number);
	 
	Doctors getProfileRequestByUserId(int user_id);
	
	List<Doctors> findByHospitalId(Integer hospitalId);
		
	@Query(value = "select concat('Dr.',first_name,' ',last_name) from doctors where user_id=:user_id",nativeQuery = true)
	String getProfileByUserId(long user_id);
	
	Doctors findTopByOrderByIdDesc();
	
	@Query(value = "select is_profile from doctors where user_id=:user_id",nativeQuery = true)
	Integer isProfileUpdated(long user_id);
	
	@Query(value = "select is_prepaid from doctors where id=:id",nativeQuery = true)
	Integer isPrepaid(int id);
	
	@Query(value = "select inc_gst from doctors where id=:id",nativeQuery = true)
	Integer inc_gst(int id);
	
	@Query(value = "select consultation_fee from doctors where id=:id",nativeQuery = true)
	double getAmount(int id);
	
	@Query(value = "select id from doctors where user_id=:user_id",nativeQuery = true)
	Integer getDoctorIdByUserId(int user_id);
	
	@Query(value = "select hospital_id from doctors where id=:id",nativeQuery = true)
	Integer getHospitalIdById(int id);
	
	@Query(value = "select id from doctors where hospital_id=:hospital_id order by id desc limit 1",nativeQuery = true)
	Integer getDoctorByHospitalId(int hospital_id);
	
	@Modifying
    @Transactional
	@Query(value = "update doctors set first_name=:first_name,last_name=:last_name,phone=:phone,specialization_id=:specialization_id,experience=:experience,consultation_fee=:consultation_fee,qualification_id=:qualification_id,register_number=:register_number,available_from=:available_from,available_to=:available_to,updated_at=now(),is_prepaid=:is_prepaid,inc_gst=:inc_gst where user_id=:user_id",nativeQuery = true)
	void updateDoctorsProfileByUserId(String first_name,String last_name,String phone,int specialization_id,int experience,double consultation_fee,int qualification_id,String register_number,String available_from,String available_to,boolean is_prepaid,boolean inc_gst,int user_id);
	
	@Query(value = "select id,concat(first_name,' ',last_name,'-',(select specialization_name from specialization_master where id=d.specialization_id)) as doctor_name from doctors as d where hospital_id=:hospital_id and isactive=true",nativeQuery = true)
	List<Map<String, Object>> getDoctorsByHospitalId(int hospital_id);
	
	@Query(value = "select id,concat(first_name,' ',last_name,'-',(select specialization_name from specialization_master where id=d.specialization_id)) as doctor_name from doctors as d where id=:doctor_id and isactive=true",nativeQuery = true)
	List<Map<String, Object>> getDoctor(int doctor_id);
	
	@Query(value = "select id,concat(first_name,' ',last_name,'-',(select specialization_name from specialization_master where id=d.specialization_id)) as doctor_name from doctors as d where hospital_id=:hospital_id and specialization_id=:specialization_id and isactive=true",nativeQuery = true)
	List<Map<String, Object>> getDoctorsByHospitalId(int hospital_id,int specialization_id);
	

	
	@Query(value = "select isactive from doctors where user_id=:user_id",nativeQuery = true)
	Integer isDoctorActive(long user_id);
	
//	Boolean updateProfileDoctorsByUserId(Doctors d);
	
	@Query(value = "select d.specialization_id as specialization_id, sm.specialization_name as specialization_name " +
			"from doctors d left join specialization_master sm on sm.id=d.specialization_id " +
			"where d.user_id=:user_id limit 1", nativeQuery = true)
	List<Map<String, Object>> getDoctorSpecializationByUserId(@Param("user_id") int user_id);
	

}
