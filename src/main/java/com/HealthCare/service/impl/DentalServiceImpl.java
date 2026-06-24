package com.HealthCare.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.beans.factory.annotation.Autowired;

import com.HealthCare.DTO.DentalProcedureDTO;
import com.HealthCare.DTO.DentalProcedureRecordDTO;
import com.HealthCare.DTO.EncounterDTO;
import com.HealthCare.DTO.EntityData;
import com.HealthCare.DTO.PricingDTO;
import com.HealthCare.DTO.TeethInfo;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.BillItems;
import com.HealthCare.model.Billing;
import com.HealthCare.model.DentalProcedure;
import com.HealthCare.model.DentalToothMaster;
import com.HealthCare.model.FStatus;
import com.HealthCare.model.PStatus;
import com.HealthCare.model.PatientEncounter;
import com.HealthCare.model.PatientProcedures;
import com.HealthCare.model.PatientToothProcedures;
import com.HealthCare.repository.BillItemsRepository;
import com.HealthCare.repository.BillingRepository;
import com.HealthCare.repository.DentalProcedureRepository;
import com.HealthCare.repository.DentalToothMasterRepository;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.LabOrdersRepository;
import com.HealthCare.repository.PatientEncounterRepository;
import com.HealthCare.repository.PatientProceduresRepository;
import com.HealthCare.repository.PatientToothProceduresRepository;
import com.HealthCare.repository.PatientsRepository;
import com.HealthCare.repository.ProcedurePricingRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.DentalService;
import com.HealthCare.service.FuntionalUtil;

@Service
public class DentalServiceImpl implements DentalService {

	@Autowired
	private PatientToothProceduresRepository ptprepo;
	
	@Autowired
	private PatientEncounterRepository penrepo;
	
	@Autowired
	private PatientProceduresRepository pprepo;
	
	@Autowired
	private BillItemsRepository birepo;
	
	@Autowired
	private BillingRepository brepo;
	
	@Autowired
	private ProcedurePricingRepository pprrepo;
	
	@Autowired
	LabOrdersRepository lorepo;
	
	@Autowired
	FuntionalUtil funcUtil;
	
	
	private final UserRepository userRepository;
	private final PatientsRepository patientsRepository;
	private final DoctorsRepository doctorsRepository;
	private final DentalProcedureRepository procedureRepo;
	private final DentalToothMasterRepository toothMasterRepo;
	public DentalServiceImpl(
			UserRepository userRepository,
			PatientsRepository patientsRepository,
			DoctorsRepository doctorsRepository,
			DentalProcedureRepository procedureRepo,
			DentalToothMasterRepository toothMasterRepo) {
		this.userRepository = userRepository;
		this.patientsRepository = patientsRepository;
		this.doctorsRepository = doctorsRepository;
		this.procedureRepo = procedureRepo;
		this.toothMasterRepo = toothMasterRepo;
	}

	private Integer resolveHospitalId(int userId) {
		return userRepository.getHospitalIdByUserId(userId);
	}

	private String nowString() {
		return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
	}
	
	private ResponseEntity<?> bad(String msg) {
		return ResponseEntity.badRequest().body(new MessageResponse(msg));
	}

	@Override
	public List<Map<String, Object>> getProcedures(int user_id) {
		return procedureRepo.getProcedures();
	}

	@Override
	public ResponseEntity<?> getTeeth(int patient_id) {
		if (patient_id <= 0) return bad("patient_id is required");
		Integer patientHospital = patientsRepository.getHospitalId(patient_id);
		if (patientHospital == null) return bad("Invalid patient_id");
		try {
			return ResponseEntity.ok(toothMasterRepo.getTeethWithComplaintFlag(patient_id));
		} catch (Exception e) {
			return bad("Teeth list failed: " + e.getMessage());
		}
	}

