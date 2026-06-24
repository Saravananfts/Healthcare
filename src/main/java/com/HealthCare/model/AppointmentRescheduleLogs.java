package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="appointment_reschedule_logs")
public class AppointmentRescheduleLogs {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int medical_record_id;
	private String old_visit_date;
	private String old_appointment_time;
	private String new_visit_date;
	private String new_appointment_time;
	private String reschedule_reason;
	private int rescheduled_by;
	private String created_at;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getMedical_record_id() {
		return medical_record_id;
	}
	public void setMedical_record_id(int medical_record_id) {
		this.medical_record_id = medical_record_id;
	}
	public String getOld_visit_date() {
		return old_visit_date;
	}
	public void setOld_visit_date(String old_visit_date) {
		this.old_visit_date = old_visit_date;
	}
	public String getOld_appointment_time() {
		return old_appointment_time;
	}
	public void setOld_appointment_time(String old_appointment_time) {
		this.old_appointment_time = old_appointment_time;
	}
	public String getNew_visit_date() {
		return new_visit_date;
	}
	public void setNew_visit_date(String new_visit_date) {
		this.new_visit_date = new_visit_date;
	}
	public String getNew_appointment_time() {
		return new_appointment_time;
	}
	public void setNew_appointment_time(String new_appointment_time) {
		this.new_appointment_time = new_appointment_time;
	}
	public String getReschedule_reason() {
		return reschedule_reason;
	}
	public void setReschedule_reason(String reschedule_reason) {
		this.reschedule_reason = reschedule_reason;
	}
	public int getRescheduled_by() {
		return rescheduled_by;
	}
	public void setRescheduled_by(int rescheduled_by) {
		this.rescheduled_by = rescheduled_by;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	
	

}
