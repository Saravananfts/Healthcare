package com.HealthCare.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.ahocorasick.trie.Trie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HealthCare.DTO.DetectedEntity;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.MedicineMasterRepository;
import com.HealthCare.repository.PatientsRepository;

@Service
public class EntitySearchService {
	

	 private final Map<Integer, Trie> hospitalTrieCache = new ConcurrentHashMap<>();

	 private Map<Integer, Map<String, DetectedEntity>> hospitalKeywordMap = new ConcurrentHashMap<>();
	 
	    @Autowired
	    private DoctorsRepository doctorRepository; 

	    @Autowired
	    private MedicineMasterRepository medicineRepository;
	    
	    @Autowired
	    private PatientsRepository patientRepo;

	    public List<DetectedEntity> search(Integer hospitalId, String message) {

	        Trie trie = buildTrieForHospital(hospitalId);

	        Map<String, DetectedEntity> keywordMap =
	                hospitalKeywordMap.get(hospitalId);

	        return trie.parseText(message.toLowerCase())
	                .stream()
	                .map(e -> keywordMap.get(e.getKeyword()))
	                .distinct()
	                .collect(Collectors.toList());
	    }
	   
	    private Trie buildTrieForHospital(Integer hospitalId) {

	        Trie.TrieBuilder builder = Trie.builder()
	                .ignoreCase() 
	        		.onlyWholeWords()
	        	    .ignoreOverlaps(); 

	        Map<String, DetectedEntity> keywordMap = new HashMap<>();

	        // Doctors
	        doctorRepository.findByHospitalId(hospitalId)
	            .forEach(doc -> {

	                String name = doc.getFirst_name().trim().toLowerCase();

	                builder.addKeyword(name);

	                keywordMap.put(name,
	                        new DetectedEntity(name, "DOCTOR", doc.getId()));
	            });

	        // Medicines
	        medicineRepository.findByHospitalId(hospitalId)
	            .forEach(med -> {

	                String name = med.getMedicineName().trim().toLowerCase();

	                builder.addKeyword(name);

	                keywordMap.put(name,
	                        new DetectedEntity(name, "MEDICINE", med.getId()));
	            });
	        
	        //patients
	        patientRepo.findByHospitalId(hospitalId)
	        	.forEach(patient ->{
	        		
	        		String name=patient.getFisrtName().trim().toLowerCase();
	        		
	        		builder.addKeyword(name);
	        		
	        		keywordMap.put(name, new DetectedEntity(name,"PATIENT",patient.getId()));
	        		
	        	});

	        hospitalKeywordMap.put(hospitalId, keywordMap);

	        return builder.build();
	    }
}
