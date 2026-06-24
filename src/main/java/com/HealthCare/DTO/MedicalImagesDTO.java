package com.HealthCare.DTO;

public class MedicalImagesDTO {
	private int id;
	private int report_id;
	private String file;
	private int uploaded_by;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getReport_id() {
		return report_id;
	}
	public void setReport_id(int report_id) {
		this.report_id = report_id;
	}
	public String getFile() {
		return file;
	}
	public void setFile(String file) {
		this.file = file;
	}
	public int getUploaded_by() {
		return uploaded_by;
	}
	public void setUploaded_by(int uploaded_by) {
		this.uploaded_by = uploaded_by;
	}
	
	
}
