package com.HealthCare.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface UploadExcelService {
	ResponseEntity<?> uploadStaffExcel(MultipartFile file, Integer hospitalId, Integer uploadedBy, String ipAddress, String deviceInfo);
	//ResponseEntity<?> uploadClinicExcel(MultipartFile file, Integer uploadedBy, String ipAddress, String deviceInfo);
	ResponseEntity<?> uploadPatientExcel(MultipartFile file, Integer uploadedBy, String ipAddress, String deviceInfo);
	ResponseEntity<?> uploadMedicineExcel(MultipartFile file, Integer hospitalId, Integer uploadedBy, String ipAddress, String deviceInfo);
}
