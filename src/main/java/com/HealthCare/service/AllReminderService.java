package com.HealthCare.service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import com.HealthCare.comm.Dateformat;
import com.HealthCare.model.ReminderLog;
import com.HealthCare.model.Reminders;
import com.HealthCare.repository.MedicalRecordsRepository;
import com.HealthCare.repository.RemindersRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;


@Service
@RequiredArgsConstructor
@Slf4j
public class AllReminderService {

	
	@Autowired
	MedicalRecordsRepository mmrepo;
	
	@Autowired
	EmailNotificationService notificationService;
	
	@Autowired
	WhatsappNotificationService waService;
	
	@Autowired
	RemindersRepository rrepo;
	
    @Scheduled(cron = "0 */1 * * * ?") // every 1 minute
    public void sendNotifications() {
    	
    	try {
    	
            List<Map<String, Object>> records = mmrepo.findActiveReminders(); 

            System.out.println("in size:"+records.size());

            
            for (Map<String, Object> row : records) {
            	Long hospitalid=Long.parseLong(row.get("hospital_id").toString());
                Long patientId = Long.parseLong(row.get("patient_id").toString());
                String patient_name=row.get("patient_name").toString();
                String hospital=row.get("hospital_name").toString(); 
                String doctor=row.get("doctor_name").toString();
                String reminder_type = row.get("reminder_type").toString();
                String section_header = row.get("section_header").toString(); 
                String main_message = row.get("main_message").toString();
                
                Boolean email = Integer.parseInt(row.get("notify_email").toString()) == 1;
                Boolean whatsapp = Integer.parseInt(row.get("notify_whatsapp").toString()) == 1;
                Boolean sms = Integer.parseInt(row.get("notify_sms").toString()) == 1;
                
                String email_id=row.get("email_id").toString();
                String phone=row.get("phone").toString();
                String date=row.get("sch_date").toString();
                String time=row.get("sch_time").toString();

                System.out.println("in loop:"+patient_name+ "email status:"+email+" wa status:"+whatsapp);
                 
                if(email) {
                    System.out.println("in email:"+patient_name);

                	
                	 String message="";                
                     if(reminder_type.contains("APPOINTMENT")) {
                         System.out.println("in appointment:"+patient_name);

//                     	message="Dear "+patient_name+",\n"
//                     			+ "\n"
//                     			+ "This is a reminder of your upcoming appointment.\n"
//                     			+ main_message
//                     			+ "Please arrive 10 minutes early for a smooth check-in.\n"
//                     			+ "\n"
//                     			+ "Thank you, \n"
//                     			+ hospital+"\n"
//                     			+ "";
                         
                          message = 
                        		 "<!DOCTYPE html>" +
                        		 "<html>" +
                        		 "<head>" +
                        		 "  <meta charset='UTF-8'>" +
                        		 "  <title>Appointment Reminder</title>" +
                        		 "</head>" +
                        		 "<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>" +

                        		 "  <table width='100%' cellpadding='0' cellspacing='0' style='background-color:#f4f6f9;padding:20px 0;'>" +
                        		 "    <tr>" +
                        		 "      <td align='center'>" +

                        		 "        <table width='600' cellpadding='0' cellspacing='0' style='background:#ffffff;border-radius:8px;overflow:hidden;box-shadow:0 4px 10px rgba(0,0,0,0.05);'>" +

                        		 "          <tr>" +
                        		 "            <td style='background-color:#0d6efd;padding:20px;text-align:center;color:#ffffff;'>" +
                        		 "              <h2 style='margin:0;'>" + hospital + "</h2>" +
                        		 "              <p style='margin:5px 0 0;font-size:14px;'>Appointment Reminder</p>" +
                        		 "            </td>" +
                        		 "          </tr>" +

                        		 "          <tr>" +
                        		 "            <td style='padding:30px;color:#333333;font-size:15px;line-height:1.6;'>" +
                        		 "              <p>Dear <strong>" + patient_name + "</strong>,</p>" +
                        		 "              <p>This is a friendly reminder regarding your upcoming appointment with us.</p>" +

                        		 "              <div style='background:#f8f9fa;border-left:4px solid #0d6efd;padding:15px;margin:20px 0;border-radius:4px;'>" +
                        		                  main_message +
                        		 "              </div>" +

                        		 "              <p>Please arrive at least <strong>10 minutes early</strong> for a smooth registration process.</p>" +
                        		 "              <p>If you need to reschedule or have any queries, please contact our support team.</p>" +

                        		 "              <p style='margin-top:30px;'>We look forward to serving you.</p>" +
                        		 "              <p><strong>Warm Regards,</strong><br>" +
                        		                  hospital + "<br>" +
                        		 "              Patient Care Team</p>" +
                        		 "            </td>" +
                        		 "          </tr>" +

                        		 "          <tr>" +
                        		 "            <td style='background:#f1f3f5;padding:15px;text-align:center;font-size:12px;color:#6c757d;'>" +
                        		 "              © " + java.time.Year.now() + " " + hospital + ". All Rights Reserved.<br>" +
                        		 "              This is an automated message. Please do not reply to this email." +
                        		 "            </td>" +
                        		 "          </tr>" +

                        		 "        </table>" +

                        		 "      </td>" +
                        		 "    </tr>" +
                        		 "  </table>" +

                        		 "</body>" +
                        		 "</html>";
                     }else if(reminder_type.contains("FOLLOWUP")) {
                    	 
//                    	 message="Dear "+patient_name+",\n"
//                    	 		+ " \n"
//                    	 		+ " This is a friendly reminder about your scheduled follow-up visit\n"
//                    	 		+ main_message
//                    	 		+ " \n"
//                    	 		+ " Please ensure you arrive 10 minutes early.If you are unable to attend, kindly inform us in advance.\n"
//                    	 		+ " \n"
//                    	 		+ " Thank you,\n" 
//                     			+ hospital+"\n";
                    	 
                    	 message = 
                    			 "<!DOCTYPE html>" +
                    			 "<html>" +
                    			 "<head>" +
                    			 "  <meta charset='UTF-8'>" +
                    			 "  <title>Follow-Up Visit Reminder</title>" +
                    			 "</head>" +
                    			 "<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>" +

                    			 "  <table width='100%' cellpadding='0' cellspacing='0' style='background-color:#f4f6f9;padding:20px 0;'>" +
                    			 "    <tr>" +
                    			 "      <td align='center'>" +

                    			 "        <table width='600' cellpadding='0' cellspacing='0' style='background:#ffffff;border-radius:8px;overflow:hidden;box-shadow:0 4px 10px rgba(0,0,0,0.05);'>" +

                    			 "          <tr>" +
                    			 "            <td style='background-color:#198754;padding:20px;text-align:center;color:#ffffff;'>" +
                    			 "              <h2 style='margin:0;'>" + hospital + "</h2>" +
                    			 "              <p style='margin:5px 0 0;font-size:14px;'>Follow-Up Visit Reminder</p>" +
                    			 "            </td>" +
                    			 "          </tr>" +

                    			 "          <tr>" +
                    			 "            <td style='padding:30px;color:#333333;font-size:15px;line-height:1.6;'>" +
                    			 "              <p>Dear <strong>" + patient_name + "</strong>,</p>" +
                    			 "              <p>This is a friendly reminder regarding your scheduled follow-up visit with us.</p>" +

                    			 "              <div style='background:#f8f9fa;border-left:4px solid #198754;padding:15px;margin:20px 0;border-radius:4px;'>" +
                    			                  main_message +
                    			 "              </div>" +

                    			 "              <p>Please ensure you arrive at least <strong>10 minutes early</strong> for a smooth check-in process.</p>" +
                    			 "              <p>If you are unable to attend, kindly inform us in advance so that we may assist you with rescheduling.</p>" +

                    			 "              <p style='margin-top:30px;'>We appreciate your continued trust in our care.</p>" +
                    			 "              <p><strong>Warm Regards,</strong><br>" +
                    			                  hospital + "<br>" +
                    			 "              Patient Care Team</p>" +
                    			 "            </td>" +
                    			 "          </tr>" +

                    			 "          <tr>" +
                    			 "            <td style='background:#f1f3f5;padding:15px;text-align:center;font-size:12px;color:#6c757d;'>" +
                    			 "              © " + java.time.Year.now() + " " + hospital + ". All Rights Reserved.<br>" +
                    			 "              This is an automated message. Please do not reply to this email." +
                    			 "            </td>" +
                    			 "          </tr>" +

                    			 "        </table>" +

                    			 "      </td>" +
                    			 "    </tr>" +
                    			 "  </table>" +

                    			 "</body>" +
                    			 "</html>";
                    	 
                     }
                     
                     String reminder_date=new Dateformat().getCurrentDate();
//                     
//                     // Prevent duplicate reminder
                    if(rrepo.existsByPatientAndReminderType(patientId,reminder_type,"EMAIL",reminder_date)>0) {
                 	   continue; 
                    }
                    
                    String responce=notificationService.sendEmailReminder(message,section_header,email_id);
                    if(responce.contains("success")) {
                        rrepo.save(new Reminders(hospitalid,patientId,reminder_type,"EMAIL",reminder_date,false,responce));
                    }else {
                        rrepo.save(new Reminders(hospitalid,patientId,reminder_type,"EMAIL",reminder_date,true,responce));
                    }
                }
                
                if(sms) {
                	
                }
                
                if(whatsapp) {
                	
                	String text="";
                	String url="";
                	
                	if(reminder_type.contains("APPOINTMENT")) {
                		
                		text="confirm__appointment";
     
                		String params = "\""+patient_name+"\","
                	              + "\""+doctor+"\","
                	              + "\""+date+"\","
                	              + "\""+time+"\","
                	              + "\""+hospital+"\"";
                		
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
                		
                	}else if(reminder_type.contains("FOLLOWUP")) {
                		
                		text="mrridsys_upcoming_visit";
                		
                		String params = "\""+patient_name+"\","
              	              + "\""+doctor+"\","
              	              + "\""+date+"\","
              	              + "\""+time+"\","
              	              + "\""+hospital+"\"";
                		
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
                		
                	}
                	
                	String reminder_date=new Dateformat().getCurrentDate();
//                  
//                  // Prevent duplicate reminder
                	if(rrepo.existsByPatientAndReminderType(patientId,reminder_type,"WHATSAPP",reminder_date)>0) {
              	   continue; 
                	}
                	
                	String responce=waService.sendWhatsappReminder(phone, url);
                	if(responce.contains("200")) {
                     rrepo.save(new Reminders(hospitalid,patientId,reminder_type,"WHATSAPP",reminder_date,false,responce));
                	}else {
                     rrepo.save(new Reminders(hospitalid,patientId,reminder_type,"WHATSAPP",reminder_date,true,responce));
                	}
                	 
                }
               
               
            }

            log.info("all notification cron executed");
		} catch (Exception e) {
			System.out.println("Exception at all reminder cron schedule:"+e.getMessage());
		}

        
    }
	
}