	@Override
	@Transactional
	public ResponseEntity<?> createProcedure(DentalProcedureDTO dto) {
		Integer hospitalId = resolveHospitalId(dto.getUser_id());
		if (hospitalId == null) return ResponseEntity.badRequest().body(new MessageResponse("Invalid user_id"));

		if (dto.getProcedure_name() == null || dto.getProcedure_name().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(new MessageResponse("procedure_name is required"));
		}

		DentalProcedure p = new DentalProcedure();
		p.setHospital_id(hospitalId);
		p.setProcedure_name(dto.getProcedure_name().trim());
		p.setProcedure_code(dto.getProcedure_code());
		p.setDefault_cost(dto.getDefault_cost());
		p.setIs_active(dto.isIs_active());
		p.setCreated_at(nowString());
		p.setUpdated_at(nowString());
		procedureRepo.save(p);
		return ResponseEntity.ok(new MessageResponse("Procedure created"));
	}

	@Override
	@Transactional
	public ResponseEntity<?> recordToothProcedure(EncounterDTO dto) {
		if (dto.getPatient_id() <= 0) return bad("patient_id is required");
		if (dto.getDoctor_id() <= 0) return bad("doctor_id is required (doctors.id)");

		Integer patientHospital = patientsRepository.getHospitalId(dto.getPatient_id());

		Integer doctorHospital = doctorsRepository.getHospitalIdById(dto.getDoctor_id());

		EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId("ROLE_DOCTOR", dto.getDoctor_id());
		
		dto.setDoctor_id(ed.getDoctor_id());

		String currentdatetime = Dateformat.getCurrentDatetime();
		if(dto.getId()==0) {
//			if(penrepo.isEncounterOpen(dto.getPatient_id(), dto.getDoctor_id(), dto.getIssue())!=0) {
				//insert in patient_encounter
				PatientEncounter penc=new PatientEncounter();
				penc.setPatient_id(dto.getPatient_id());
				penc.setDoctor_id(dto.getDoctor_id());
				penc.setChief_complaint(dto.getIssue());
				penc.setEncounter_date(currentdatetime);
				penrepo.save(penc);
				
				
				for(DentalProcedureRecordDTO dobj:dto.getProcedures()) {
					double final_amount=0;
					//billing
					Billing billing=brepo.getBillingByPatientIdUnpaid(dto.getPatient_id());
					if(birepo.isBillAdded(billing.getId(), dobj.getProcedure_id())==0) {
						
					 final_amount=pprrepo.getFinalAmount(dto.getDoctor_id(),dobj.getProcedure_id());
			        
//			        Double total = birepo.getTotalAmountByBillingId(billing.getId());
			        
//			        // Update billing
//			        billing.setAmount(total);
//			        billing.setTax(0.0);
//			        brepo.save(billing);
					}
					
					
					 PatientProcedures pp = (dobj.getId() > 0)
			                    ? pprepo.findById(dobj.getId())
			                        .orElseThrow(() -> new RuntimeException("Procedure not found"))
			                    : new PatientProcedures();
					pp.setEncounter_id(penc.getId());
					pp.setPatient_id(dto.getPatient_id());
					pp.setDoctor_id(dto.getDoctor_id());
					pp.setProcedure_id(dobj.getProcedure_id());
					pp.setPlanned_date(dobj.getPlanned_date());
					pp.setCompleted_date(dobj.getCompleted_date());
					pp.setNotes(dto.getIssue());
					pp.setAdvice(dobj.getAdvice());
					pp.setIs_closed(false);
					pp.setTotal_amount(final_amount);
					pprepo.save(pp);
					
					if(birepo.isBillAdded(billing.getId(), dobj.getProcedure_id())==0) {
						
						BillItems item = new BillItems();
				        item.setBillingId(billing.getId());
				        item.setProcedureId(pp.getId());
				        item.setAmount(final_amount);
				        birepo.save(item);
				        
				   }
					
			
					try {
						System.out.println("size:"+dobj.getTeeth_info().size());
						//process teeth_list
						for(TeethInfo tobj:dobj.getTeeth_info()) {
							PatientToothProcedures ptp=new PatientToothProcedures();
							ptp.setDental_procedure_id(dobj.getProcedure_id());
							ptp.setEncounter_id(penc.getId());
							ptp.setPatient_id(dto.getPatient_id());
							ptp.setProcedure_id(pp.getId());	
							ptp.setTooth_id(tobj.getTeeth_id());
							ptp.setIs_active(true);
							try {
								ptprepo.save(ptp);
							} catch (DataIntegrityViolationException ex) {
								 return ResponseEntity.badRequest().body("Duplicate entry: Procedure already exists for this tooth on this Encounter , Create New Encounter");
							}catch (Exception ex) {
							    return ResponseEntity.badRequest().body("Something went wrong");
							}
						}
						//  Move response outside loop
						return ResponseEntity.ok(new MessageResponse("Procedure processed successfully"));
							
					} catch (Exception e) {
						System.out.println("Exception at procedure save:"+e.getMessage());
						return bad("Failed to record procedure (constraint violation)");
					}
				}
//			}
		
			}else {
				
				for(DentalProcedureRecordDTO dobj:dto.getProcedures()) {
					double final_amount=0;
					//billing
					Billing billing=brepo.getBillingByPatientIdUnpaid(dto.getPatient_id());
					
					//check already procedure added in billitems
					if(birepo.isBillAdded(billing.getId(), dobj.getProcedure_id())==0) {
					   final_amount=pprrepo.getFinalAmount(dto.getDoctor_id(),dobj.getProcedure_id());
				        
//				        Double total = birepo.getTotalAmountByBillingId(billing.getId());
				        
				        // Update billing
//				        billing.setAmount(total);
//				        billing.setTax(0.0);
//				        brepo.save(billing);
					}
					
					 PatientProcedures pp = (dobj.getId() > 0)
			                    ? pprepo.findById(dobj.getId())
			                        .orElseThrow(() -> new RuntimeException("Procedure not found"))
			                    : new PatientProcedures();
				pp.setEncounter_id(dto.getId());
				pp.setPatient_id(dto.getPatient_id());
				pp.setDoctor_id(dto.getDoctor_id());
				pp.setProcedure_id(dobj.getProcedure_id());
				pp.setPlanned_date(dobj.getPlanned_date());
				pp.setCompleted_date(dobj.getCompleted_date());
				pp.setNotes(dto.getIssue());
				pp.setAdvice(dobj.getAdvice());
				pp.setIs_closed(dobj.isIs_closed());
				pp.setTotal_amount(final_amount);

				pprepo.save(pp);
				
				if(birepo.isBillAdded(billing.getId(), dobj.getProcedure_id())==0) {
					
					BillItems item = new BillItems();
			        item.setBillingId(billing.getId());
			        item.setProcedureId(pp.getId());
			        item.setAmount(final_amount);
			        birepo.save(item);
			        
			   }
				
				
				
				for (TeethInfo tobj : dobj.getTeeth_info()) {
			    PatientToothProcedures ptp; 
//			    if(tobj.getId()!=0) {
			    			ptp = ptprepo.findById(tobj.getId())
			                .orElseThrow(() -> new RuntimeException("Record not found"));
			    	        // update only required fields
			    	        ptp.setProcedure_id(pp.getId());
			    	        ptp.setTooth_id(tobj.getTeeth_id());
//			    	        ptp.setId(tobj.getId());	
							ptp.setDental_procedure_id(dobj.getProcedure_id());
							try {
								ptprepo.save(ptp);
							} catch (DataIntegrityViolationException ex) {
								 return ResponseEntity.badRequest().body("Duplicate entry: Procedure already exists for this tooth on this Encounter , Create New Encounter");
							}catch (Exception ex) {
							    return ResponseEntity.badRequest().body("Something went wrong");
							}

//			    }
			    }
			}
		}
		return ResponseEntity.ok(new MessageResponse("Procedure processed successfully"));


	}

