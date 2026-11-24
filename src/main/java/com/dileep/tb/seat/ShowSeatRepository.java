package com.dileep.tb.seat;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.dileep.tb.entity.ShowSeatEntity;

import jakarta.persistence.LockModeType;

public interface ShowSeatRepository extends JpaRepository<ShowSeatEntity, Long> {

	Optional<ShowSeatEntity> findById(Long id);

	List<ShowSeatEntity> findByShowId(Long showId);

	List<ShowSeatEntity> findByShowIdAndStatus(Long showId, ShowSeatStatus status);

	List<ShowSeatEntity> findByShowIdAndSeatIdIn(Long showId, List<Long> seatIds);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query(	"""
			 SELECT s FROM ShowSeat s WHERE s.showId = :showId AND s.seatId IN :seatIds ORDER BY s.seatId 
			""")
	List<ShowSeatEntity> findSeatsForUpdate(Long showId, List<Long> seatIds);

}
