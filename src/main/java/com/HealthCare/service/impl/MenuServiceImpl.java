package com.HealthCare.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.MenuDTO;
import com.HealthCare.DTO.UserMenuDTO;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.MedicineMaster;
import com.HealthCare.model.RoleMenus;
import com.HealthCare.model.UserMenu;
import com.HealthCare.repository.RoleMenusRepository;
import com.HealthCare.repository.UserMenusRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.MenuService;

@Service
public class MenuServiceImpl implements MenuService{

	@Autowired
	RoleMenusRepository rrepo;
	
	@Autowired
	UserRepository urepo; 
	
	@Autowired
	UserMenusRepository umrepo;
	
	@Override 
	public ResponseEntity<?> updateMenus(MenuDTO mobj) {
		
		String currentdatetime = Dateformat.getCurrentDatetime();
		
		//delete old list by hospital id and role id
		rrepo.deleteByHospitalIdRoleId(mobj.getHospital_id(), mobj.getRole_id());
		
//		RoleMenus robj = new RoleMenus();
//	    robj.setRole_id(mobj.getRole_id());
//	    robj.setHospital_id(mobj.getHospital_id());
//	    robj.setCreated_date(currentdatetime);
		for (Map<String, Object> p : mobj.getMenus()) {
			RoleMenus robj = new RoleMenus();
		    robj.setRole_id(mobj.getRole_id());
		    robj.setHospital_id(mobj.getHospital_id());
		    robj.setCreated_date(currentdatetime);
			System.out.println("id:"+p.get("id").toString());
		    robj.setMenu_id(Integer.parseInt(p.get("id").toString()));
		    robj.setDisplay_order(Integer.parseInt(p.get("order_id").toString()));
		    robj.setIs_active(true);
		    rrepo.save(robj);
		}
		
		//update current list
		
		return ResponseEntity.ok(new MessageResponse("Menu updated Successfully!"));
		
	}

	@Override
	public List<Map<String, Object>> getMasterMenus(Integer role_id) {
		return rrepo.getMasterMenuList(role_id);
	}

	@Override
	public List<Map<String, Object>> getRoleMenus(int user_id, String role) {
		
		Integer hospital_id=urepo.getHospitalIdByUserId(user_id);
		
		if(hospital_id==null) {
		 return Collections.emptyList();
		}
		System.out.print("hospital_id:"+hospital_id+" role:"+role);
		
		return rrepo.getRoleMenu(hospital_id, role);
	}

	@Override
	public List<Map<String, Object>> getUpdatedMenu(int role_id, int hospital_id) {
		return rrepo.getUpdatedMenu(hospital_id, role_id);
	}
	
	@Override
	public ResponseEntity<?> updateUserMenus(UserMenuDTO mobj) {

	    String currentdatetime = Dateformat.getCurrentDatetime();
	    umrepo.deleteByUserId(mobj.getUser_id());
	    for(Map<String,Object> p : mobj.getMenus()) {
	        UserMenu uobj = new UserMenu();
	        uobj.setUser_id(mobj.getUser_id());
	        uobj.setMenu_id(Integer.parseInt(p.get("id").toString()));	                	                        
	        uobj.setCreated_date(currentdatetime);
	        uobj.setIs_active(true);

	        umrepo.save(uobj);
	    }

	    return ResponseEntity.ok( new MessageResponse("User Menu Updated Successfully!"));	           	                   
	}
	
	@Override
	public List<Map<String,Object>> getUserMenus(Integer user_id) {	        
	    return umrepo.getUserMenus(user_id);
	}
	
	@Override
	public List<Map<String,Object>> getUpdatedUserMenu(Integer user_id) {	        
	    return umrepo.getUpdatedUserMenu(user_id);
	}

}
