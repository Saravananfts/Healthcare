package com.HealthCare.service;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService {
	 public String sendEmailReminder(String message,String subject,String email) {
		String responce="";
		 try {
			 	
			 	responce=sendSimpleEmail(message, subject, email);
			 
		        System.out.println("Sending  : " + message);
		       			 
		} catch (Exception e) {
			// TODO: handle exception
		}
	        return responce;
	    }
	 
	 public String sendSimpleEmail(String body, String subject, String toEmail) {
			try {

				
				final String user = "no-reply.rnet@ridsys.in";//change accordingly
				final String pass = "mkIBXbjrT&;J";
	 
		        Properties props = new Properties();
		        props.put("mail.smtp.host", "mail.ridsys.in");//change accordingly
		        props.put("mail.smtp.auth", "true");
		        props.put("mail.smtp.port", "587");
		        Session session = Session.getInstance(props,
		                new javax.mail.Authenticator() {
		            protected PasswordAuthentication getPasswordAuthentication() {
		                return new PasswordAuthentication(user, pass);
		            }
		        });
		       
		            MimeMessage message = new MimeMessage(session);
		            message.setFrom(new InternetAddress(user));
		            message.setSubject(subject);
		            message.setText(body);
		            message.addHeader("MIME-Version", "1.0\\r\\n");
		            message.addHeader("Content-Type", "text/html");
		            message.addHeader("charset=", "ISO-8859-1\\r\\n");
		            
		         message.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
		         Transport.send(message);

				return "Mail Sent successfully";
			}catch(Exception e) {
				System.out.println("Exception at sendSimpleEmail : "+e.getMessage());
				return e.getMessage();
			}
		}
}
