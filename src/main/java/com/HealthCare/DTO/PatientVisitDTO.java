package com.HealthCare.DTO;

public class PatientVisitDTO {

	private String firstName;
	private String lastName;
	private String phone;
	private String symptoms;
	private Boolean isClose;
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getSymptoms() {
		return symptoms;
	}
	public void setSymptoms(String symptoms) {
		this.symptoms = symptoms;
	}
	public Boolean getIsClose() {
		return isClose;
	}
	public void setIsClose(Boolean isClose) {
		this.isClose = isClose;
	}
	public PatientVisitDTO(String firstName, String lastName, String phone, String symptoms, Boolean isClose) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.symptoms = symptoms;
		this.isClose = isClose;
	}
	public PatientVisitDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
