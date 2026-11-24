package com.dileep.tb.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dileep.tb.entity.BookingItemEntity;

public interface BookingItemRepository extends JpaRepository<BookingItemEntity, Long> {

	BookingItemEntity findByBookingId(Long bookingId);

	BookingItemEntity findByBookingIdAndShowSeatId(Long bookingId, Long showSeatId);

	BookingItemEntity findByShowSeatId(Long showSeatId);

	boolean existsByBookingIdAndShowSeatId(Long bookingId, Long showSeatId);

	void deleteByBookingId(Long bookingId);

}
