package com.HealthCare.DTO;

public class AllergiesDTO {
	private int id;
	private String allergy_list;
	private String allergy_type;
	private String reaction;
	private String severity;
	private String notes;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAllergy_list() {
		return allergy_list;
	}
	public void setAllergy_list(String allergy_list) {
		this.allergy_list = allergy_list;
	}
	public String getAllergy_type() {
		return allergy_type;
	}
	public void setAllergy_type(String allergy_type) {
		this.allergy_type = allergy_type;
	}
	public String getReaction() {
		return reaction;
	}
	public void setReaction(String reaction) {
		this.reaction = reaction;
	}
	public String getSeverity() {
		return severity;
	}
	public void setSeverity(String severity) {
		this.severity = severity;
	}
	
	
	
}
