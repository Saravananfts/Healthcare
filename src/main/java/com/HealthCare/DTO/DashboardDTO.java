package com.HealthCare.DTO;

public class DashboardDTO {

	private int active_visit;
	private int closed_visit;
	private int total_visit;
	private int followups;
	
	public int getActive_visit() {
		return active_visit;
	}
	public void setActive_visit(int active_visit) {
		this.active_visit = active_visit;
	}
	public int getClosed_visit() {
		return closed_visit;
	}
	public void setClosed_visit(int closed_visit) {
		this.closed_visit = closed_visit;
	}
	public int getTotal_visit() {
		return total_visit;
	}
	public void setTotal_visit(int total_visit) {
		this.total_visit = total_visit;
	}
	public int getFollowups() {
		return followups;
	}
	public void setFollowups(int followups) {
		this.followups = followups;
	}
	public DashboardDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
