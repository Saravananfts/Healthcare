package com.HealthCare.DTO;

public class TeethInfo {
	private int id;
	private int teeth_id;
	private String teeth_notes;
	private String planned_date;
	private String completed_date;
	private String advice;
	private boolean is_closed;
	
	
	public String getPlanned_date() {
		return planned_date;
	}
	public void setPlanned_date(String planned_date) {
		this.planned_date = planned_date;
	}
	public String getCompleted_date() {
		return completed_date;
	}
	public void setCompleted_date(String completed_date) {
		this.completed_date = completed_date;
	}
	public String getAdvice() {
		return advice;
	}
	public void setAdvice(String advice) {
		this.advice = advice;
	}
	public boolean isIs_closed() {
		return is_closed;
	}
	public void setIs_closed(boolean is_closed) {
		this.is_closed = is_closed;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getTeeth_id() {
		return teeth_id;
	}
	public void setTeeth_id(int teeth_id) {
		this.teeth_id = teeth_id;
	}
	public String getTeeth_notes() {
		return teeth_notes;
	}
	public void setTeeth_notes(String teeth_notes) {
		this.teeth_notes = teeth_notes;
	}
	
	
}
