package com.dileep.tb.idempotency;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import com.dileep.tb.common.enums.IdempotencyStatus;

public interface IdempotencyKeyRepository {

	Optional<IdempotencyKey> findByUserIdAndIdempotencyKey(Long userId, String idempotencyKey);

	List<IdempotencyKey> findByStatus(IdempotencyStatus status);

	List<IdempotencyKey> findByExpiresAtBefore(Instant expiresAt);

	boolean existsByUserIdAndIdempotencyKey(Long userId, String idempotencyKey);

	void deleteByExpiresAtBefore(Instant expiresAt);

}
