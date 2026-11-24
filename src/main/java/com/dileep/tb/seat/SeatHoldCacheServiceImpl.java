package com.dileep.tb.seat;

import java.time.Duration;
import java.util.Optional;

public class SeatHoldCacheServiceImpl implements SeatHoldCache{

	@Override
	public boolean createHold(Long showId, Long seatId, String holdReference, Duration ttl) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Optional<String> getHold(Long showId, Long seatId) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public void releaseHold(Long showId, Long seatId) {
		// TODO Auto-generated method stub
		
	}

}
