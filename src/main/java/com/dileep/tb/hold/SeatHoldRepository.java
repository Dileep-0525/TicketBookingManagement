package com.dileep.tb.hold;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.dileep.tb.common.enums.SeatHoldStatus;
import com.dileep.tb.entity.SeatHoldEntity;

import jakarta.persistence.LockModeType;

public interface SeatHoldRepository extends JpaRepository<SeatHoldEntity, Long> {

	Optional<SeatHoldEntity> findByHoldReference(String holdReference);

	Optional<SeatHoldEntity> findByHoldReferenceAndUserId(String holdReference, Long userId);

	List<SeatHoldEntity> findByStatusAndExpiresAtBefore(SeatHoldStatus status, Instant time);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<SeatHoldEntity> findByIdForUpdate(Long holdId);

}
