package com.HealthCare.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class WhatsappNotificationService {
	
	private final RestTemplate restTemplate = new RestTemplate();


	public String sendWhatsappReminder(String phone,String url) {
		String responce="";
		 try {
			 
		        System.out.println("Sending URL : " + url);
			 
			 	responce=sendWhatsapp(phone,url);
			 
		        System.out.println("Sending  : " + phone);
		       			 
		} catch (Exception e) {
			// TODO: handle exception
		}
	        return responce;
	    }
	
	public String sendWhatsapp(String phone,String url) {
        StringBuffer response = new StringBuffer();

		try {
			URL obj = new URL(url);
	        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	        con.setRequestMethod("GET");
	        int responseCode = con.getResponseCode();
	        
	        if (responseCode == HttpURLConnection.HTTP_OK) { 
                BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                String inputLine;

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
                System.out.println(response.toString());
            } else {
                System.out.println("GET request not worked");
            }
		}catch(Exception e) {
			System.out.println("Error at whats app msg : "+e.getMessage());
		}
		return response.toString();
		

//		try {
//
//
//
//			// Make HTTP GET request
//			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
//
//			// Log and return
//			System.out.println("SMS API response: " + response.getBody());
//			return response.getBody();
//
//		} catch (Exception e) {
//			System.out.println("Exception while sending SMS: " + e.getMessage());
//			return null;
//		}
	}
	
}
