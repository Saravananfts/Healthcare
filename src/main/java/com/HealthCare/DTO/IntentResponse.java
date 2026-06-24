package com.HealthCare.DTO;

import java.util.List;

import com.HealthCare.model.IntentType;

public class IntentResponse {

	private String intent;
    private String displayMessage;
    private String action;
    private List<DetectedEntity> entities;
    private double confidence;
    private String routing;

    
    
	public String getRouting() {
		return routing;
	}
	public void setRouting(String routing) {
		this.routing = routing;
	}
	public double getConfidence() {
		return confidence;
	}
	public void setConfidence(double confidence) {
		this.confidence = confidence;
	}
	public String getDisplayMessage() {
		return displayMessage;
	}
	public void setDisplayMessage(String displayMessage) {
		this.displayMessage = displayMessage;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getIntent() {
		return intent;
	}
	public void setIntent(String intent) {
		this.intent = intent;
	}
	public List<DetectedEntity> getEntities() {
		return entities;
	}
	public void setEntities(List<DetectedEntity> entities) {
		this.entities = entities;
	}
	
	public IntentResponse(String intent, String displayMessage, String action, List<DetectedEntity> entities,
			double confidence, String routing) {
		super();
		this.intent = intent;
		this.displayMessage = displayMessage;
		this.action = action;
		this.entities = entities;
		this.confidence = confidence;
		this.routing = routing;
	}
	public IntentResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
	
}
