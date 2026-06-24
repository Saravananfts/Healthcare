package com.HealthCare.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.HealthCare.comm.FileStorageUtil;
import com.HealthCare.repository.PatientProceduresRepository;
import com.HealthCare.service.ConsentPdfService;


@RestController
@RequestMapping("/api/v1/consent")
public class ConsentController {

    ConsentPdfService consentPdfService;
    
    @Autowired
    PatientProceduresRepository pprepo;

	public ConsentController(ConsentPdfService consentPdfService) {
		this.consentPdfService = consentPdfService;
	}

	@GetMapping("/download")
	public ResponseEntity<byte[]> downloadConsent(
			@RequestParam int patient_id,
			@RequestParam int id) {
		byte[] pdf = consentPdfService.generateConsentPdf(id);
		String fileName = "dental-consent-" + patient_id + "-" + id + ".pdf";

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_PDF);
		headers.setContentDisposition(ContentDisposition.attachment().filename(fileName).build());

		return ResponseEntity.ok().headers(headers).body(pdf);
	}
	
	@PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadConsent(
			@RequestParam(name = "patient_id") int patientId,
			@RequestParam(name = "id") int id,
			@RequestParam("file") MultipartFile file) {
		if (patientId <= 0) {
			return ResponseEntity.badRequest().body("patient_id is required");
		}
		if (id <= 0) {
			return ResponseEntity.badRequest().body("procedure_record_id is required");
		}
		if (file == null || file.isEmpty()) {
			return ResponseEntity.badRequest().body("file is required");
		}

		try {
			
			String storedData = FileStorageUtil.storeFileConsent(file,patientId, id);

			
			// Store under Apache DocumentRoot so it can be served directly.
//			Path dir = Paths.get("/var/www/html/consents");
//			Files.createDirectories(dir);
//
//			String original = file.getOriginalFilename() == null ? "consent.pdf" : file.getOriginalFilename();
//			String ext = "";
//			int dot = original.lastIndexOf('.');
//			if (dot >= 0 && dot < original.length() - 1) {
//				ext = original.substring(dot);
//			}
//			if (ext.isEmpty()) ext = ".pdf";
//
//			String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
//			String storedName = "consent-" + patientId + "-" + id + "-" + ts + ext;
//			Path target = dir.resolve(storedName);
//			Files.write(target, file.getBytes());
//
//			// Save public URL path (served by Apache) in DB
//			String publicPath = "/consents/" + storedName;

			int updated = pprepo.updateConsentFormPathByPatientAndRecord(patientId, id, "/consents/"+storedData);
			if (updated == 0) {
				return ResponseEntity.badRequest().body("No matching patient_procedures found for this patient_id + procedure_record_id");
			}

			return ResponseEntity.ok(storedData);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Upload failed: " + e.getMessage());
		}
	}
	
	
	
	
}