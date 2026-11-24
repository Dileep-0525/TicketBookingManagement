package com.dileep.tb.seat;

import java.util.List;

import com.dileep.tb.entity.ShowSeatEntity;

public interface SeatService {

	ShowSeatResponse createShowSeat(ShowSeatEntity entity);

	List<ShowSeatResponse> createShowSeats(List<ShowSeatEntity> entities);

	List<ShowSeatResponse> getShowSeats(Long showId);

	ShowSeatResponse getShowSeat(Long showId);

	List<ShowSeatResponse> getAvailableSeats(Long showId);

	ShowSeatResponse getShowSeat(Long showId, Long seatId);

	boolean areSeatsAvailable(Long showId, List<Long> seatIds);

	ShowSeatResponse updateShowSeat(Long id, ShowSeatEntity entity);

	ShowSeatResponse updateShowSeatStatus(Long id, ShowSeatStatus status);

	void deleteShowSeat(Long id);

	void deleteShowSeats(Long showId);

	boolean checkSeatAvailability(Long showId, Long seatId);

	boolean checkSeatsAvailability(Long showId, List<Long> seatIds);

	void lockSeatsForUpdate(Long showId, List<Long> seatIds);

}
