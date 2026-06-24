package com.HealthCare.service.impl;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.HealthCare.DTO.HospitalsDTO;
import com.HealthCare.DTO.PatientDTO;
import com.HealthCare.DTO.StaffDTO;
import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.Doctors;
import com.HealthCare.model.ERole;
import com.HealthCare.model.MedicineMaster;
import com.HealthCare.model.Nurses;
import com.HealthCare.model.PrescriptionTemplate;
import com.HealthCare.model.PrescriptionTemplateMedicines;
import com.HealthCare.model.Receptionist;
import com.HealthCare.model.Role;
import com.HealthCare.model.User;
import com.HealthCare.repository.DoctorsRepository;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.repository.MasterBloodGroupsRepository;
import com.HealthCare.repository.MedicineMasterRepository;
import com.HealthCare.repository.NursesRepository;
import com.HealthCare.repository.PrescriptionTemplateMedicinesRepository;
import com.HealthCare.repository.PrescriptionTemplateRepository;
import com.HealthCare.repository.ReceptionistRepository;
import com.HealthCare.repository.RoleMenusRepository;
import com.HealthCare.repository.RoleRepository;
import com.HealthCare.repository.UserRepository;
import com.HealthCare.responce.MessageResponse;
import com.HealthCare.service.PatientService;
import com.HealthCare.service.UploadExcelService;

@Service
public class UploadExcelserviceimp implements UploadExcelService {

	@Autowired
	UserRepository userRepository;

	@Autowired
	RoleRepository roleRepository;

	@Autowired
	DoctorsRepository doctorRepository;

	@Autowired
	NursesRepository nurseRepo;

	@Autowired
	ReceptionistRepository recepRepo;

	@Autowired
	HospitalsRepository hrepo;

	@Autowired
	RoleMenusRepository rrepo;

	@Autowired
	PasswordEncoder encoder;

	@Autowired
	PatientService patientService;

	@Autowired
	MedicineMasterRepository mmrepo;
	
	@Autowired
	MasterBloodGroupsRepository mbgrepo;
	
	@Autowired
	PrescriptionTemplateRepository ptrepo;

	@Autowired
	PrescriptionTemplateMedicinesRepository ptmrepo;

	@Override
	public ResponseEntity<?> uploadStaffExcel(MultipartFile file, Integer hospitalId, Integer uploadedBy,
			String ipAddress, String deviceInfo) {
		if (file == null || file.isEmpty()) {
			return ResponseEntity.badRequest().body(new MessageResponse("File is empty"));
		}

		int inserted = 0;
		int skipped = 0;
		List<String> errors = new ArrayList<>();
		DataFormatter formatter = new DataFormatter();

		try (InputStream is = file.getInputStream(); Workbook workbook = WorkbookFactory.create(is)) {
			Sheet sheet = workbook.getSheetAt(0);
			if (sheet == null || sheet.getPhysicalNumberOfRows() == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Excel sheet is empty"));
			}

			Map<String, Integer> headers = buildHeaderMap(sheet.getRow(0), formatter);

			Integer roleIdx = headers.get("role");
			Integer firstIdx = headers.get("first_name");
			Integer lastIdx = headers.get("last_name");
			Integer phoneIdx = headers.get("phone");
			Integer emailIdx = headers.get("email");

			if (roleIdx == null || firstIdx == null || lastIdx == null || phoneIdx == null || emailIdx == null) {
				return ResponseEntity.badRequest().body(new MessageResponse("Missing required columns"));
			}

			if (hospitalId == null || hospitalId <= 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Missing hospital_id. Provide as API param."));
			}


			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null || isRowEmpty(row, formatter)) continue;

				String role = normalizeRole(getString(row, roleIdx, formatter));
				String firstName = getString(row, firstIdx, formatter);
				String lastName = getString(row, lastIdx, formatter);
				String phone = getString(row, phoneIdx, formatter);
				String email = getString(row, emailIdx, formatter);

				if (role == null || firstName == null || lastName == null || phone == null || email == null) {
					skipped++;
					errors.add("Row " + (i + 1) + ": invalid data");
					continue;
				}

				Integer rowHospitalId = hospitalId;

				Integer roleId = roleRepository.getRoleIdByRoleName(role);
				if (roleId == null) {
					skipped++;
					errors.add("Row " + (i + 1) + ": invalid role");
					continue;
				}

				StaffDTO sdto = new StaffDTO();
				sdto.setRole_id(roleId);
				sdto.setHospital_id(rowHospitalId);
				sdto.setFirst_name(firstName);
				sdto.setLast_name(lastName);
				sdto.setPhone(phone);
				sdto.setEmail(email);
				if (headers.containsKey("gender")) {
					sdto.setGender(getString(row, headers.get("gender"), formatter));
				}

				String result = createStaffProfile(sdto);
				if (result == null) {
					inserted++;
				} else {
					skipped++;
					errors.add("Row " + (i + 1) + ": " + result);
				}
			}

