package com.dileep.tb.hold;

import java.util.List;

import com.dileep.tb.entity.SeatHoldEntity;
import com.dileep.tb.entity.SeatHoldItemEntity;

public interface SeatHoldMapper {

	SeatHoldResponse toResponse(SeatHoldEntity hold, List<SeatHoldItemEntity> items);

	SeatHoldItemResponse toItemResponse(SeatHoldItemEntity item);

}
