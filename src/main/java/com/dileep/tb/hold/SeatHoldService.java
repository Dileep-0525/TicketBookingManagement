package com.dileep.tb.hold;

import java.util.List;

import com.dileep.tb.entity.SeatHoldItemEntity;

public interface SeatHoldService {

	SeatHoldResponse createHold(Long showId, Long userId, CreateSeatHoldRequest request, String idempotencyKey);

	SeatHoldResponse getHold(String holdReference, Long userId);

	ReleaseSeatHoldResponse releaseHold(String holdReference, Long userId);

	void expireHold(Long holdId);

	void releaseExpiredHolds();

	SeatHoldItemEntity addHoldItems(Long holdId, List<Long> showSeatIds);

	SeatHoldItemEntity getHoldItems(Long holdId);

	void deleteHoldItems(Long holdId);

}
