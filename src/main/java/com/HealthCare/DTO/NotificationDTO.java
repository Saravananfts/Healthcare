package com.HealthCare.DTO;


public class NotificationDTO {

	private int id;
	private int hospital_id;
	private String reminder_type;
	private int reminder_before_value;
	private String reminder_before_unit;
	private boolean notify_email;
	private boolean notify_whatsapp;
	private boolean notify_sms;
	private boolean is_active;
	private int user_id;
	
	
	
	public NotificationDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(int hospital_id) {
		this.hospital_id = hospital_id;
	}
	public String getReminder_type() {
		return reminder_type;
	}
	public void setReminder_type(String reminder_type) {
		this.reminder_type = reminder_type;
	}
	public int getReminder_before_value() {
		return reminder_before_value;
	}
	public void setReminder_before_value(int reminder_before_value) {
		this.reminder_before_value = reminder_before_value;
	}
	public String getReminder_before_unit() {
		return reminder_before_unit;
	}
	public void setReminder_before_unit(String reminder_before_unit) {
		this.reminder_before_unit = reminder_before_unit;
	}
	public boolean isNotify_email() {
		return notify_email;
	}
	public void setNotify_email(boolean notify_email) {
		this.notify_email = notify_email;
	}
	public boolean isNotify_whatsapp() {
		return notify_whatsapp;
	}
	public void setNotify_whatsapp(boolean notify_whatsapp) {
		this.notify_whatsapp = notify_whatsapp;
	}
	public boolean isNotify_sms() {
		return notify_sms;
	}
	public void setNotify_sms(boolean notify_sms) {
		this.notify_sms = notify_sms;
	}
	public boolean isIs_active() {
		return is_active;
	}
	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	
	

	
	
	
}
