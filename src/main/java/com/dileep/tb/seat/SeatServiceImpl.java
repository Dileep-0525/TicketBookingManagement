package com.dileep.tb.seat;

import java.util.List;

import com.dileep.tb.entity.ShowSeatEntity;

public class SeatServiceImpl implements SeatService{

	@Override
	public List<ShowSeatResponse> getShowSeats(Long showId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ShowSeatResponse> getAvailableSeats(Long showId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ShowSeatResponse getShowSeat(Long showId, Long seatId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean areSeatsAvailable(Long showId, List<Long> seatIds) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public ShowSeatResponse createShowSeat(ShowSeatEntity entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ShowSeatResponse> createShowSeats(List<ShowSeatEntity> entities) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ShowSeatResponse getShowSeat(Long showId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ShowSeatResponse updateShowSeat(Long id, ShowSeatEntity entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ShowSeatResponse updateShowSeatStatus(Long id, ShowSeatStatus status) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteShowSeat(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteShowSeats(Long showId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean checkSeatAvailability(Long showId, Long seatId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean checkSeatsAvailability(Long showId, List<Long> seatIds) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void lockSeatsForUpdate(Long showId, List<Long> seatIds) {
		// TODO Auto-generated method stub
		
	}

}
