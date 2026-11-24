package com.dileep.tb.hold;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dileep.tb.entity.SeatHoldItemEntity;

public interface SeatHoldItemRepository extends JpaRepository<SeatHoldItemEntity, Long> {

	List<SeatHoldItemEntity> findByHoldId(Long holdId);

	void deleteByHoldId(Long holdId);

	SeatHoldItemEntity findByHoldIdAndShowSeatId(Long holdId, Long showSeatId);

	SeatHoldItemEntity findByShowSeatId(Long showSeatId);

	boolean existsByHoldIdAndShowSeatId(Long holdId, Long showSeatId);

	void deleteAllByHoldId(Long holdId);

}
