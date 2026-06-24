package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "synonym_dictionary")
public class SynonymDictionary {
	
	  	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(name = "word", nullable = false, length = 100)
	    private String word;

	    @Column(name = "synonym", nullable = false, length = 100)
	    private String synonym;

	    @Column(name = "is_active")
	    private Boolean isActive = true;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getWord() {
			return word;
		}

		public void setWord(String word) {
			this.word = word;
		}

		public String getSynonym() {
			return synonym;
		}

		public void setSynonym(String synonym) {
			this.synonym = synonym;
		}

		public Boolean getIsActive() {
			return isActive;
		}

		public void setIsActive(Boolean isActive) {
			this.isActive = isActive;
		}

		public SynonymDictionary() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	
}