	@Override
	public List<Map<String, Object>> getProcedureHistory(int patient_id,int encounter_id) {
		return pprepo.getPatientProceduresByEncounter(patient_id,encounter_id);
	}

	@Override
	public Map<String, Object> getEncounterObj(int patient_id,int encounter_id) {
		
		Map<String, Object> enobj = new HashMap<>();		
		// get encounter
		PatientEncounter pe = penrepo.getPatientEncounter(patient_id, encounter_id);

		if (pe != null) {

		    enobj.put("id", pe.getId());
		    enobj.put("patient_id", pe.getPatient_id());
		    enobj.put("doctor_id", pe.getDoctor_id());
		    enobj.put("issue", pe.getChief_complaint());
		    enobj.put("is_closed", pe.isStatus());

		    // procedures list
		    List<Map<String, Object>> proceduresList = new ArrayList<>();

		    List<PatientProcedures> pp = pprepo.getPatientProcedures(encounter_id, patient_id);

		    for (PatientProcedures pobj : pp) {

		        Map<String, Object> procMap = new HashMap<>();
		        procMap.put("id", pobj.getId());
		        procMap.put("procedure_id", pobj.getProcedure_id());
		        procMap.put("planned_date", pobj.getPlanned_date());
		        procMap.put("completed_date", pobj.getCompleted_date());
		        procMap.put("advice", pobj.getAdvice());
		        procMap.put("is_closed", pobj.isIs_closed());

		        // teeth list
		        List<Map<String, Object>> teethList = new ArrayList<>();

		        List<PatientToothProcedures> tt = ptprepo.getPatientToothProcedures(patient_id, pobj.getId());

		        for (PatientToothProcedures ptp : tt) {

		            Map<String, Object> toothMap = new HashMap<>();

		            toothMap.put("id", ptp.getId());
		            toothMap.put("teeth_id", ptp.getTooth_id());
		            toothMap.put("teeth_notes", pobj.getNotes());
		            
		            DentalToothMaster dm=toothMasterRepo.getTeethMaster(ptp.getTooth_id());
		            
		            toothMap.put("tooth_no", dm.getTooth_no());
		            
		            toothMap.put("name", dm.getName());
		            
		            teethList.add(toothMap);
		        }

		        procMap.put("teeth_info", teethList);

		        proceduresList.add(procMap);
		    }

		    enobj.put("procedures", proceduresList);
		}
		
		// TODO Auto-generated method stub
		return enobj;
	}

