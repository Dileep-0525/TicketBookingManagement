package com.dileep.tb.booking;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.dileep.tb.entity.BookingEntity;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {

	Optional<BookingEntity> findByBookingReference(String bookingReference);

	Optional<BookingEntity> findByIdAndUserId(Long bookingId, Long userId);

	List<BookingEntity> findByUserId(Long userId);

	List<BookingEntity> findByShowId(Long showId);

	boolean existsByBookingReference(String bookingReference);

	Page<BookingEntity> findAll(Pageable pageable);

	BookingEntity findByHoldId(Long holdId);

	List<BookingEntity> findByStatus(BookingEntity status);

	boolean existsByHoldId(Long holdId);

}
