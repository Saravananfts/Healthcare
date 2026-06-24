package com.HealthCare.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.SessionDTO;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.AppointmentMode;
import com.HealthCare.model.HospitalSessions;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.HospitalSessionsRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.SessionService;



@Service
public class SessionServiceImpl implements SessionService{

	@Autowired
	HospitalSessionsRepository hrepo;
	
	@Autowired
	UserRepository urepo;
	
	@Autowired
	DoctorsRepository drepo;
	
	private static final Set<String> ALLOWED_SESSION_NAMES = new HashSet<>(
			Arrays.asList("MORNING", "AFTERNOON", "EVENING", "NIGHT"));

	private String normalizeApDate(String apDate) {
		if (apDate == null) return null;
		String v = apDate.trim();
		if (v.isEmpty()) return null;
		DateTimeFormatter out = DateTimeFormatter.ISO_LOCAL_DATE; // yyyy-MM-dd
		DateTimeFormatter[] in = new DateTimeFormatter[] {
				DateTimeFormatter.ISO_LOCAL_DATE,
				DateTimeFormatter.ofPattern("dd/MM/yyyy"),
				DateTimeFormatter.ofPattern("dd-MM-yyyy")
		};
		for (DateTimeFormatter fmt : in) {
			try {
				LocalDate d = LocalDate.parse(v, fmt);
				return d.format(out);
			} catch (DateTimeParseException ignore) {
			}
		}
		return v;
	}
	
	private String normalizeSessionName(String sessionName) {
		if (sessionName == null) {
			return null;
		}
		String normalized = sessionName.trim().replaceAll("\\s+", " ").toUpperCase();
		return normalized.isEmpty() ? null : normalized;
	}
	private static final Map<String, int[]> SESSION_TIME_RANGES = new HashMap<>();
	static {
	    SESSION_TIME_RANGES.put("MORNING",   new int[]{5, 12});  // 05:00 - 11:59
	    SESSION_TIME_RANGES.put("AFTERNOON", new int[]{12, 17}); // 12:00 - 16:59
	    SESSION_TIME_RANGES.put("EVENING",   new int[]{17, 21}); // 17:00 - 20:59
	    SESSION_TIME_RANGES.put("NIGHT",     new int[]{21, 5});  // 21:00 - 04:59 (wraps midnight)
	}

	private boolean isSessionTimeMatching(String sessionName, String sessionStart) {
	    try {
	        LocalTime start = LocalTime.parse(sessionStart); // expects "HH:mm:ss"
	        int hour = start.getHour();
	        int[] range = SESSION_TIME_RANGES.get(sessionName);
	        if (range == null) {
	            return true; // shouldn't happen, sessionName already validated against ALLOWED_SESSION_NAMES
	        }
	        int startHour = range[0];
	        int endHour = range[1];
	        if (startHour < endHour) {
	            return hour >= startHour && hour < endHour;
	        } else {
	            // NIGHT case - wraps past midnight
	            return hour >= startHour || hour < endHour;
	        }
	    } catch (Exception e) {
	        // If parsing fails here, let it fall through - format issues will surface elsewhere
	        return true;
	    }
	}
	// NEW: builds a human-readable "HH:00:00 - HH:00:00" string for the error message
	private String getExpectedTimeRangeText(String sessionName) {
	    int[] range = SESSION_TIME_RANGES.get(sessionName);
	    if (range == null) {
	        return "";
	    }
	    String startStr = String.format("%02d:00:00", range[0]);
	    String endStr = String.format("%02d:59:59", (range[1] == 0 ? 23 : range[1] - 1));
	    return startStr + " - " + endStr;
	}
	