			Map<String, Object> response = new HashMap<>();
			response.put("inserted", inserted);
			response.put("skipped", skipped);
			response.put("errors", errors);
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(mapDbError(e)));
		}
	}

	/*@Override
	public ResponseEntity<?> uploadClinicExcel(MultipartFile file, Integer uploadedBy, String ipAddress, String deviceInfo) {
		if (file == null || file.isEmpty()) {
			return ResponseEntity.badRequest().body(new MessageResponse("File is empty"));
		}
		int inserted = 0;
		int updated = 0;
		int skipped = 0;
		List<String> errors = new ArrayList<>();
		DataFormatter formatter = new DataFormatter();
		try (InputStream is = file.getInputStream(); Workbook workbook = WorkbookFactory.create(is)) {
			Sheet sheet = workbook.getSheetAt(0);
			if (sheet == null || sheet.getPhysicalNumberOfRows() == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Excel sheet is empty"));
			}
			Map<String, Integer> headers = buildHeaderMap(sheet.getRow(0), formatter);
			Integer nameIdx = headers.get("name");
			Integer phoneIdx = headers.get("phone");
			Integer emailIdx = headers.get("email");
			Integer hospitalIdx = headers.get("hospital_id");
			if (nameIdx == null || phoneIdx == null || emailIdx == null) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Missing required columns: name, phone, email"));
			}
			boolean hasAddress = headers.containsKey("address");
			boolean hasOrgType = headers.containsKey("organization_type_id");
			boolean hasActive = headers.containsKey("isactive");
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null || isRowEmpty(row, formatter)) continue;
				String name = getString(row, nameIdx, formatter);
				String phone = getString(row, phoneIdx, formatter);
				String email = getString(row, emailIdx, formatter);
				if (name == null || phone == null || email == null) {
					skipped++;
					errors.add("Row " + (i + 1) + ": missing required values");
					continue;
				}
				if (hrepo.existsByEmail(email) || userRepository.existsByEmail(email)) {
					skipped++;
					errors.add("Row " + (i + 1) + ": Email Already Exist");
					continue;
				}
				if (hrepo.existsByPhone(phone)) {
					skipped++;
					errors.add("Row " + (i + 1) + ": Mobile Number Already Exist!");
					continue;
				}
				HospitalsDTO hdto = new HospitalsDTO();
				hdto.setName(name);
				hdto.setPhone(phone);
				hdto.setEmail(email);
				if (hasAddress) hdto.setAddress(getString(row, headers.get("address"), formatter));
				if (hasOrgType) {
					Integer orgId = getInteger(row, headers.get("organization_type_id"), formatter);
					if (orgId != null) hdto.setOrganization_type_id(orgId);
				}
				if (hasActive) {
					Boolean active = getBoolean(row, headers.get("isactive"), formatter);
					if (active != null) hdto.setIsactive(active);
				}
				ResponseEntity<?> res = createHospitalProfile(hdto);
				if (res.getStatusCode().is2xxSuccessful()) {
					inserted++;
				} else {
					skipped++;
					errors.add("Row " + (i + 1) + ": " + extractMessage(res.getBody()));
				}
			}
			Map<String, Object> response = new HashMap<>();
			response.put("inserted", inserted);
			response.put("updated", updated);
			response.put("skipped", skipped);
			response.put("errors", errors);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(mapDbError(e)));
		}
	}*/

	@Override
	public ResponseEntity<?> uploadPatientExcel(MultipartFile file, Integer uploadedBy, String ipAddress, String deviceInfo) {
		if (file == null || file.isEmpty()) {
			return ResponseEntity.badRequest().body(new MessageResponse("File is empty"));
		}
		if (uploadedBy == null || uploadedBy <= 0) {
			return ResponseEntity.badRequest().body(new MessageResponse("Missing user_id"));
		}

		int inserted = 0;
		int updated = 0;
		int skipped = 0;
		List<String> errors = new ArrayList<>();
		DataFormatter formatter = new DataFormatter();

		try (InputStream is = file.getInputStream(); Workbook workbook = WorkbookFactory.create(is)) {
			Sheet sheet = workbook.getSheetAt(0);
			if (sheet == null || sheet.getPhysicalNumberOfRows() == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Excel sheet is empty"));
			}

			Map<String, Integer> headers = buildHeaderMap(sheet.getRow(0), formatter);

			Integer firstIdx = headers.get("first_name");
			Integer lastIdx = headers.get("last_name");
			Integer phoneIdx = headers.get("phone");

			if (firstIdx == null || lastIdx == null || phoneIdx == null) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Missing required columns: first_name, last_name, phone"));
			}

			boolean hasGender = headers.containsKey("gender");
			boolean hasDob = headers.containsKey("dob");
			boolean hasEmail = headers.containsKey("email");
			boolean hasAddress = headers.containsKey("address");
			boolean hasBloodGroupName = headers.containsKey("blood_group");
			boolean hasEmergency = headers.containsKey("emergency_contact");
			boolean hasAltPhone = headers.containsKey("alt_phone");
			boolean hasExisting = headers.containsKey("existing_medical_conditions");
			boolean hasCurrent = headers.containsKey("current_medications");
			boolean hasPast = headers.containsKey("past_surgeries_hospitalizations");
			boolean hasFamily = headers.containsKey("family_medical_history");

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null || isRowEmpty(row, formatter)) continue;

				String firstName = getString(row, firstIdx, formatter);
				String lastName = getString(row, lastIdx, formatter);
				String phone = getString(row, phoneIdx, formatter);

				if (firstName == null || lastName == null || phone == null) {
					skipped++;
					errors.add("Row " + (i + 1) + ": missing required values");
					continue;
				}

				PatientDTO pdto = new PatientDTO();
				pdto.setUser_id(uploadedBy);
				pdto.setFirst_name(firstName);
				pdto.setLast_name(lastName);
				pdto.setPhone(phone);

				if (hasGender) pdto.setGender(getString(row, headers.get("gender"), formatter));
				if (hasDob) pdto.setDob(getString(row, headers.get("dob"), formatter));
				if (hasEmail) pdto.setEmail(getString(row, headers.get("email"), formatter));
				if (hasAddress) pdto.setAddress(getString(row, headers.get("address"), formatter));
				if (hasBloodGroupName) {
					String bgName = getString(row, headers.get("blood_group"), formatter);
					if (bgName != null) {
						Integer bgId = mbgrepo.getIdByGroupName(bgName);
						if (bgId != null) {
							pdto.setBlood_group_id(bgId);
						} else {
							skipped++;
							errors.add("Row " + (i + 1) + ": invalid blood_group (" + bgName + ")");
							continue;
						}
					}
				}
				if (hasEmergency) pdto.setEmergency_contact(getString(row, headers.get("emergency_contact"), formatter));
				if (hasAltPhone) pdto.setAlt_phone(getString(row, headers.get("alt_phone"), formatter));
				if (hasExisting) pdto.setExisting_medical_conditions(getString(row, headers.get("existing_medical_conditions"), formatter));
				if (hasCurrent) pdto.setCurrent_medications(getString(row, headers.get("current_medications"), formatter));
				if (hasPast) pdto.setPast_surgeries_hospitalizations(getString(row, headers.get("past_surgeries_hospitalizations"), formatter));
				if (hasFamily) pdto.setFamily_medical_history(getString(row, headers.get("family_medical_history"), formatter));

				try {
					ResponseEntity<?> res = patientService.createPatient(pdto, ipAddress, deviceInfo);
					if (res.getStatusCode().is2xxSuccessful()) {
						inserted++;
					} else {
						String msg = extractMessage(res.getBody());
						if (msg != null && msg.toLowerCase(Locale.ROOT).contains("booking is closed")) {
							inserted++;
						} else {
							skipped++;
							errors.add("Row " + (i + 1) + ": " + msg);
						}
					}
				} catch (Exception e) {
					skipped++;
					errors.add("Row " + (i + 1) + ": " + mapDbError(e));
				}
			}

			Map<String, Object> response = new HashMap<>();
			response.put("inserted", inserted);
			response.put("updated", updated);
			response.put("skipped", skipped);
			response.put("errors", errors);
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(mapDbError(e)));
		}
	}

	@Override
	public ResponseEntity<?> uploadMedicineExcel(MultipartFile file, Integer hospitalId, Integer uploadedBy, String ipAddress,
			String deviceInfo) {
		if (file == null || file.isEmpty()) {
			return ResponseEntity.badRequest().body(new MessageResponse("File is empty"));
		}

		int inserted = 0;
		int updated = 0;
		int skipped = 0;
		List<String> errors = new ArrayList<>();
		DataFormatter formatter = new DataFormatter();

		try (InputStream is = file.getInputStream(); Workbook workbook = WorkbookFactory.create(is)) {
			Sheet sheet = workbook.getSheetAt(0);
			if (sheet == null || sheet.getPhysicalNumberOfRows() == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Excel sheet is empty"));
			}

			Map<String, Integer> headers = buildHeaderMap(sheet.getRow(0), formatter);
			Integer templateNameIdx = headers.get("template_name");
			Integer descriptionIdx = headers.get("description");
			Integer nameIdx = headers.get("medicine_name");
			if (nameIdx == null) nameIdx = headers.get("med_name");
			if (nameIdx == null) nameIdx = headers.get("name");
			Integer dosageIdx = headers.get("strength");
			if (dosageIdx == null) dosageIdx = headers.get("dosage");
			Integer timingIdx = headers.get("default_timing");
			if (timingIdx == null) timingIdx = headers.get("timing");
			Integer frequencyIdx = headers.get("frequency");
			Integer durationIdx = headers.get("duration");
			if (templateNameIdx == null || descriptionIdx == null || nameIdx == null || dosageIdx == null
					|| timingIdx == null || frequencyIdx == null || durationIdx == null) {
				return ResponseEntity.badRequest().body(new MessageResponse(
						"Missing required columns: TEMPLATE_NAME, DESCRIPTION, MED_NAME, DOSAGE, DURATION, TIMING, FREQUENCY"));
			}
			if (hospitalId == null || hospitalId <= 0) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Missing hospital_id. Provide as API param."));
			}

			boolean hasStrength = true;
			boolean hasForm = headers.containsKey("form");
			boolean hasDefaultTiming = true;
			boolean hasFrequency = true;
			boolean hasDuration = true;
			List<PrescriptionTemplateMedicines> templateMedicines = new ArrayList<>();
			Map<String, PrescriptionTemplate> templatesByKey = new java.util.LinkedHashMap<>();
			Set<Integer> clearedTemplateIds = new HashSet<>();
			boolean createTemplateFlow = templateNameIdx != null;
			Integer doctorId = null;

			if (createTemplateFlow) {
				doctorId = doctorRepository.getDoctorIdByUserId(uploadedBy);
				if (doctorId == null || doctorId <= 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Invalid user_id. Doctor profile not found"));
				}
			}

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null || isRowEmpty(row, formatter)) continue;

				String rowTemplateName = templateNameIdx != null ? getString(row, templateNameIdx, formatter) : null;
				String rowDescription = descriptionIdx != null ? getString(row, descriptionIdx, formatter) : null;

				String medicineName = getString(row, nameIdx, formatter);
				if (rowTemplateName == null || rowTemplateName.trim().isEmpty()) {
					skipped++;
					errors.add("Row " + (i + 1) + ": TEMPLATE_NAME is blank");
					continue;
				}
				if (rowDescription == null || rowDescription.trim().isEmpty()) {
					skipped++;
					errors.add("Row " + (i + 1) + ": DESCRIPTION is blank");
					continue;
				}
				if (medicineName == null || medicineName.isEmpty()) {
					skipped++;
					errors.add("Row " + (i + 1) + ": MED_NAME is blank");
					continue;
				}

				String strength = null;
				if (hasStrength) {
					strength = getString(row, dosageIdx, formatter);
				}
				if (strength == null || strength.trim().isEmpty()) {
					skipped++;
					errors.add("Row " + (i + 1) + ": DOSAGE is blank");
					continue;
				}
				String form = hasForm ? validateForm(getString(row, headers.get("form"), formatter)) : null;
				String defaultTiming = null;
				if (hasDefaultTiming) {
					defaultTiming = validateTiming(getString(row, timingIdx, formatter));
				}
				String frequency = hasFrequency ? normalizeFrequency(getString(row, frequencyIdx, formatter)) : null;
				if (frequency == null || frequency.isEmpty()) {
					skipped++;
					errors.add("Row " + (i + 1) + ": FREQUENCY is blank");
					continue;
				}
				String duration = hasDuration ? getString(row, durationIdx, formatter) : null;
				if (duration == null || duration.trim().isEmpty()) {
					skipped++;
					errors.add("Row " + (i + 1) + ": DURATION is blank");
					continue;
				}
				Integer durationDays = parseDuration(duration);
				if (hasDuration && durationDays == null) {
					skipped++;
					errors.add("Row " + (i + 1) + ": duration must be a whole number");
					continue;
				}
				if (hasDefaultTiming && defaultTiming == null) {
					skipped++;
					errors.add("Row " + (i + 1) + ": invalid timing. Use BEFORE_FOOD or AFTER_FOOD");
					continue;
				}

				MedicineMaster existing = mmrepo.getMedicineByMedicineNameAndHospitalId(medicineName, hospitalId);
				MedicineMaster savedMedicine;
				if (existing == null) {
					MedicineMaster mm = new MedicineMaster();
					mm.setHospitalId(hospitalId);
					mm.setMedicineName(medicineName);
					if (strength != null) mm.setStrength(strength);
					if (form != null) mm.setForm(form);
					if (defaultTiming != null) mm.setDefaultTiming(defaultTiming);
					mm.setActive(true);
					savedMedicine = mmrepo.save(mm);
					inserted++;
				} else {
					if (strength != null) existing.setStrength(strength);
					if (form != null) existing.setForm(form);
					if (defaultTiming != null) existing.setDefaultTiming(defaultTiming);
					savedMedicine = mmrepo.save(existing);
					updated++;
				}

				if (createTemplateFlow) {
					if (rowTemplateName == null || rowTemplateName.trim().isEmpty()) {
						return ResponseEntity.badRequest().body(new MessageResponse("template_name is required in Excel"));
					}
					String templateKey = rowTemplateName.trim() + "||" + (rowDescription == null ? "" : rowDescription.trim());
					PrescriptionTemplate createdTemplate = templatesByKey.get(templateKey);
					if (createdTemplate == null) {
						PrescriptionTemplate existingTemplate = ptrepo.getLatestTemplateByDoctorIdAndName(doctorId, rowTemplateName.trim());
						if (existingTemplate != null) {
							ptrepo.updateTemplate(rowTemplateName.trim(), rowDescription, true, Dateformat.getCurrentDatetime(), existingTemplate.getId());
							createdTemplate = existingTemplate;
						} else {
							PrescriptionTemplate template = new PrescriptionTemplate();
							template.setTemplate_name(rowTemplateName.trim());
							template.setDescription(rowDescription);
							template.setCreated_date(Dateformat.getCurrentDatetime());
							template.setDoctor_id(doctorId);
							template.setIs_active(true);
							createdTemplate = ptrepo.save(template);
						}
						templatesByKey.put(templateKey, createdTemplate);
					}
					if (!clearedTemplateIds.contains(createdTemplate.getId())) {
						ptmrepo.deleteByTemplateId(createdTemplate.getId());
						clearedTemplateIds.add(createdTemplate.getId());
					}
					if (frequency == null || frequency.isEmpty()) {
						skipped++;
						errors.add("Row " + (i + 1) + ": frequency is required when template_name is provided");
						continue;
					}
					if (defaultTiming == null || defaultTiming.isEmpty()) {
						skipped++;
						errors.add("Row " + (i + 1) + ": timing is required when template_name is provided");
						continue;
					}
					if (durationDays == null) {
						skipped++;
						errors.add("Row " + (i + 1) + ": duration is required when template_name is provided");
						continue;
					}

					PrescriptionTemplateMedicines templateMedicine = new PrescriptionTemplateMedicines();
					templateMedicine.setTemplateId(createdTemplate.getId());
					templateMedicine.setMedicine_id(savedMedicine.getId());
					templateMedicine.setDosage(strength);
					templateMedicine.setTiming(defaultTiming);
					templateMedicine.setInstructions(frequency);
					templateMedicine.setDuration_days(durationDays);
					templateMedicines.add(templateMedicine);
				}
			}

			if (createTemplateFlow && !templateMedicines.isEmpty()) {
				ptmrepo.saveAll(templateMedicines);
			}

			Map<String, Object> res = new HashMap<>();
			res.put("inserted", inserted);
			res.put("updated", updated);
			res.put("template_updated", createTemplateFlow);
			res.put("template_id", templatesByKey.size() == 1 ? templatesByKey.values().iterator().next().getId() : null);
			res.put("template_ids", templatesByKey.values().stream().map(PrescriptionTemplate::getId).collect(java.util.stream.Collectors.toList()));
			res.put("template_count", templatesByKey.size());
			res.put("template_medicine_count", templateMedicines.size());
			res.put("skipped", skipped);
			res.put("errors", errors);
			return ResponseEntity.ok(res);

		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(mapDbError(e)));
		}
	}



