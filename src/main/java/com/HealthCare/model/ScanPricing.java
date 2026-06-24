package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "scan_pricing")
public class ScanPricing {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int hospital_id;
	private int scan_center_id;
	private int report_category_id;
	private int report_type_id;
	private double margin_percent;
	private String estimated_time;
	@Column(name = "is_active")
	private boolean isActive;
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
	public int getScan_center_id() {
		return scan_center_id;
	}
	public void setScan_center_id(int scan_center_id) {
		this.scan_center_id = scan_center_id;
	}
	public int getReport_category_id() {
		return report_category_id;
	}
	public void setReport_category_id(int report_category_id) {
		this.report_category_id = report_category_id;
	}
	public int getReport_type_id() {
		return report_type_id;
	}
	public void setReport_type_id(int report_type_id) {
		this.report_type_id = report_type_id;
	}
	public double getMargin_percent() {
		return margin_percent;
	}
	public void setMargin_percent(double margin_percent) {
		this.margin_percent = margin_percent;
	}
	public String getEstimated_time() {
		return estimated_time;
	}
	public void setEstimated_time(String estimated_time) {
		this.estimated_time = estimated_time;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	
	

}