	@Override
	public List<Map<String, Object>> getEncounters(int patient_id) {
		return penrepo.getPatientEncounters(patient_id);
	}

	@Override
	public List<Map<String, Object>> getPricing(int user_id,String role) {
		
		EntityData d=funcUtil.getHospitalIdDoctorIdByRoleUserId("ROLE_DOCTOR", user_id);
		
		return pprrepo.getProcedurePricingByDoctorId(d.getDoctor_id());
	}

	@Override
	public ResponseEntity<?> updatePricing(PricingDTO pdto) {
						
		double final_amount=pdto.getBase_cost()+(pdto.getBase_cost()*pdto.getGst_percent()/100);
		
		pprrepo.updatePricingById(pdto.getBase_cost(), pdto.getGst_percent(),final_amount, pdto.getId());
		
		return ResponseEntity.ok(new MessageResponse("Pricing Updated"));

	}

	@Override
	public List<Map<String, Object>> getAllProcedures(int patient_id) {

	    List<Map<String, Object>> dbProcedures =
	            procedureRepo.getProceduresByPatientId(patient_id);

	    List<Map<String, Object>> finalList = new ArrayList<>();

	    for (Map<String, Object> proc : dbProcedures) {

	        // Convert immutable map to mutable map
	        Map<String, Object> procedure = new HashMap<>(proc);

	        int procedureId =
	                Integer.parseInt(procedure.get("id").toString());
	        
	        double pr_amount=Double.parseDouble(procedure.get("total_amount").toString());
	        boolean is_paid_pro=Boolean.parseBoolean(procedure.get("is_paid").toString());

	        List<Map<String, Object>> orderInfo =
	                lorepo.getLabOrdersByProcedureId(procedureId);
	        
	        double selling_price=0;
	        boolean is_paid=false;

	     // calculate amount
	        for (Map<String, Object> order : orderInfo) {

	            if(order.get("total_amount") != null) {

	                selling_price = selling_price +
	                        Double.parseDouble(order.get("total_amount").toString());
	                is_paid=Boolean.parseBoolean(order.get("is_paid").toString());
	            }
	        }

	        // create bill object
	        Map<String, Object> bill = new HashMap<>();

	        if(!is_paid_pro) {
		        selling_price=selling_price+pr_amount;
	        }
	        
	        bill.put("amount", selling_price);
	        bill.put("total_orders", orderInfo.size());
	        bill.put("is_paid", is_paid);
	        
	        
	        procedure.put("order_bill_info", bill);
	        
	        procedure.put("order_info", orderInfo);

	        finalList.add(procedure);
	    }

	    return finalList;
	}
	
//	public List<Map<String, Object>> getAllProcedures(int patient_id) {
//
//	    List<Map<String, Object>> procedureList =
//	            procedureRepo.getProceduresByPatientId(patient_id);
//
//	    for (Map<String, Object> procedure : procedureList) {
//
//	        int procedureId = Integer.parseInt(procedure.get("id").toString());
//
//	        List<Map<String, Object>> orderInfo =
//	                lorepo.getLabOrdersByProcedureId(procedureId);
//
//	        procedure.put("order_info", orderInfo);
//	    }
//
//	    return procedureList;
//	}