	@Override
	public ResponseEntity<?> update(SessionDTO sdto) {
		
		try {
			String currentdatetime = Dateformat.getCurrentDatetime();

			String normalizedSessionName = normalizeSessionName(sdto.getSession_name());

			if (normalizedSessionName == null) {
				return ResponseEntity.badRequest().body(new MessageResponse("Session name is required"));
			}
			if (!ALLOWED_SESSION_NAMES.contains(normalizedSessionName)) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Session name must be one of: MORNING, AFTERNOON, EVENING, NIGHT"));
			}
			if (sdto.getSession_start() == null || sdto.getSession_start().trim().isEmpty()) {
				return ResponseEntity.badRequest().body(new MessageResponse("Session start time is required"));
			}
			if (sdto.getSession_end() == null || sdto.getSession_end().trim().isEmpty()) {
				return ResponseEntity.badRequest().body(new MessageResponse("Session end time is required"));
			}
			if (sdto.getSession_start().compareTo(sdto.getSession_end()) >= 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Session end time must be greater than start time"));
			}
			// NEW: enforce session_name matches the actual time window
			if (!isSessionTimeMatching(normalizedSessionName, sdto.getSession_start())) {
			    String expectedRange = getExpectedTimeRangeText(normalizedSessionName);
			    return ResponseEntity.badRequest().body(new MessageResponse(
			        normalizedSessionName + " session must start between " + expectedRange
			        + ", but the given start time was " + sdto.getSession_start()));
			}
			sdto.setSession_name(normalizedSessionName);

			
			//get hospital_id by user_id
			
			Integer hospital_id=urepo.getHospitalIdByUserId(sdto.getUser_id());
			
			if(sdto.getDoctor_id()==0) {
				//check role if it is doctor then set his id bu user_id
				String role=urepo.getRoleNameByUserId(sdto.getUser_id());
				if(role.equals("ROLE_DOCTOR")) {
				sdto.setDoctor_id(drepo.getDoctorIdByUserId(sdto.getUser_id()));
				}
			}
			
//			if(hrepo.isSessionAvailable(sdto.getSession_name(), hospital_id)>0) {
			if(sdto.getId()>0) {
				
				int conflictCount = hrepo.getConflictCountExcludingId(hospital_id, sdto.getDoctor_id(),
						sdto.getSession_start(), sdto.getSession_end(), sdto.getId());
				if (conflictCount > 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Session Already Available for this Duration"));
				}
				
				//update
			
				hrepo.updateSession(sdto.getSession_name(),sdto.getDoctor_id(),sdto.getAppointment_mode(), sdto.getSession_start(), sdto.getSession_end(), sdto.getSlot_duration_minutes(), sdto.getMax_patients(), sdto.isIs_active(), sdto.getId());
				
				return ResponseEntity.ok(new MessageResponse("Session updated Successfully!"));
				
			}else {
				
				//check same session name avilable
				if(hrepo.isExistSessionName(hospital_id, sdto.getDoctor_id(), sdto.getSession_name())==0) {
					
					//check if already session created for that duration
					int conflict_count=hrepo.getConflictCount(hospital_id, sdto.getDoctor_id(), sdto.getSession_start(), sdto.getSession_end());
					
					if(conflict_count==0) {
						//create
						
						HospitalSessions h=new HospitalSessions();
						h.setHospital_id(hospital_id);
						h.setDoctor_id(sdto.getDoctor_id());
						h.setAppointment_mode(AppointmentMode.valueOf(sdto.getAppointment_mode()));
						h.setCreated_at(currentdatetime);
						h.setIs_active(true);
						h.setMax_patients(sdto.getMax_patients());
						h.setSession_start(sdto.getSession_start());
						h.setSession_end(sdto.getSession_end());
						h.setSession_name(sdto.getSession_name());
						h.setSlot_duration_minutes(sdto.getSlot_duration_minutes());
						
						hrepo.save(h);
						
						return ResponseEntity.ok(new MessageResponse("Session Created Successfully!"));
					}else {
						return ResponseEntity.badRequest().body(new MessageResponse("Session Already Avilable for this Duration"));
					}
					
				}else {
					return ResponseEntity.badRequest().body(new MessageResponse("Session Name Already Exist"));
				}
				
				
				
			}
		} catch (Exception e) {
			System.out.println("Exception at session create error:"+e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse("Session Create error:"+e.getMessage()));
		}
		
			
	}

	@Override
	public List<Map<String, Object>> getSessionsList(int user_id,int doctor_id) {
		
		Integer hospital_id=urepo.getHospitalIdByUserId(user_id);
		
		if(doctor_id==0) {
			//check role if it is doctor then set his id bu user_id
			String role=urepo.getRoleNameByUserId(user_id);
			if(role.equals("ROLE_DOCTOR")) {
			doctor_id=drepo.getDoctorIdByUserId(user_id);
			}
		}
		
		return hrepo.getSessionListByHospitalId(hospital_id,doctor_id);
	}

	@Override
	public List<Map<String, Object>> getAppointmentSessions(String ap_date,int user_id,int doctor_id) {
		List<Map<String, Object>> doctors=new ArrayList<>();
		List<Map<String, Object>> doc_appointments=new ArrayList<>();
		
		Integer hospital_id=urepo.getHospitalIdByUserId(user_id);
		ap_date = normalizeApDate(ap_date);
		try {
			
			//if doctor_id 0 , then take all active doctors in that hospital , else take that corresponding doctor
			if(doctor_id==0) {
				
				doctors=drepo.getDoctorsByHospitalId(hospital_id);
				
				for (Map<String, Object> map : doctors) {
					List<Map<String, Object>> appointments=new ArrayList<>();

					//get token/time based list 					
			        appointments=hrepo.getTokenTimeSessions(ap_date,hospital_id,Integer.parseInt(map.get("id").toString()));
					
					Map ap=new HashMap<>();
					ap.put("doctor_id", Integer.parseInt(map.get("id").toString()));
					ap.put("doctor_name",map.get("doctor_name").toString());
					ap.put("appointment", appointments);
					doc_appointments.add(ap);
					
				}
				
			}else {
				
				doctors=drepo.getDoctor(doctor_id);
				
				for (Map<String, Object> map : doctors) {
					
					List<Map<String, Object>> appointments=new ArrayList<>();

					//get token/time based list 					
			        appointments=hrepo.getTokenTimeSessions(ap_date,hospital_id,doctor_id);
										
			        Map ap=new HashMap<>();
					ap.put("doctor_id", doctor_id);
					ap.put("doctor_name",map.get("doctor_name").toString());
					ap.put("appointment", appointments);
					doc_appointments.add(ap);
					
				}
				
			}
			
			
			
			
		} catch (Exception e) {
			System.out.print("ERROR IN appointment list:"+e.getMessage());
		}
		return doc_appointments;
		
	}

	@Override
	public List<Map<String, Object>> getAppointedPatients(String ap_date, int user_id, int doctor_id,String slot_start,String slot_end) {
		Integer hospital_id=urepo.getHospitalIdByUserId(user_id);
		ap_date = normalizeApDate(ap_date);
		
			if(doctor_id==0) {
				//check role if it is doctor then set his id bu user_id
				String role=urepo.getRoleNameByUserId(user_id);
				if(role.equals("ROLE_DOCTOR")) {
					doctor_id=drepo.getDoctorIdByUserId(user_id);
				}
			}
			
			return hrepo.getAppointedPatients(ap_date, hospital_id, doctor_id, slot_start, slot_end);
		
	}

	/*@Override
	public List<Map<String, Object>> getCalendarAppointments(int user_id, String slot_start, String slot_end,
			int doctor_id) {
		
		 Integer hospital_id = urepo.getHospitalIdByUserId(user_id);
		 
		 System.out.println("Calender:"+hospital_id);
		    if (doctor_id == 0) {
		        String role = urepo.getRoleNameByUserId(user_id);
		        if ("ROLE_DOCTOR".equals(role)) {
		            doctor_id = drepo.getDoctorIdByUserId(user_id);
		        }
		    }
		
		 return hrepo.getCalendarAppointments(hospital_id, slot_start, slot_end, doctor_id);
	}*/
	

	 @Override
		    public List<Map<String, Object>> getCalendarAppointments(int user_id, String slot_start, String slot_end, int doctor_id) {
		 
		        Integer hospital_id = urepo.getHospitalIdByUserId(user_id);
		
		        if (doctor_id == 0) {
		            String role = urepo.getRoleNameByUserId(user_id);
		            if ("ROLE_DOCTOR".equals(role)) {
		                doctor_id = drepo.getDoctorIdByUserId(user_id);
		            }
		        }
		        
		        String startDate = normalizeApDate(slot_start);
		        String endDate = normalizeApDate(slot_end);
		 
		        List<Map<String, Object>> bookedRaw =
		        		hrepo.getCalendarAppointments(hospital_id, startDate, endDate, doctor_id);
		        
		        List<Map<String, Object>> calendarEvents = new ArrayList<>();
		        Set<String> bookedSlotKeys = new HashSet<>();
		        for (Map<String, Object> raw : bookedRaw) {
		        	if (raw == null) continue;
		        	Map<String, Object> e = new HashMap<>(raw); 
		        	e.put("type", "BOOKED");
		        	e.put("is_free", false);
		        	String key = slotKey(e.get("doctor_id"), e.get("visit_date"), e.get("slot_start"), e.get("slot_end"));
		        	if (key != null) bookedSlotKeys.add(key);
		        	calendarEvents.add(e);
		        }
		        
		        // Add OPEN (free) slots so UI can click-to-book from calendar view
		        try {
		        	addFreeSlotsToCalendarEvents(calendarEvents, bookedSlotKeys, hospital_id, doctor_id, startDate, endDate);
		        } catch (Exception e) {
		        	System.out.println("Calendar free slot generation error: " + e.getMessage());
		        }
		        
		        return calendarEvents;
		    }
		 
		 private void addFreeSlotsToCalendarEvents( List<Map<String, Object>> calendarEvents,
				 Set<String> bookedSlotKeys,int hospitalId,int doctorId, String startDate,String endDate) {
				 
			 if (startDate == null || endDate == null) {
				 return;
			 }
			 
			 LocalDate start;
			 LocalDate end;
			 try {
				 start = LocalDate.parse(startDate, DateTimeFormatter.ISO_LOCAL_DATE);
				 end = LocalDate.parse(endDate, DateTimeFormatter.ISO_LOCAL_DATE);
			 } catch (DateTimeParseException e) {
				 return;
			 }
			 if (end.isBefore(start)) {
				 return;
			 }
			
			 Map<Integer, String> doctorNamesById = resolveDoctorNamesById(hospitalId, doctorId);
			 
			 for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
				 String apDate = d.format(DateTimeFormatter.ISO_LOCAL_DATE);
				 
				 for (Map.Entry<Integer, String> entry : doctorNamesById.entrySet()) {
					 int docId = entry.getKey();
					 String docName = entry.getValue();
					 
					 List<Map<String, Object>> slots = hrepo.getTokenTimeSessions(apDate, hospitalId, docId);
					 for (Map<String, Object> slot : slots) {
						 Object bookingEnabledObj = slot.get("booking_enabled");
						 int bookingEnabled = bookingEnabledObj == null ? 0 : Integer.parseInt(bookingEnabledObj.toString());
						 
						 String status = slot.get("status") == null ? "" : slot.get("status").toString();
						 
						 String slotStart = slot.get("slot_start") == null ? null : slot.get("slot_start").toString();
						 String slotEnd = slot.get("slot_end") == null ? null : slot.get("slot_end").toString();
						 if (slotStart == null || slotEnd == null) continue;
						 
						 String key = slotKey(docId, apDate, slotStart, slotEnd);
						 if (key != null && bookedSlotKeys != null && bookedSlotKeys.contains(key)) continue;
						 
						 boolean isFree = bookingEnabled == 1 && "OPEN".equalsIgnoreCase(status);
						 String name = isFree ? "Available" : "Unavailable";
							 
						 Map<String, Object> free = new HashMap<>();
						
						 free.put("is_free", isFree);
						 free.put("doctor_id", docId);
						 free.put("doctor_name", docName);
						 free.put("token", null);
						 free.put("session_id", slot.get("session_id"));
						 free.put("appointment_type", slot.get("appointment_type"));
						 free.put("session_name", slot.get("session_name"));				 
						 free.put("slot_duration_minutes", slot.get("slot_duration_minutes"));
						 free.put("slot_start", slotStart);
						 free.put("slot_end", slotEnd);
						 free.put("visit_date", apDate);
						 
						 calendarEvents.add(free);
					 }
				 }
			 }
		 }

		 private String slotKey(Object doctorId, Object visitDate, Object slotStart, Object slotEnd) {
			 if (doctorId == null || visitDate == null || slotStart == null || slotEnd == null) return null;
			 return doctorId.toString() + "|" + visitDate.toString() + "|" + slotStart.toString() + "|" + slotEnd.toString();
		 }

		 private Map<Integer, String> resolveDoctorNamesById(int hospitalId, int doctorId) {
			 List<Map<String, Object>> doctors = (doctorId == 0)
					 ? drepo.getDoctorsByHospitalId(hospitalId)
					 : drepo.getDoctor(doctorId);
			 Map<Integer, String> doctorNamesById = new HashMap<>();
			 for (Map<String, Object> doctor : doctors) {
				 Object idObj = doctor.get("id");
				 if (idObj == null) continue;
				 int id = Integer.parseInt(idObj.toString());
				 doctorNamesById.put(id, doctor.get("doctor_name") == null ? "" : doctor.get("doctor_name").toString());
			 }
			 if (doctorNamesById.isEmpty() && doctorId != 0) {
				 doctorNamesById.put(doctorId, "");
			 }
			 return doctorNamesById;
		 }

	
	
}
