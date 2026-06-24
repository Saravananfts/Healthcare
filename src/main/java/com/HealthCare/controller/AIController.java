package com.HealthCare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HealthCare.DTO.IntentRequest;
import com.HealthCare.DTO.IntentResponse;
import com.HealthCare.service.AIIntentService;
import com.HealthCare.service.AIOrchestrator;
import com.HealthCare.service.OllamaService;

@CrossOrigin(origins = "*", maxAge = 3600)  // Allowing all origins is risky. Consider restricting to trusted domains in production.
@RestController
@RequestMapping("/api/v1/ai")
public class AIController {

	@Autowired
	private OllamaService ollama;
	
	@Autowired
	private AIOrchestrator aiorches; 
	
	@Autowired
	private AIIntentService aiIntent;
	
	@GetMapping("/ask")
    public String ask(@RequestParam String question,int user_id) {
        return ollama.askAI(question);
    }
	
	@GetMapping("/askIntend")
	public Object askOrches(@RequestParam String question,int user_id) {
	    return aiorches.process(question,user_id);
	}
	
	@PostMapping("/aiIntend")
    public ResponseEntity<IntentResponse> detect(
            @RequestBody IntentRequest request) {

        return ResponseEntity.ok(
        		aiIntent.process(request)
        );
    }
}
