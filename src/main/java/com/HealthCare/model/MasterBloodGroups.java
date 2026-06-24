package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="master_blood_groups")
public class MasterBloodGroups {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String group_name;
	private String can_donate_to;
	private String can_receive_from;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getGroup_name() {
		return group_name;
	}
	public void setGroup_name(String group_name) {
		this.group_name = group_name;
	}
	public String getCan_donate_to() {
		return can_donate_to;
	}
	public void setCan_donate_to(String can_donate_to) {
		this.can_donate_to = can_donate_to;
	}
	public String getCan_receive_from() {
		return can_receive_from;
	}
	public void setCan_receive_from(String can_receive_from) {
		this.can_receive_from = can_receive_from;
	}
	public MasterBloodGroups() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
