package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.RoleMenus;

public interface RoleMenusRepository extends JpaRepository<RoleMenus, Integer>{

	@Transactional
	@Modifying
	@Query(value = "delete from role_menus where hospital_id=:hospital_id and role_id=:role_id",nativeQuery = true)
	void deleteByHospitalIdRoleId(int hospital_id,int role_id);
	
	@Query(value = "SELECT m.id,m.menu_name FROM role_menu_master rmm JOIN menus m ON rmm.menu_id = m.id WHERE rmm.role_id = :role_id AND rmm.is_active = 1 AND m.is_active = 1",nativeQuery = true)
	List<Map<String, Object>> getMasterMenuList(int role_id);

	@Query(value = "SELECT m.menu_name,rm.display_order as order_id FROM role_menus rm JOIN menus m ON m.id = rm.menu_id JOIN roles r ON r.id = rm.role_id WHERE rm.hospital_id = :hospital_id AND r.role =:role AND rm.is_active = 1 AND m.is_active = 1 ORDER BY m.display_order",nativeQuery = true)
	List<Map<String, Object>> getRoleMenu(int hospital_id,String role);
	
	@Query(value = "SELECT m.id,m.menu_name,rm.display_order as order_id FROM role_menus rm JOIN menus m ON m.id = rm.menu_id JOIN roles r ON r.id = rm.role_id WHERE rm.hospital_id = :hospital_id AND r.id =:role_id AND rm.is_active = 1 AND m.is_active = 1 ORDER BY m.display_order",nativeQuery = true)
	List<Map<String, Object>> getUpdatedMenu(int hospital_id,int role_id);
	
	 @Modifying
	 @Transactional
	 @Query(value = "INSERT INTO role_menus (hospital_id, role_id, menu_id) " +
	                   "SELECT :hospitalId, rmm.role_id, rmm.menu_id " +
	                   "FROM role_menu_master rmm " +
	                   "WHERE rmm.role_id = :roleId " +
	                   "AND NOT EXISTS ( " +
	                   "    SELECT 1 FROM role_menus rm " +
	                   "    WHERE rm.role_id = :roleId " +
	                   "    AND rm.hospital_id = :hospitalId " +
	                   "    AND rm.menu_id = rmm.menu_id" +
	                   ")", nativeQuery = true)
	    Integer syncRoleMenus(@Param("hospitalId") Integer hospitalId, @Param("roleId") Integer roleId);
	
	
}
