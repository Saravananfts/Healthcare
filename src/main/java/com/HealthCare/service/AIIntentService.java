package com.HealthCare.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.DetectedEntity;
import com.HealthCare.DTO.EntityData;
import com.HealthCare.DTO.IntentRequest;
import com.HealthCare.DTO.IntentResponse;
import com.HealthCare.model.AgentSessions;
import com.HealthCare.model.ConversationState;
import com.HealthCare.repository.AgentSessionsRepository;
import com.HealthCare.repository.UserRepository;

@Service
public class AIIntentService {

    @Autowired
    private EntitySearchService entitySearchService;

    @Autowired
    private IntentClassifierService classifierService;
    
    @Autowired
    private HealthQueryService healthService;
    
    @Autowired
    private AgentSessionsRepository sessionRepo;
    
    @Autowired
    UserRepository urepo;

    @Autowired(required = false)
    private OllamaService ollamaService;
    
    @Autowired
    private FuntionalUtil funcUtil;
	
	public IntentResponse process(IntentRequest request) {

		 String role = urepo.getRoleNameByUserId(request.getUser_id());
		 
		 EntityData ed=funcUtil.getHospitalIdDoctorIdByRoleUserId(role, request.getUser_id());
		
		 
		 // 2️⃣ Load or Create Agent Session
		    AgentSessions session = sessionRepo
		            .findByHospitalIdAndUserId(ed.getHospital_id(), request.getUser_id())
		            .orElseGet(() -> createNewSession(ed.getHospital_id(), request.getUser_id())); 

		    // 3️⃣ Expire session if idle > 15 mins 
		    if (session.getUpdated_at() != null &&
		            session.getUpdated_at()  
		                    .isBefore(LocalDateTime.now().minusMinutes(15))) {

		        session.setActive_doctor_id(0);
		        session.setActive_patient_id(0);
		        session.setActive_medicine_id(0);
		        session.setConversation_state("IDLE");
		    }
		 
		 
		 
		 List<DetectedEntity> entities =
                entitySearchService.search(
                        ed.getHospital_id(),
                        request.getMessage());
		 
		 // 5️⃣ Enrich entities using session memory
		    if (entities.isEmpty() && session.getActive_doctor_id() != 0) {

		        entities = new ArrayList<>();
		        
		        
		        //enable if maintain session hide to avoid showing wrong details 27-02-2026 
//		        entities.add(new DetectedEntity(
//		                "doctor",
//		                "DOCTOR",
//		                session.getActive_doctor_id()
//		        ));
		    }
 
//        IntentType intent =
//                classifierService.classify(
//                        request.getMessage(), 
//                        entities);
         
        IntentResponse intent_responce=classifierService.classify(request.getMessage(), entities,role,request.getUser_id());
        
        if(intent_responce.getIntent().equalsIgnoreCase("UNKNOWN")) {
        	 intent_responce=healthService.handleGeneralHealthQuery(request.getMessage(), session);
        }
        
     // 7️⃣ Update session memory
        updateSessionMemory(session, entities);

        session.setUpdated_at(LocalDateTime.now());
        sessionRepo.save(session);

        
        
//        if (intent == IntentType.UNKNOWN && ollamaService != null) {
//        	System.out.println("Intent unknown");
////            return ollamaService.askAI(request);
//        }

        return intent_responce;
    }
	
	private AgentSessions createNewSession(Integer hospitalId, Integer userId) {

		AgentSessions session = new AgentSessions();
	    session.setHospitalId(hospitalId);
	    session.setUserId(userId); 
	    session.setConversation_state(ConversationState.valueOf("IDLE").toString());  
	    session.setUpdated_at(LocalDateTime.now());

	    return session;
	}
	
	private void updateSessionMemory(AgentSessions session,
            List<DetectedEntity> entities) {

		entities.stream()
		.filter(e -> "DOCTOR".equals(e.getType()))
		.findFirst()
		.ifPresent(doc -> {
			session.setActive_doctor_id(doc.getId());
		    session.setConversation_state(ConversationState.valueOf("DOCTOR_SELECTED").toString()); 
		}); 

		entities.stream()
		.filter(e -> "PATIENT".equals(e.getType()))
		.findFirst()
		.ifPresent(p -> {
			session.setActive_patient_id(p.getId());
		    session.setConversation_state(ConversationState.valueOf("PATIENT_SELECTED").toString()); 
		});

		entities.stream()
		.filter(e -> "MEDICINE".equals(e.getType()))
		.findFirst()
		.ifPresent(m -> {
		session.setActive_medicine_id(m.getId());
	    session.setConversation_state(ConversationState.valueOf("MEDICINE_SELECTED").toString()); 
		});
	}
	
}
