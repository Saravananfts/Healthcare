package com.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HealthCare.model.ChatbotAuditLog;

public interface ChatbotAuditRepository extends JpaRepository<ChatbotAuditLog, Long>{

}
