package com.HealthCare.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "chatbot_audit_log")
public class ChatbotAuditLog {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer session_id;

    @Column(columnDefinition = "TEXT")
    private String user_message;

    private String matched_keywords;

    private Integer kb_id;

    private String severity_level;

    @Column(columnDefinition = "TEXT")
    private String response_given;

    private LocalDateTime created_at = LocalDateTime.now();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getSession_id() {
		return session_id;
	}

	public void setSession_id(Integer i) {
		this.session_id = i;
	}

	public String getUser_message() {
		return user_message;
	}

	public void setUser_message(String user_message) {
		this.user_message = user_message;
	}

	public String getMatched_keywords() {
		return matched_keywords;
	}

	public void setMatched_keywords(String matched_keywords) {
		this.matched_keywords = matched_keywords;
	}

	public Integer getKb_id() {
		return kb_id;
	}

	public void setKb_id(Integer kb_id) {
		this.kb_id = kb_id;
	}

	public String getSeverity_level() {
		return severity_level;
	}

	public void setSeverity_level(String severity_level) {
		this.severity_level = severity_level;
	}

	public String getResponse_given() {
		return response_given;
	}

	public void setResponse_given(String response_given) {
		this.response_given = response_given;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	} 

	public ChatbotAuditLog() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
	
}
