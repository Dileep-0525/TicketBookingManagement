package com.dileep.tb.idempotency;

import java.time.Duration;
import java.util.Optional;

public interface IdempotencyService {

//	Optional<IdempotencyResult> find(Long userId, String key);

	void save(Long userId, String key, String requestHash, Object response);

	Optional<IdempotencyKey> findExisting(Long userId, String idempotencyKey);

	String generateRequestHash(Object request);

	void validateRequestHash(IdempotencyKey existing, String requestHash);

	void save(Long userId, String idempotencyKey, String requestHash, int responseStatus, String responseBody,
			Duration ttl);

	void markCompleted(Long userId, String idempotencyKey, int responseStatus, String responseBody);

	void createIdempotencyKey(Long userId, String key, String requestHash);

	void getIdempotencyKey(Long userId, String key);

	void validateIdempotencyKey(Long userId, String key, String requestHash);

	void markProcessing(Long id);

	void markCompleted(Long id, Integer responseStatus, String responseBody);

	void markFailed(Long id);

	void deleteExpiredKeys();

	void isAlreadyProcessed(Long userId, String key);

}