private Integer parseDuration(String duration) {
		if (duration == null || duration.trim().isEmpty()) return null;
		try {
			return Integer.parseInt(duration.trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}

private String normalizeFrequency(String frequency) {
	if (frequency == null) return null;
	String value = frequency.trim().toLowerCase(Locale.ROOT).replace(" ", "");
	String compact = value.replace("-", "").replace("_", "").replace("/", "");
	if (compact.matches("[01]{3}")) {
		String[] slots = { "morning", "afternoon", "night" };
		List<String> mapped = new ArrayList<>();
		for (int i = 0; i < compact.length(); i++) {
			if (compact.charAt(i) == '1') {
				mapped.add(slots[i]);
			}
		}
		return mapped.isEmpty() ? null : String.join(",", mapped);
	}
	return value.isEmpty() ? null : value;
}


	private String createStaffProfile(StaffDTO sdto) {
		String roleName = roleRepository.getRoleById(sdto.getRole_id());
		if (roleName == null) return "Role not found";

		User user;
		try {
			if (userRepository.existsByEmail(sdto.getEmail())) {
				user = userRepository.getByEmail(sdto.getEmail());
				ensureUserRole(user, roleName);
			} else {
				user = new User(sdto.getEmail(), encoder.encode(sdto.getPhone()), sdto.getEmail(), sdto.getPhone());
				user.setRoles(buildRoles(roleName));
				userRepository.save(user);
			}
		} catch (Exception e) {
			String msg = e.getMessage() == null ? "" : e.getMessage().toLowerCase(Locale.ROOT);
			if (msg.contains("user_roles") || msg.contains("primary")) {
				return "User already has role";
			}
			if (msg.contains("users.email")) {
				return "Email Already Exist";
			}
			return "User creation failed";
		}

		int userId = user.getId().intValue();
		String currentdatetime = Dateformat.getCurrentDatetime();

		if (roleName.contains("ROLE_DOCTOR")) {
			if (doctorRepository.existsByEmail(sdto.getEmail())) return "Doctor already exists";
			if (doctorRepository.existsByPhone(sdto.getPhone())) return "Doctor phone already exists";
			Doctors dobj = new Doctors();
			dobj.setUserId(userId);
			dobj.setHospitalId(sdto.getHospital_id());
			dobj.setFirst_name(sdto.getFirst_name());
			dobj.setLast_name(sdto.getLast_name());
			dobj.setPhone(sdto.getPhone());
			dobj.setEmail(sdto.getEmail());
			dobj.setCreated_at(currentdatetime);
			dobj.setUpdated_at(currentdatetime);
			dobj.setIs_profile(true);
			dobj.setSpecialization_id(sdto.getSpecialization_id());
			dobj.setQualification_id(sdto.getQualification_id());
			dobj.setIs_prepaid(false);
			dobj.setInc_gst(false);
			doctorRepository.save(dobj);
			syncRoleMenus(sdto.getHospital_id(), "ROLE_DOCTOR");
			return null;
		} else if (roleName.contains("ROLE_RECEPTION")) {
			if (recepRepo.existsByEmail(sdto.getEmail())) return "Receptionist already exists";
			if (recepRepo.existsByPhone(sdto.getPhone())) return "Receptionist phone already exists";
			Receptionist robj = new Receptionist();
			robj.setUserId(userId);
			robj.setHospitalId(sdto.getHospital_id());
			robj.setFirst_name(sdto.getFirst_name());
			robj.setLast_name(sdto.getLast_name());
			robj.setEmail(sdto.getEmail());
			robj.setPhone(sdto.getPhone());
			robj.setCreated_at(currentdatetime);
			robj.setUpdated_at(currentdatetime);
			robj.setIs_profile(true);
			recepRepo.save(robj);
			syncRoleMenus(sdto.getHospital_id(), "ROLE_RECEPTION");
			return null;
		} else if (roleName.contains("ROLE_NURSE")) {
			if (nurseRepo.existsByEmail(sdto.getEmail())) return "Nurse already exists";
			if (nurseRepo.existsByPhone(sdto.getPhone())) return "Nurse phone already exists";
			Nurses nobj = new Nurses();
			nobj.setUserId(userId);
			nobj.setHospitalId(sdto.getHospital_id());
			nobj.setFirst_name(sdto.getFirst_name());
			nobj.setLast_name(sdto.getLast_name());
			nobj.setGender(sdto.getGender());
			nobj.setEmail(sdto.getEmail());
			nobj.setPhone(sdto.getPhone());
			nobj.setQualification_id(sdto.getQualification_id());
			nobj.setCreated_at(currentdatetime);
			nobj.setUpdated_at(currentdatetime);
			nobj.setIs_profile(true);
			nobj.setIs_active(true);
			nurseRepo.save(nobj);
			syncRoleMenus(sdto.getHospital_id(), "ROLE_NURSE");
			return null;
		}
		return "Invalid role";
	}


	
	private void ensureUserRole(User user, String roleName) {
		boolean hasRole = user.getRoles().stream().anyMatch(r -> r.getRole().name().equals(roleName));
		if (!hasRole) {
			Role role = (Role) roleRepository.findByRole(ERole.valueOf(roleName))
					.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
			user.getRoles().add(role);
			userRepository.save(user);
		}
	}

	private Set<Role> buildRoles(String roleName) {
		Set<Role> roles = new HashSet<>();
		Role role = (Role) roleRepository.findByRole(ERole.valueOf(roleName))
				.orElseThrow(() -> new RuntimeException("Error: Role is not found."));
		roles.add(role);
		return roles;
	}

	private void syncRoleMenus(int hospitalId, String roleName) {
		Integer roleId = roleRepository.getRoleIdByRoleName(roleName);
		if (roleId == null) return;
		try {
			rrepo.deleteByHospitalIdRoleId(hospitalId, roleId);
			if (!roleName.equals("ROLE_NURSE")) {
				rrepo.syncRoleMenus(hospitalId, roleId);
			}
		} catch (Exception e) {
			System.out.println("Exception at role menus:" + e.getMessage());
		}
	}

	/*private ResponseEntity<?> createHospitalProfile(HospitalsDTO hdto) {
		if (hrepo.existsByPhone(hdto.getPhone())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Mobile Number Already Exist!"));
		}
		if (hrepo.existsByEmail(hdto.getEmail())) {
			return ResponseEntity.badRequest().body(new MessageResponse("Email Already Exist!"));
		}

		User user = new User(hdto.getEmail(), encoder.encode(hdto.getPhone()), hdto.getEmail(), hdto.getPhone());
		user.setRoles(buildRoles("ROLE_CLINIC"));
		userRepository.save(user);

		com.HealthCare.model.Hospitals h = new com.HealthCare.model.Hospitals();
		h.setUser_id(user.getId().intValue());
		h.setName(hdto.getName());
		h.setPhone(hdto.getPhone());
		h.setEmail(hdto.getEmail());
		h.setAddress(hdto.getAddress());
		Integer orgId = hdto.getOrganization_type_id();
		if (orgId != null && orgId > 0) {
			h.setOrganization_type_id(orgId);
		}
		h.setIsactive(true);
		hrepo.save(h);

		Integer roleId = roleRepository.getRoleIdByRoleName("ROLE_CLINIC");
		try {
			rrepo.deleteByHospitalIdRoleId(h.getId(), roleId);
			rrepo.syncRoleMenus(h.getId(), roleId);
		} catch (Exception e) {
			System.out.println("Exception at role menus:" + e.getMessage());
		}

		return ResponseEntity.ok(new MessageResponse("Hospital profile updated successfully!"));
	}*/

	private Map<String, Integer> buildHeaderMap(Row headerRow, DataFormatter formatter) {
		Map<String, Integer> headers = new HashMap<>();
		if (headerRow == null) return headers;
		for (int i = 0; i < headerRow.getLastCellNum(); i++) {
			String raw = formatter.formatCellValue(headerRow.getCell(i));
			if (raw == null) continue;
			String key = raw.trim().toLowerCase(Locale.ROOT).replace(" ", "_");
			if (!key.isEmpty()) headers.put(key, i);
		}
		return headers;
	}

	private String getString(Row row, Integer index, DataFormatter formatter) {
		if (index == null) return null;
		String value = formatter.formatCellValue(row.getCell(index));
		if (value == null) return null;
		String trimmed = value.trim();
		return trimmed.isEmpty() ? null : trimmed;
	}


	private String normalizeRole(String roleRaw) {
		if (roleRaw == null) return null;
		String r = roleRaw.trim().toUpperCase(Locale.ROOT);
		if (r.isEmpty()) return null;
		if (r.startsWith("ROLE_")) return r;
		switch (r) {
			case "DOCTOR":
				return "ROLE_DOCTOR";
			case "NURSE":
				return "ROLE_NURSE";
			case "RECEPTION":
			case "RECEPTIONIST":
				return "ROLE_RECEPTION";
			default:
				return null;
		}
	}

	private String extractMessage(Object body) {
		if (body == null) return "failed";
		if (body instanceof MessageResponse) {
			return ((MessageResponse) body).getMessage();
		}
		return String.valueOf(body);
	}

	private boolean isRowEmpty(Row row, DataFormatter formatter) {
		if (row == null) return true;
		int lastCell = row.getLastCellNum();
		if (lastCell <= 0) return true;
		for (int c = 0; c < lastCell; c++) {
			String val = formatter.formatCellValue(row.getCell(c));
			if (val != null && !val.trim().isEmpty()) {
				return false;
			}
		}
		return true;
	}

	private String mapDbError(Exception e) {
		Throwable root = e;
		while (root.getCause() != null && root.getCause() != root) {
			root = root.getCause();
		}
		String rootMsg = root.getMessage() != null ? root.getMessage() : e.getMessage();
		String constraint = null;
		if (root instanceof ConstraintViolationException) {
			constraint = ((ConstraintViolationException) root).getConstraintName();
		}
		if (constraint == null && rootMsg != null) {
			constraint = extractConstraintName(rootMsg);
		}
		if (rootMsg != null) {
			String msg = rootMsg.toLowerCase(Locale.ROOT);
			if (msg.contains("duplicate") || msg.contains("unique")) {
				return "Duplicate value violates unique constraint"
						+ (constraint != null ? " (" + constraint + ")" : "");
			}
			if (msg.contains("foreign key")) {
				return "Invalid reference id (foreign key)"
						+ (constraint != null ? " (" + constraint + ")" : "");
			}
			if (msg.contains("cannot be null") || msg.contains("not-null")) {
				return "Missing required database value"
						+ (constraint != null ? " (" + constraint + ")" : "");
			}
		}
		return "Database constraint violation"
				+ (constraint != null ? " (" + constraint + ")" : "");
	}

	private String extractConstraintName(String message) {
		if (message == null) return null;
		Pattern[] patterns = new Pattern[] {
				Pattern.compile("constraint \\[([^\\]]+)\\]"),
				Pattern.compile("constraint `([^`]+)`"),
				Pattern.compile("for key '([^']+)'"),
				Pattern.compile("for key `([^`]+)`")
		};
		for (Pattern p : patterns) {
			Matcher m = p.matcher(message);
			if (m.find()) {
				return m.group(1);
			}
		}
		return null;
	}

	private String validateForm(String form) {
		if (form == null) return null;
		switch (form.toUpperCase().trim()) {
			case "TABLET":    return "TABLET";
			case "CAPSULE":   return "CAPSULE";
			case "SYRUP":     return "SYRUP";
			case "INJECTION": return "INJECTION";
			default:          return null;
		}
	}

	private String validateTiming(String timing) {
		if (timing == null) return null;
		switch (timing.toUpperCase().trim().replace(" ", "_")) {
			case "BEFORE_FOOD": return "BEFORE_FOOD";
			case "AFTER_FOOD":  return "AFTER_FOOD";
			default:            return null;
		}
	}
}
