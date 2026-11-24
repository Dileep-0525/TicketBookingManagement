package com.dileep.tb.audit;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

	List<AuditLog> findByUserId(Long userId);

	List<AuditLog> findByEntityTypeAndEntityId(String entityType, Long entityId);

	List<AuditLog> findByAction(String action);

	List<AuditLog> findByCreatedAtBetween(Instant from, Instant to);

}
