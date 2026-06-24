package com.HealthCare.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.User;
import java.util.List;



 
public interface UserRepository extends JpaRepository<User, Long> {
	
    Optional<User> findByEmail(String username);
	
    boolean existsByEmail(String email); 

	User getByEmail(String email);
	 
	@Query(value = "select id from users where email=:email",nativeQuery = true)
	int getUserIdByEmail(String email);
	
//	@Query(value = "SELECT h.id AS hospital_id FROM users u LEFT JOIN doctors d ON d.user_id = u.id LEFT JOIN receptionist r ON r.user_id = u.id LEFT JOIN hospitals h  ON h.id = COALESCE(d.hospital_id,r.hospital_id,(SELECT h2.id FROM hospitals h2 WHERE h2.user_id = u.id LIMIT 1))WHERE u.id = :user_id",nativeQuery = true)
	//@Query(value = "SELECT h.id AS hospital_id FROM users u LEFT JOIN patients p ON p.user_id=u.id LEFT JOIN doctors d ON d.user_id = u.id LEFT JOIN receptionist r ON r.user_id = u.id LEFT JOIN nurses n ON n.user_id = u.id LEFT JOIN hospitals h  ON h.id = COALESCE(d.hospital_id,r.hospital_id,n.hospital_id,p.hospital_id,(SELECT h2.id FROM hospitals h2 WHERE h2.user_id = u.id LIMIT 1))WHERE u.id = :user_id",nativeQuery = true)
	//Integer getHospitalIdByUserId(int user_id);
	@Query(value =
			"SELECT h.id AS hospital_id " +
			"FROM users u " +
			"LEFT JOIN patients p ON p.user_id = u.id " +
			"LEFT JOIN doctors d ON d.user_id = u.id " +
			"LEFT JOIN receptionist r ON r.user_id = u.id " +
			"LEFT JOIN nurses n ON n.user_id = u.id " +
			"LEFT JOIN tokenist t ON t.user_id = u.id " +
			"LEFT JOIN hospitals h ON h.id = COALESCE(" +
			"d.hospital_id, " +
			"r.hospital_id, " +
			"n.hospital_id, " +
			"t.hospital_id, " +
			"p.hospital_id, " +
			"(SELECT h2.id FROM hospitals h2 WHERE h2.user_id = u.id LIMIT 1)" +
			") " +
			"WHERE u.id = :user_id",
			nativeQuery = true)
			Integer getHospitalIdByUserId(int user_id);
	
	@Query(value = "SELECT h.name AS hospital_name FROM users u LEFT JOIN patients p ON p.user_id=u.id LEFT JOIN doctors d ON d.user_id = u.id LEFT JOIN receptionist r ON r.user_id = u.id LEFT JOIN nurses n ON n.user_id = u.id LEFT JOIN hospitals h  ON h.id = COALESCE(d.hospital_id,r.hospital_id,n.hospital_id,p.hospital_id,(SELECT h2.id FROM hospitals h2 WHERE h2.user_id = u.id LIMIT 1))WHERE u.id = :user_id",nativeQuery = true)
	String getHospitalNameByUserId(Long user_id);
	
	@Modifying
    @Transactional
	@Query(value = "update users set password=:password,raw_password=:raw_password where email=:email",nativeQuery = true)
	void resetPassword(String password,String raw_password,String email);
	
	@Query(value = "SELECT r.role AS role_name FROM user_roles ur JOIN roles r ON ur.role_id = r.id WHERE ur.user_id = :user_id",nativeQuery = true)
	String getRoleNameByUserId(int user_id);

	/*@Modifying
	@Transactional
	@Query(value = "UPDATE users SET email=:email, username=:username, raw_password=:rawPassword WHERE id=:id",nativeQuery = true)
	void updateUser(@Param("email") String email,@Param("username") String username,@Param("rawPassword") String rawPassword,@Param("id") int id);*/
	@Modifying
	@Transactional
	@Query(
	 value = "UPDATE users SET email=:email, username=:username, password=:password, raw_password=:rawPassword WHERE id=:id",
	 nativeQuery = true
	)
	void updateUser(
	    @Param("email") String email,
	    @Param("username") String username,
	    @Param("password") String password,
	    @Param("rawPassword") String rawPassword,
	    @Param("id") int id
	);
	    
	    
	    
	    
	
	
}
