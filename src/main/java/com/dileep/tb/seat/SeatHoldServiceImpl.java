package com.dileep.tb.seat;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dileep.tb.entity.SeatHoldEntity;
import com.dileep.tb.entity.ShowSeatEntity;
import com.dileep.tb.enums.ShowTypeEnum;
import com.dileep.tb.hold.CreateSeatHoldRequest;
import com.dileep.tb.hold.SeatHoldRepository;
import com.dileep.tb.hold.SeatHoldResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SeatHoldServiceImpl implements SeatHoldService {

	private final ShowSeatRepository showSeatRepository;
	
	private final SeatHoldRepository seatHoldRepository;
	
	@Transactional
	@Override
	public SeatHoldResponse createHold(Long showId, Long userId, CreateSeatHoldRequest request, String idempotencyKey) {
//		checkIdempotency(...);

//	    validateShow(showId);

		List<Long> seatIds = request.getSeatIds().stream().sorted().toList();

		List<ShowSeatEntity> seats = showSeatRepository.findSeatsForUpdate(showId, seatIds);

		validateAllSeatsPresent(seats, seatIds);

		validateAllSeatsAvailable(seats);

		SeatHoldEntity hold = createHoldEntity(showId, userId);

		seatHoldRepository.save(hold);

		createHoldEntity(hold, seats);

		seats.forEach(seat -> seat.setStatus(ShowTypeEnum.HELD));

		createOutboxEvent(hold);

		return mapToResponse(hold);
	}

	private void createHoldEntity(SeatHoldEntity hold, List<ShowSeatEntity> seats) {
		// TODO Auto-generated method stub
		
	}

	private void createOutboxEvent(SeatHoldEntity hold) {
		// TODO Auto-generated method stub
		
	}

	private SeatHoldResponse mapToResponse(SeatHoldEntity hold) {
		// TODO Auto-generated method stub
		return null;
	}

	private SeatHoldEntity createHoldEntity(Long showId, Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	private void validateAllSeatsAvailable(List<ShowSeatEntity> seats) {
		// TODO Auto-generated method stub
		
	}

	private void validateAllSeatsPresent(List<ShowSeatEntity> seats, List<Long> seatIds) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public SeatHoldResponse getHold(String holdReference, Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void releaseHold(String holdReference, Long userId) {
		// TODO Auto-generated method stub

	}

	@Override
	public void getHoldByReference(String holdReference) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getUserHold(String holdReference, Long userId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getUserHolds(Long userId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getShowHolds(Long showId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateHold(Long id, SeatHoldEntity entity) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void releaseHold(Long id, Long userId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void expireHold(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void expireExpiredHolds() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void convertHoldToBooking(Long holdId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteHold(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void validateHold(Long holdId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void validateHoldOwnership(SeatHoldEntity hold, Long userId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void validateHoldNotExpired(SeatHoldEntity hold) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void isHoldExpired(SeatHoldEntity hold) {
		// TODO Auto-generated method stub
		
	}

}
