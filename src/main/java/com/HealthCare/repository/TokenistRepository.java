package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;


import com.HealthCare.model.Tokenist;

public interface TokenistRepository extends JpaRepository<Tokenist, Integer>{
	
    Boolean existsByEmail(String email);
	
	Boolean existsByPhone(String phone);
	
	Tokenist getProfileTokenistByUserId(Integer user_id);
	
	@Query(value = "select is_profile from tokenist where user_id=:user_id",nativeQuery = true)
	Integer isProfileUpdated(long user_id);
	 
	@Query(value = "select concat(first_name,' ',last_name) from tokenist where user_id=:user_id",nativeQuery = true)
	String getProfileByUserId(long user_id);
	
	@Modifying
    @Transactional
	@Query(value = "update tokenist set first_name=:first_name,last_name=:last_name,phone=:phone,updated_at=now() where user_id=:user_id",nativeQuery = true)
	void updateTokenistProfile(String first_name,String last_name,String phone,int user_id);

}
