package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "medical_reports")
public class MedicalReport {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "mr_id")
    private int mrId;

    @Column(name = "patient_id")
    private int patientId;

    @Column(name = "report_name")
    private String reportName;

    @Column(name = "report_type_id")
    private int reportTypeId;

    @Column(name = "file_path")
    private String filePath;

    @Column(name = "file_name")
    private String fileName;

    private String remarks;

    @Column(name = "uploaded_by")
    private int uploadedBy;

    @Column(name = "uploaded_date")
    private String uploadedDate;

    @Column(name = "test_number")
    private String testNumber;

    @Column(name = "priority")
    private String priority;
    
    private Boolean is_uploaded;

    private Boolean isActive = true;
    
    private int center_id;
    private int service_id;
    private double base_price;
    private double margin_price;
    private boolean is_paid;
    private String impression;
    private String notes;
    private int scanned_by;
    private boolean is_created;
    private boolean is_completed;
    
	public boolean isIs_created() {
		return is_created;
	}

	public void setIs_created(boolean is_created) {
		this.is_created = is_created;
	}

	public boolean isIs_completed() {
		return is_completed;
	}

	public void setIs_completed(boolean is_completed) {
		this.is_completed = is_completed;
	}

	public int getScanned_by() {
		return scanned_by;
	}

	public void setScanned_by(int scanned_by) {
		this.scanned_by = scanned_by;
	}

	public String getImpression() {
		return impression;
	}

	public void setImpression(String impression) {
		this.impression = impression;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public int getCenter_id() {
		return center_id;
	}

	public void setCenter_id(int center_id) {
		this.center_id = center_id;
	}

	public int getService_id() {
		return service_id;
	}

	public void setService_id(int service_id) {
		this.service_id = service_id;
	}

	public double getBase_price() {
		return base_price;
	}

	public void setBase_price(double base_price) {
		this.base_price = base_price;
	}

	public double getMargin_price() {
		return margin_price;
	}

	public void setMargin_price(double margin_price) {
		this.margin_price = margin_price;
	}

	public boolean isIs_paid() {
		return is_paid;
	}

	public void setIs_paid(boolean is_paid) {
		this.is_paid = is_paid;
	}

	public Boolean getIs_uploaded() {
		return is_uploaded;
	}

	public void setIs_uploaded(Boolean is_uploaded) {
		this.is_uploaded = is_uploaded;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getMrId() {
		return mrId;
	}


	public void setMrId(int mrId) {
		this.mrId = mrId;
	}


	public int getPatientId() {
		return patientId;
	}


	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}


	public String getReportName() {
		return reportName;
	}


	public void setReportName(String reportName) {
		this.reportName = reportName;
	}


	public int getReportTypeId() {
		return reportTypeId;
	}


	public void setReportTypeId(int reportTypeId) {
		this.reportTypeId = reportTypeId;
	}


	public String getFilePath() {
		return filePath;
	}


	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}


	public String getFileName() {
		return fileName;
	}


	public void setFileName(String fileName) {
		this.fileName = fileName;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public int getUploadedBy() {
		return uploadedBy;
	}


	public void setUploadedBy(int uploadedBy) {
		this.uploadedBy = uploadedBy;
	}


	public String getUploadedDate() {
		return uploadedDate;
	}


	public void setUploadedDate(String uploadedDate) {
		this.uploadedDate = uploadedDate;
	}

	public String getTestNumber() {
		return testNumber;
	}

	public void setTestNumber(String testNumber) {
		this.testNumber = testNumber;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Boolean getIsActive() {
		return isActive;
	}


	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}


	public MedicalReport() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

	
}
