package com.HealthCare.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.ReminderLog;
import com.HealthCare.repository.MedicalRecordsRepository;
import com.HealthCare.repository.ReminderLogRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicationReminderService {

	@Autowired
	MedicalRecordsRepository mmrepo;
	
	@Autowired
	EmailNotificationService notificationService;
	
	@Autowired
	WhatsappNotificationService waservice;
	
	@Autowired
	ReminderLogRepository reminderLogRepository;
	
//	@Scheduled(cron = "0 0 8,13,20 * * ?", zone = "Asia/Kolkata")
    @Scheduled(cron = "0 */1 * * * ?") // every 1 minute
    public void sendMedicineReminder() {
    	
    	try {
    		
    		
           List<Map<String, Object>> records = mmrepo.findActivePrescriptions();

           System.out.println("medication cron size:"+records.size());

           for (Map<String, Object> row : records) {
                
            	String hospital = row.get("hospital_name").toString();
                Long patientId = Long.parseLong(row.get("patient_id").toString());
            	String patient_name = row.get("patient_name").toString();
            	
                System.out.println("medication cron patient:"+patient_name);

            	
            	String doctor_name = row.get("doctor_name").toString()+" on "+ row.get("prescription_date").toString();
                Long prescriptionId = Long.parseLong(row.get("prescription_id").toString());
                String slot=row.get("current_slot").toString();
                String medicines=row.get("slot_medicines").toString();
                String email_id =row.get("email_id").toString();
                String phone = row.get("phone").toString();
                Boolean email = Integer.parseInt(row.get("notify_email").toString()) == 1;
                Boolean whatsapp = Integer.parseInt(row.get("notify_whatsapp").toString()) == 1;
                Boolean sms = Integer.parseInt(row.get("notify_sms").toString()) == 1;

                
                
                if(email) {
//                String message="Dear "+patient_name+",\n"
//            			+ "\n"
//            			+ "This is a reminder to take your "+slot+" medicines:"
//            			+ medicines
//            			+ "\n"
//            			+"Please take them as prescribed by Dr."+doctor_name
//            			+ "Thank you, \n"
//            			+ hospital+"\n"
//            			+ "";
                
                	String message = 
                			"<!DOCTYPE html>" +
                			"<html>" +
                			"<head>" +
                			"  <meta charset='UTF-8'>" +
                			"  <title>Medication Reminder</title>" +
                			"</head>" +
                			"<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>" +

                			"  <table width='100%' cellpadding='0' cellspacing='0' style='background-color:#f4f6f9;padding:20px 0;'>" +
                			"    <tr>" +
                			"      <td align='center'>" +

                			"        <table width='600' cellpadding='0' cellspacing='0' style='background:#ffffff;border-radius:8px;overflow:hidden;box-shadow:0 4px 10px rgba(0,0,0,0.05);'>" +

                			"          <tr>" +
                			"            <td style='background-color:#fd7e14;padding:20px;text-align:center;color:#ffffff;'>" +
                			"              <h2 style='margin:0;'>" + hospital + "</h2>" +
                			"              <p style='margin:5px 0 0;font-size:14px;'>Medication Reminder</p>" +
                			"            </td>" +
                			"          </tr>" +

                			"          <tr>" +
                			"            <td style='padding:30px;color:#333333;font-size:15px;line-height:1.6;'>" +

                			"              <p>Dear <strong>" + patient_name + "</strong>,</p>" +

                			"              <p>This is a reminder to take your <strong>" + slot + "</strong> medicines as prescribed.</p>" +

                			"              <div style='background:#fff3e6;border-left:4px solid #fd7e14;padding:15px;margin:20px 0;border-radius:4px;'>" +
                			                 medicines +
                			"              </div>" +

                			"              <p>Please take the above medications exactly as advised by <strong>Dr. " + doctor_name + "</strong>.</p>" +
                			"              <p>If you experience any discomfort or have concerns, please contact our medical team immediately.</p>" +

                			"              <p style='margin-top:30px;'>Your health and well-being are our priority.</p>" +

                			"              <p><strong>Warm Regards,</strong><br>" +
                			                 hospital + "<br>" +
                			"              Patient Care Team</p>" +

                			"            </td>" +
                			"          </tr>" +

                			"          <tr>" +
                			"            <td style='background:#f1f3f5;padding:15px;text-align:center;font-size:12px;color:#6c757d;'>" +
                			"              © " + java.time.Year.now() + " " + hospital + ". All Rights Reserved.<br>" +
                			"              This is an automated medication reminder. Please do not reply to this email." +
                			"            </td>" +
                			"          </tr>" +

                			"        </table>" +

                			"      </td>" +
                			"    </tr>" +
                			"  </table>" +

                			"</body>" +
                			"</html>";
              
                String reminder_date=new Dateformat().getCurrentDate();
                
                // Prevent duplicate reminder
               if(reminderLogRepository.existsByPatientAndSlot(patientId, slot,reminder_date,"EMAIL")>0) {
            	   continue; 
               }

               	notificationService.sendEmailReminder(message,"Medication Reminder",email_id);

                reminderLogRepository.save(
                    new ReminderLog(patientId, prescriptionId, medicines, reminder_date, slot,"EMAIL")
                );
            }
            
            
            if(sms) {
            	
            }
            
            if(whatsapp) {
            	
            	String text="";
            	String url="";
            	
        			String params = "\""+patient_name+"\","
        	              + "\""+slot+"\","
        	              + "\""+medicines+"\","
        	              + "\""+doctor_name+"\","
        	              + "\""+hospital+"\"";
            		
            		text="mrridsys_medicine_reminder";
 
            		UriComponentsBuilder builder = UriComponentsBuilder
            		        .fromHttpUrl("http://bhashsms.com/api/sendmsgutil.php")
            		        .queryParam("user", "MRRIDSYS")
            		        .queryParam("pass", "123456")
            		        .queryParam("sender", "BUZWAP")
            		        .queryParam("phone", phone)
            		        .queryParam("text", text)
            		        .queryParam("priority", "wa")
            		        .queryParam("stype", "normal")
            		        .queryParam("Params", params);

            			url = builder.toUriString();
            	   
            			String reminder_date=new Dateformat().getCurrentDate();
                     
                     // Prevent duplicate reminder 
                    if(reminderLogRepository.existsByPatientAndSlot(patientId, slot,reminder_date,"WHATSAPP")>0) {
                 	   continue;  
                    }

                    waservice.sendWhatsappReminder(phone, url);

                     reminderLogRepository.save(
                         new ReminderLog(patientId, prescriptionId, medicines, reminder_date, slot,"WHATSAPP")
                     );
            	
            } 

            log.info("medication cron executed"); 
            

        
    
	}
    	}catch(Exception e) {
    		
    	}
	}
}

