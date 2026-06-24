package com.HealthCare.comm;

public class ClinicalAlert {

	private String indication;
    private String status; // NORMAL, WARNING, CRITICAL
    private String action;
    private String vital;

    public ClinicalAlert(String indication, String status, String action,String vital) {
        this.indication = indication;
        this.status = status;
        this.action = action;
        this.vital=vital;
    }

	public String getIndication() {
		return indication;
	}

	public void setIndication(String indication) {
		this.indication = indication;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getVital() {
		return vital;
	}

	public void setVital(String vital) {
		this.vital = vital;
	}
    
	
    
}
