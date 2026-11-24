package com.dileep.tb.hold;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateSeatHoldRequest {

	private List<Long> seatIds;
	
}
