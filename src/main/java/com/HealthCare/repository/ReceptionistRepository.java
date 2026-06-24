package com.HealthCare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.Receptionist;

public interface ReceptionistRepository extends JpaRepository<Receptionist, Integer>{

	Boolean existsByEmail(String email);
	
	Boolean existsByPhone(String phone);
	
	Receptionist getProfileReceptionistByUserId(Integer user_id);
	
	Receptionist getProfileReceptionistByUserId(Long user_id);
	
	List<Receptionist> findByHospitalId(Integer hospitalId);
	
	@Query(value = "select concat(first_name,' ',last_name) from receptionist where user_id=:user_id",nativeQuery = true)
	String getProfileByUserId(long user_id);
	
	@Query(value = "select is_profile from receptionist where user_id=:user_id",nativeQuery = true)
	Integer isProfileUpdated(long user_id);
	 
	@Modifying
    @Transactional
	@Query(value = "update receptionist set first_name=:first_name,last_name=:last_name,phone=:phone,updated_at=now() where user_id=:user_id",nativeQuery = true)
	void updateReceptionistProfile(String first_name,String last_name,String phone,int user_id);

	
	
//	Boolean updateProfileReceptionistByUserId(Receptionist r);
	
}
