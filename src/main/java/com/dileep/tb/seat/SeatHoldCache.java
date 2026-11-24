package com.dileep.tb.seat;

import java.time.Duration;
import java.util.Optional;

public interface SeatHoldCache {

	boolean createHold(Long showId, Long seatId, String holdReference, Duration ttl);

	Optional<String> getHold(Long showId, Long seatId);

	void releaseHold(Long showId, Long seatId);
}
