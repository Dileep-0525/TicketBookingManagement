package com.dileep.tb.hold;

import java.util.List;

public interface SeatHoldService {

	SeatHoldResponse createHold(Long showId, Long userId, CreateSeatHoldRequest request, String idempotencyKey);

	SeatHoldResponse getHold(String holdReference, Long userId);

	ReleaseSeatHoldResponse releaseHold(String holdReference, Long userId);

	void expireHold(Long holdId);

	void releaseExpiredHolds();

	SeatHoldItem addHoldItems(Long holdId, List<Long> showSeatIds);

	SeatHoldItem getHoldItems(Long holdId);

	void deleteHoldItems(Long holdId);

}
