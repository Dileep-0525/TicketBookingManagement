package com.dileep.tb.outbox;

import java.time.Instant;
import java.util.List;

public interface OutboxService {

	void saveEvent(String aggregateType, String aggregateId, String eventType, Object payload);

	List<OutboxEvent> getPendingEvents(int batchSize);

	void markPublished(Long eventId);

	void markFailed(Long eventId);

	OutboxEvent createEvent(String aggregateType, String aggregateId, String eventType, Object payload);

	OutboxEvent getEvent(Long id);

	void publishEvent(Long id);

	void incrementRetryCount(Long id);

	void deleteOldEvents(Instant before);

}
