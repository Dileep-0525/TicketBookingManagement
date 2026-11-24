package com.dileep.tb.hold;

import java.util.List;

public interface SeatHoldMapper {

	SeatHoldResponse toResponse(SeatHold hold, List<SeatHoldItem> items);

	SeatHoldItemResponse toItemResponse(SeatHoldItem item);

}
