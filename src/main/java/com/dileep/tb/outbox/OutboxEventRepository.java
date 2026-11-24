package com.dileep.tb.outbox;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import jakarta.persistence.LockModeType;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent, Long> {

	List<OutboxEvent> findPendingEvents(OutboxStatus status, Pageable pageable);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<OutboxEvent> findByIdForUpdate(Long id);

	List<OutboxEvent> findByStatus(OutboxStatus status);

	List<OutboxEvent> findByStatus(OutboxStatus status, Pageable pageable);

	List<OutboxEvent> findByAggregateTypeAndAggregateId(String aggregateType, String aggregateId);

	void deletePublishedEvents(Instant before);

}
