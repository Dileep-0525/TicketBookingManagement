package com.dileep.tb.seat;

import com.dileep.tb.entity.SeatHoldEntity;
import com.dileep.tb.hold.CreateSeatHoldRequest;
import com.dileep.tb.hold.SeatHoldResponse;

public interface SeatHoldService {

	SeatHoldResponse createHold(Long showId, Long userId, CreateSeatHoldRequest request, String idempotencyKey);

	SeatHoldResponse getHold(String holdReference, Long userId);

	void releaseHold(String holdReference, Long userId);

	void getHoldByReference(String holdReference);

	void getUserHold(String holdReference, Long userId);

	void getUserHolds(Long userId);

	void getShowHolds(Long showId);

	void updateHold(Long id, SeatHoldEntity entity);

	void releaseHold(Long id, Long userId);

	void expireHold(Long id);

	void expireExpiredHolds();

	void convertHoldToBooking(Long holdId);

	void deleteHold(Long id);

	void validateHold(Long holdId);

	void validateHoldOwnership(SeatHoldEntity hold, Long userId);

	void validateHoldNotExpired(SeatHoldEntity hold);

	void isHoldExpired(SeatHoldEntity hold);

}
