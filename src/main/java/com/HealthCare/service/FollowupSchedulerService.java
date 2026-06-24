package com.HealthCare.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.HealthCare.repository.PatientFollowupsRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class FollowupSchedulerService {

	@Autowired
    private PatientFollowupsRepository followupRepository;
 
    @Scheduled(cron = "0 22 12 * * *", zone = "Asia/Kolkata")
    public void markMissedFollowups() {
    	
    	try {
    		
    		System.out.println("schedule enter");
    		try {
        		int updated = followupRepository.markMissedFollowups();

        		System.out.println("schedule STATUS:"+updated);
        		
			} catch (Exception e) {
				System.out.println("Exception at update schedule:"+e.getMessage());
			}

            log.info("Followup cron executed at 5:38 PM. Records marked MISSED: {}");
		} catch (Exception e) {
			System.out.println("Exception at schedule:"+e.getMessage());
		}

        
    }
	
}
