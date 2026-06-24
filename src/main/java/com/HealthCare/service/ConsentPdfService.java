package com.HealthCare.service;

public interface ConsentPdfService {
	
	public byte[] generateConsentPdf(int procedureRecordId);
	
}
