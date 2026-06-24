package com.HealthCare.service.impl;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.HospitalsDTO;
import com.HealthCare.DTO.TemplateDTO;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.MedicineMaster;
import com.HealthCare.model.PrescriptionTemplate;
import com.HealthCare.model.PrescriptionTemplateMedicines;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.MedicalRecordsRepository;
import com.HealthCare.repository.MedicineMasterRepository;
import com.HealthCare.repository.PrescriptionTemplateMedicinesRepository;
import com.HealthCare.repository.PrescriptionTemplateRepository;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.TemplateService;

@Service
public class TemplateServiceImpl implements TemplateService{

	@Autowired
	MedicineMasterRepository mmrepo;
	
	@Autowired
	MedicalRecordsRepository mrrepo;
	
	@Autowired
	DoctorsRepository drepo;
	
	@Autowired
	PrescriptionTemplateRepository ptrepo;
	
	@Autowired
	PrescriptionTemplateMedicinesRepository ptmrepo;
	
	
	@Override 
	public ResponseEntity<?> createTemplate(TemplateDTO tdto) {
		
		String currentdatetime = Dateformat.getCurrentDatetime();
		PrescriptionTemplate pt=new PrescriptionTemplate();
		
		//save template
		try {
			System.out.println("in service");
			pt.setTemplate_name(tdto.getTemplate_name());
			pt.setDescription(tdto.getDescription());
			pt.setCreated_date(currentdatetime);
			pt.setDoctor_id(drepo.getDoctorIdByUserId(tdto.getUser_id()));
			pt.setIs_active(true);
		
			ptrepo.save(pt);
		} catch (Exception e) {
			System.out.print("Exception at save temp:"+e.getMessage());
		}
		
		Integer hospital_id=drepo.getProfileRequestByUserId(tdto.getUser_id()).getHospitalId();
		
		for (Map<String, Object> p : tdto.getMedications()) {
			
			MedicineMaster mobj = new MedicineMaster();
			    mobj.setMedicineName((String) p.get("name"));
			    mobj.setStrength((String) p.get("dosage"));
			    mobj.setHospitalId(hospital_id);
				//insert into medicine_master
			    MedicineMaster m=new MedicineMaster();
			    try {
			    	try {
			    		  if(mmrepo.existsByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id)) {			    			
			    			  MedicineMaster mi=mmrepo.getMedicineByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id);
			    			  m.setId(mi.getId());
			    			  m.setStrength(mi.getStrength());
			    		  }else {
					    		m=mmrepo.save(mobj);
			    		  }			    	
					} catch (Exception e) {
						System.out.print("Exception at save:"+e.getMessage());
					}
			
			    	PrescriptionTemplateMedicines pm=new PrescriptionTemplateMedicines();
			    	
			    	try {
			    		
			    		pm.setTemplateId(pt.getId());
					} catch (Exception e) {
						System.out.print("Exception at Template Id:"+e.getMessage());
					}
			    	pm.setMedicine_id(m.getId());
			    	pm.setDosage(m.getStrength());
			    	pm.setTiming(p.get("timing").toString());
			    	pm.setInstructions(p.get("frequency").toString());
			    	pm.setDuration_days(Integer.parseInt(p.get("duration").toString()));
			    	
			    	ptmrepo.save(pm);
			    	
		    	
			    }catch(Exception e) {
			    	System.out.print("Exception at save ptm:"+e.getMessage());
			    }
		    	
		}
		return ResponseEntity.ok(new MessageResponse("Template Added successfully!"));
	}

	@Override
	public ResponseEntity<?> updateTemplate(TemplateDTO tdto) {
		String currentdatetime = Dateformat.getCurrentDatetime();
		PrescriptionTemplate pt=new PrescriptionTemplate();
		
		Integer hospital_id=drepo.getProfileRequestByUserId(tdto.getUser_id()).getHospitalId();
		
		//save template
		try {
			ptrepo.updateTemplate(tdto.getTemplate_name(), tdto.getDescription(), tdto.isIs_active(),currentdatetime,tdto.getId());
		} catch (Exception e) {
			System.out.print("Exception at update temp:"+e.getMessage());
		}
		
		ptmrepo.deleteByTemplateId(tdto.getId());
		for (Map<String, Object> p : tdto.getMedications()) {
			
			MedicineMaster mobj = new MedicineMaster();
			    mobj.setMedicineName((String) p.get("name"));
			    mobj.setStrength((String) p.get("dosage"));
			    mobj.setHospitalId(hospital_id);
			    
				//insert into medicine_master
			    MedicineMaster m=new MedicineMaster();
			    try {
			    	try {
			    		  if(mmrepo.existsByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id)) {			    			
			    			  MedicineMaster mi=mmrepo.getMedicineByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id);
			    			  m.setId(mi.getId());
			    			  m.setStrength(mi.getStrength());
			    		  }else {
					    		m=mmrepo.save(mobj);
					    		 MedicineMaster mi=mmrepo.getMedicineByMedicineNameAndHospitalId(mobj.getMedicineName(),hospital_id);
				    			  m.setId(mi.getId());
				    			  m.setStrength(mi.getStrength());
				    			  System.out.print("Exception at medicine id:"+m.getId());
			    		  }			    	
					} catch (Exception e) {
						System.out.print("Exception at save:"+e.getMessage());
					}
			
			    	PrescriptionTemplateMedicines pm=new PrescriptionTemplateMedicines();
			    	
			    	try {
			    		
			    		pm.setTemplateId(tdto.getId());
					} catch (Exception e) {
						System.out.print("Exception at Template Id:"+e.getMessage());
					}
			    	pm.setMedicine_id(m.getId());
			    	pm.setDosage(m.getStrength());
			    	pm.setTiming(p.get("timing").toString());
			    	pm.setInstructions(p.get("frequency").toString());
			    	pm.setDuration_days(Integer.parseInt(p.get("duration").toString()));
			    	
			    	ptmrepo.save(pm);
			    	
		    	
			    }catch(Exception e) {
			    	System.out.print("Exception at save ptm:"+e.getMessage());
			    }
		    	
		}
		return ResponseEntity.ok(new MessageResponse("Template Updated successfully!"));
	}

	@Override
	public List<Map<String, Object>> getTemplate(int user_id) {
		Integer doctor_id = drepo.getDoctorIdByUserId(user_id);
		if (doctor_id == null || doctor_id.intValue() <= 0) {
			// user_id is not mapped to a doctor profile; return empty instead of 500 (NPE).
			return java.util.Collections.emptyList();
		}
		return ptrepo.getTemplateListByDoctorId(doctor_id.intValue());
		
	}

	@Override
	public List<Map<String, Object>> getActiveTemplateList(int user_id) {
		Integer doctor_id = drepo.getDoctorIdByUserId(user_id);
		if (doctor_id == null || doctor_id.intValue() <= 0) {
			// user_id is not mapped to a doctor profile; return empty instead of 500 (NPE).
			return java.util.Collections.emptyList();
		}
		return ptrepo.getActiveTemplateList(doctor_id.intValue());
		
	}
	
	

	@Override
	public List<Map<String, Object>> getMedications(int template_id) {
		
		return ptmrepo.getMedicinesByTemplateId(template_id);
		
	}
	
	
	

}
