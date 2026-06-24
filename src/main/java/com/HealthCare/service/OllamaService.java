package com.HealthCare.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OllamaService {

	private final RestTemplate restTemplate = new RestTemplate();

//    public String askAI(String prompt) {
//
//        String url = "http://localhost:11434/api/generate";
//        
////        String url = "http://103.183.47.150:11434/api/generate";
//
//
//        Map<String, Object> request = new HashMap<>();
//        request.put("model", "tinyllama");
//        request.put("prompt", prompt);
//        request.put("stream", false);
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<Map<String, Object>> entity =
//                new HttpEntity<>(request, headers);
//
//        ResponseEntity<Map> response =
//                restTemplate.exchange(url, HttpMethod.POST, entity, Map.class);
//
//        return response.getBody().get("response").toString();
//	
//}
	public String askAI(String prompt) {

        // 🔹 Hardcoded URL
        String url = "http://localhost:11434/api/chat";

        // 🔹 Hardcoded Model
        String model = "tinyllama:latest";

        // Prepare request body
        Map<String, Object> request = new HashMap<>();
        request.put("model", model);

        List<Map<String, String>> messages = new ArrayList<>(); 
 
        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        messages.add(message);

        request.put("messages", messages);
        request.put("stream", false);

        // Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(request, headers);

        // Call Ollama
        ResponseEntity<Map> response =
                restTemplate.exchange(url, HttpMethod.POST, entity, Map.class);

        // Extract response
        Map body = response.getBody();
        Map messageMap = (Map) body.get("message");

        return messageMap.get("content").toString();
    }
	
//	public Map<String, String> classifyIntent(String question) {
//
//	    String prompt =
//	        "You are an intent classifier for a hospital system.\n" +
//	        "Analyze the user query and return ONLY valid JSON.\n\n" +
//	        "Possible intents:\n" +
//	        "PATIENT_DETAILS\n" +
//	        "APPOINTMENT_DETAILS\n" +
//	        "MEDICINE_INFO\n" +
//	        "GENERAL_QUESTION\n\n" +
//	        "Return format:\n" +
//	        "{\n" +
//	        "  \"intent\": \"\",\n" +
//	        "  \"patient_name\": \"\",\n" +
//	        "  \"appointment_id\": \"\"\n" +
//	        "}\n\n" +
//	        "If value not present, keep empty string.\n\n" +
//	        "User Query: " + question;
//
//	    String response = askAI(prompt);
//
//	    return parseJson(response);
//	}
	
	
	
	public Map<String, String> classifyIntent(String question) {

	    String prompt =
	        "You are a strict JSON intent classifier.\n" +
	        "Do NOT explain.\n" +
	        "Do NOT add extra text.\n" +
	        "Return ONLY valid JSON.\n\n" +
	        "Allowed intents:\n" +
	        "PATIENT_DETAILS\n" +
	        "APPOINTMENT_DETAILS\n" +
	        "MEDICINE_INFO\n" +
	        "GENERAL_QUESTION\n\n" +
	        "JSON format:\n" +
	        "{\n" +
	        "  \"intent\": \"\",\n" +
	        "  \"patient_name\": \"\"\n" +
	        "}\n\n" +
	        "If patient name not found, keep empty string.\n\n" +
	        "User Query: " + question;

	    String response = askAI(prompt);

	    return parseJson(cleanJson(response));
	}
	
	private String cleanJson(String response) {

	    int start = response.indexOf("{");
	    int end = response.lastIndexOf("}");

	    if (start != -1 && end != -1) {
	        return response.substring(start, end + 1);
	    }

	    throw new RuntimeException("Invalid JSON from AI: " + response);
	}
	
	private Map<String, String> parseJson(String json) {
	    try {
	        ObjectMapper mapper = new ObjectMapper();
	        return mapper.readValue(json, Map.class);
	    } catch (Exception e) {
	        throw new RuntimeException("Invalid AI JSON response: " + json);
	    }
	}
}
