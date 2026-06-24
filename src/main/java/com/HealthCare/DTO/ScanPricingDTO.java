package com.HealthCare.DTO;

public class ScanPricingDTO {

	private int id;
	private int user_id;
	private int scan_center_id;
	private int report_category_id;
	private int report_type_id;
	private double base_price;
	private double gst_percent;
	private double margin_percent;
	private String estimated_time;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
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
	public double getBase_price() {
		return base_price;
	}
	public void setBase_price(double base_price) {
		this.base_price = base_price;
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
	public double getGst_percent() {
		return gst_percent;
	}
	public void setGst_percent(double gst_percent) {
		this.gst_percent = gst_percent;
	}
	
	
	
}
