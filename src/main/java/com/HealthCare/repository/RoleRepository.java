package com.HealthCare.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.HealthCare.model.ERole;
import com.HealthCare.model.Role;




@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
	
	Optional<Role> findByRole(ERole name); 
	Boolean existsByRole(ERole name);
	 
	@Query(value = "select id,role from roles",nativeQuery = true)
	List<Map<String, Object>> getRoles();
	
	@Query(value = "select id,role from roles where role IN ('ROLE_DOCTOR','ROLE_RECEPTION','ROLE_NURSE')",nativeQuery = true)
	List<Map<String, Object>> getStaffRoles();
	
	@Query(value = "select role from roles where id=:id",nativeQuery = true)
	String getRoleById(int id);
	
	@Query(value = "select id from roles where role=:role",nativeQuery = true)
	Integer getRoleIdByRoleName(String role);
	
}
