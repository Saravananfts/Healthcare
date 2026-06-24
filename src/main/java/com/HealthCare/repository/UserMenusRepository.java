package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.HealthCare.model.UserMenu;

@Repository
public interface UserMenusRepository extends JpaRepository<UserMenu, Integer>{
	
	  @Transactional
	    @Modifying
	    @Query(value ="DELETE FROM user_menu_master WHERE user_id=:user_id",nativeQuery = true)	    
	    void deleteByUserId(Integer user_id);

	    @Query(value =
	        "SELECT m.id,m.menu_name " +
	        "FROM user_menu_master um " +
	        "JOIN menus m ON m.id = um.menu_id " +
	        "WHERE um.user_id=:user_id " +
	        "AND um.is_active=1 " +
	        "AND m.is_active=1 " +
	        "ORDER BY m.display_order",
	        nativeQuery = true)
	    List<Map<String,Object>> getUserMenus(Integer user_id);

	    @Query(value =
	        "SELECT m.id,m.menu_name " +
	        "FROM user_menu_master um " +
	        "JOIN menus m ON m.id = um.menu_id " +
	        "WHERE um.user_id=:user_id " +
	        "AND um.is_active=1 " +
	        "AND m.is_active=1",
	        nativeQuery = true)
	    List<Map<String,Object>> getUpdatedUserMenu(Integer user_id);

}
