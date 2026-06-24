package com.HealthCare.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.HealthCare.model.Nurses;

public interface NursesRepository extends JpaRepository<Nurses, Integer> {

	Boolean existsByEmail(String email);

	Boolean existsByPhone(String phone);
	
	Nurses getProfileNursesByUserId(Integer user_id);

	Nurses getProfileByUserId(Integer user_id);

	@Query(value = "select concat(first_name,' ',last_name) from nurses where user_id=:user_id", nativeQuery = true)
	String getProfileNameByUserId(long user_id);

	@Query(value = "select is_profile from nurses where user_id=:user_id", nativeQuery = true)
	Integer isProfileUpdated(long user_id);

	// Change isNurseActive query - use isactive instead of status
	@Query(value = "select is_active from nurses where user_id=:user_id", nativeQuery = true)
	Integer isNurseActive(long user_id);

	@Modifying
	@Transactional
	@Query(value = "update nurses set first_name=:first_name,last_name=:last_name,gender=:gender,phone=:phone,qualification_id=:qualification_id,is_active=:is_active,updated_at=now() where user_id=:user_id", nativeQuery = true)
	void updateNurseProfile(String first_name, String last_name, String gender, String phone, int qualification_id,boolean is_active, int user_id);

	
}
