package com.HealthCare.controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.HealthCare.comm.RequestUtil;
import com.HealthCare.service.UploadExcelService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/uploadExcel")
public class UploadExcelController {

	private final UploadExcelService uploadExcelService;

	public UploadExcelController(UploadExcelService uploadExcelService) {
		this.uploadExcelService = uploadExcelService;
	}

	@PostMapping(value = "/uploadStaffExcel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadStaffExcel(
			@RequestParam("file") MultipartFile file,
			@RequestParam("hospital_id") Integer hospitalId,
			@RequestParam("user_id") Integer uploadedBy,
			HttpServletRequest request) {
		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");
		return uploadExcelService.uploadStaffExcel(file, hospitalId, uploadedBy, ipAddress, deviceInfo);
	}

	/*@PostMapping(value = "/uploadClinicExcel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadClinicExcel(
			@RequestParam("file") MultipartFile file,
			@RequestParam("user_id") Integer uploadedBy,
			HttpServletRequest request) {
		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");
		return uploadExcelService.uploadClinicExcel(file, uploadedBy, ipAddress, deviceInfo);
	}*/

	@PostMapping(value = "/uploadPatientExcel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadPatientExcel(
			@RequestParam("file") MultipartFile file,
			@RequestParam("user_id") Integer uploadedBy,
			HttpServletRequest request) {
		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");
		return uploadExcelService.uploadPatientExcel(file, uploadedBy, ipAddress, deviceInfo);
	}

	@PostMapping(value = "/uploadMedicineExcel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadMedicineExcel(
			@RequestParam("file") MultipartFile file,
			@RequestParam("hospital_id") Integer hospitalId,
			@RequestParam("user_id") Integer uploadedBy,
			HttpServletRequest request) {
		String ipAddress = RequestUtil.getClientIp(request);
		String deviceInfo = request.getHeader("User-Agent");
		return uploadExcelService.uploadMedicineExcel(file, hospitalId, uploadedBy, ipAddress, deviceInfo);
	}
}
