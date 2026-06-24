package com.HealthCare.comm;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.nio.file.Path;

import org.springframework.web.multipart.MultipartFile;

public class FileStorageUtil {

	// Default location for production-like deployments (served by nginx/apache).
	// In dev environments this may not be writable; we fall back to java.io.tmpdir.
	private static final String DEFAULT_BASE_PATH = "/var/www/html/h_reports/";
	
	private static final String DEFAULT_CONSENT_PATH = "/var/www/html/consents/";


    public static String storeFile(MultipartFile file, int patientId, int mrId) throws IOException {

    	// Allow overriding without Spring injection (utility class).
    	String basePathStr = System.getProperty("healthcare.upload.dir");
    	if (basePathStr == null || basePathStr.trim().isEmpty()) {
    		basePathStr = System.getenv("HEALTHCARE_UPLOAD_DIR");
    	}
    	if (basePathStr == null || basePathStr.trim().isEmpty()) {
    		basePathStr = DEFAULT_BASE_PATH;
    	}
    	basePathStr = basePathStr.trim();
    	
    	String folderPath = basePathStr + patientId + "/";
    	String dbFolder = patientId + "/";

    	/* Create directory if not exists */
    	Path dirPath = Paths.get(folderPath);
    	if (!Files.exists(dirPath)) {
    	    try {
    	    	Files.createDirectories(dirPath);
    	    } catch (AccessDeniedException ade) {
    	    	// Dev-safe fallback when /var/www is not writable
    	    	String fallbackBase = Paths.get(System.getProperty("java.io.tmpdir"), "healthcare", "h_reports").toString();
    	    	folderPath = fallbackBase + "/" + patientId + "/";
    	    	dirPath = Paths.get(folderPath);
    	    	Files.createDirectories(dirPath);
    	    }

    	    // Set directory permissions: rwxr-xr-x (755)
    	    try {
    	        Files.setPosixFilePermissions(
    	            dirPath,
    	            PosixFilePermissions.fromString("rwxr-xr-x")
    	        );
    	    } catch (UnsupportedOperationException e) {
    	        // For Windows – ignore
    	    }
    	}

    	/* Get original file extension safely */
    	String originalName = file.getOriginalFilename();
    	String extension = "";

    	if (originalName != null && originalName.contains(".")) {
    	    extension = originalName.substring(originalName.lastIndexOf("."));
    	}

    	/* Clean filename (remove spaces & special chars) */
    	String fileName = System.currentTimeMillis() + "_" + mrId + extension;

    	/* Copy file */
    	Path filePath = Paths.get(folderPath, fileName);
    	Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    	/* Set file permissions: rw-r--r-- (644) */
    	try {
    	    Files.setPosixFilePermissions(
    	        filePath,
    	        PosixFilePermissions.fromString("rw-r--r--")
    	    );
    	} catch (UnsupportedOperationException e) {
    	    // For Windows – ignore
    	}

    	return dbFolder + "|" + fileName;
//        
    }
    
    public static String storeFileConsent(MultipartFile file, int patientId, int procedure_id) throws IOException {

    	// Allow overriding without Spring injection (utility class).
    	String basePathStr = System.getProperty("healthcare.upload.dir");
    	if (basePathStr == null || basePathStr.trim().isEmpty()) {
    		basePathStr = System.getenv("HEALTHCARE_UPLOAD_DIR");
    	}
    	if (basePathStr == null || basePathStr.trim().isEmpty()) {
    		basePathStr = DEFAULT_CONSENT_PATH;
    	}
    	basePathStr = basePathStr.trim();
    	
    	String folderPath = basePathStr + patientId + "/";
    	String dbFolder = patientId + "/";

    	/* Create directory if not exists */
    	Path dirPath = Paths.get(folderPath);
    	if (!Files.exists(dirPath)) {
    	    try {
    	    	Files.createDirectories(dirPath);
    	    } catch (AccessDeniedException ade) {
    	    	// Dev-safe fallback when /var/www is not writable
    	    	String fallbackBase = Paths.get(System.getProperty("java.io.tmpdir"), "healthcare", "consents").toString();
    	    	folderPath = fallbackBase + "/" + patientId + "/";
    	    	dirPath = Paths.get(folderPath);
    	    	Files.createDirectories(dirPath);
    	    }

    	    // Set directory permissions: rwxr-xr-x (755)
    	    try {
    	        Files.setPosixFilePermissions(
    	            dirPath,
    	            PosixFilePermissions.fromString("rwxr-xr-x")
    	        );
    	    } catch (UnsupportedOperationException e) {
    	        // For Windows – ignore
    	    }
    	}

    	/* Get original file extension safely */
    	String originalName = file.getOriginalFilename();
    	String extension = "";

    	if (originalName != null && originalName.contains(".")) {
    	    extension = originalName.substring(originalName.lastIndexOf("."));
    	}

    	/* Clean filename (remove spaces & special chars) */
    	String fileName = System.currentTimeMillis() + "_" + procedure_id + extension;

    	/* Copy file */
    	Path filePath = Paths.get(folderPath, fileName);
    	Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    	/* Set file permissions: rw-r--r-- (644) */
    	try {
    	    Files.setPosixFilePermissions(
    	        filePath,
    	        PosixFilePermissions.fromString("rw-r--r--")
    	    );
    	} catch (UnsupportedOperationException e) {
    	    // For Windows – ignore
    	}

    	return dbFolder+""+fileName;
//        
    }
    
    private String sanitizeFileName(String originalName) {
        return originalName
                .trim()
                .replaceAll("\\s+", "_")          // replace spaces with _
                .replaceAll("[^a-zA-Z0-9._-]", ""); // remove special chars
    }
	
}
