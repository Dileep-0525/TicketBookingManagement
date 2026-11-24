package com.dileep.tb.audit;

import java.time.Instant;
import java.util.List;

public interface AuditService {

	AuditLog createAuditLog(Long userId, String action, String entityType, Long entityId, String oldValue,
			String newValue, String ipAddress);

	AuditLog getAuditLog(Long id);

	List<AuditLog> getUserAuditLogs(Long userId);

	List<AuditLog> getEntityAuditLogs(String entityType, Long entityId);

	List<AuditLog> getAuditLogs(Instant from, Instant to);

	void deleteAuditLog(Long id);

}