	@Override
	public List<Map<String, Object>> getTeethProcedures(int patient_id, int teeth_id) {
		
		return procedureRepo.getTeethProceduresByPatientId(patient_id, teeth_id);
		
	}

	@Override
	public ResponseEntity<?> updateProcedure(int id, int patient_id, String status, String planned_date,
			String completed_date) {
		  if (id <= 0) {
		        return ResponseEntity.badRequest().body(new MessageResponse("procedureRecordId is required"));
		    }

		    if (patient_id <= 0) {
		        return ResponseEntity.badRequest().body(new MessageResponse("patient_id is required"));
		    }

		    if (status == null || status.trim().isEmpty()) {
		        return ResponseEntity.badRequest().body(new MessageResponse("status is required"));
		    }

		    String normalized = status.trim().toUpperCase(Locale.ROOT);

		    try {
		        PStatus.valueOf(normalized);
		    } catch (IllegalArgumentException e) {
		        return ResponseEntity.badRequest()
		                .body(new MessageResponse("Invalid status. Use PLANNED, IN_PROGRESS, COMPLETED, CANCELLED"));
		    }

		     String completeddate="";
		    
//		    if ("COMPLETED".equals(normalized)) {
//		    	completeddate = Dateformat.getCurrentDatetime();
//
//		    }

		    int updated = pprepo.updateProcedureStatus(id, patient_id, normalized, planned_date, completed_date);

		    if (updated == 0) {
		        return ResponseEntity.badRequest()
		                .body(new MessageResponse("No matching record found for given id and patient_id"));
		    }

		    return ResponseEntity.ok(new MessageResponse("Status updated successfully"));
	}

	@Override
	public List<Map<String, Object>> getEncounterDetailsListByPatientId(int patientId) {
		
		List<Map<String, Object>> headers = penrepo.getEncounterHeadersByPatientId(patientId);
		List<Map<String, Object>> encounters = new ArrayList<>();
		for (Map<String, Object> header : headers) {
			Object idObj = header.get("encounter_id"); 
			int encounterId = (idObj instanceof Number) ? ((Number) idObj).intValue()
					: Integer.parseInt(idObj.toString());

			Map<String, Object> one = new HashMap<>();
			one.put("encounter", header);
			one.put("tooth_chart", penrepo.getEncounterToothChart(encounterId));  
			one.put("procedures", penrepo.getEncounterProcedures(encounterId));
			encounters.add(one);
		}

		return encounters;
	}
}
