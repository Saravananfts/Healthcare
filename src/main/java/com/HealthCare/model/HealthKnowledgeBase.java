package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "health_knowledge_base")
public class HealthKnowledgeBase {

	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    private String keywords;

	    @Column(columnDefinition = "TEXT")
	    private String response_text;

	    private String severity_level; 

	    private boolean doctor_required;
	    private String intent_type;

	    @Column(name="is_active")
	    private boolean isactive;

	    
	    
		public String getIntent_type() {
			return intent_type;
		}

		public void setIntent_type(String intent_type) {
			this.intent_type = intent_type;
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getKeywords() {
			return keywords;
		}

		public void setKeywords(String keywords) {
			this.keywords = keywords;
		}

		public String getResponse_text() {
			return response_text;
		}

		public void setResponse_text(String response_text) {
			this.response_text = response_text;
		}

		public String getSeverity_level() {
			return severity_level;
		}

		public void setSeverity_level(String severity_level) {
			this.severity_level = severity_level;
		}

		public boolean isDoctor_required() {
			return doctor_required;
		}

		public void setDoctor_required(boolean doctor_required) {
			this.doctor_required = doctor_required;
		}

		

		public boolean isIsactive() {
			return isactive;
		}

		public void setIsactive(boolean isactive) {
			this.isactive = isactive;
		}

		public HealthKnowledgeBase() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	
}
