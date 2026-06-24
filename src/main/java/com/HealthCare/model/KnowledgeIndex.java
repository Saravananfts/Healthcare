package com.HealthCare.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "knowledge_index")
public class KnowledgeIndex {

	@Id
    @Column(name = "knowledge_id")
    private Integer knowledgeId;

    @Column(name = "indexed_words")
    private String indexedWords;

	public Integer getKnowledgeId() {
		return knowledgeId;
	}

	public void setKnowledgeId(Integer knowledgeId) {
		this.knowledgeId = knowledgeId;
	}

	public String getIndexedWords() {
		return indexedWords;
	}

	public void setIndexedWords(String indexedWords) {
		this.indexedWords = indexedWords;
	}

	public KnowledgeIndex() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
	
}
