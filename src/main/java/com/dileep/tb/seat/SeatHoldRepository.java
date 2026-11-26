//package com.dileep.tb.seat;
//
//import java.time.Instant;
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import com.dileep.tb.entity.SeatHoldEntity;
//
//public interface SeatHoldRepository extends JpaRepository<SeatHoldEntity, Long>{
//
//
//	SeatHoldEntity findByHoldReference(String holdReference);
//
//	SeatHoldEntity findByHoldReferenceAndUserId(
//	    String holdReference,
//	    Long userId
//	);
//
//	SeatHoldEntity findByUserId(Long userId);
//
//	SeatHoldEntity findByShowId(Long showId);
//
//	List<SeatHoldEntity> findByStatus(SeatHoldStatus status);
//
//	List<SeatHoldEntity> findByStatusAndExpiresAtBefore(
//	    SeatHoldStatus status,
//	    Instant expiresAt
//	);
//
//	SeatHoldEntity findByIdForUpdate(Long id);
//
//	boolean existsByHoldReference(String holdReference);
//
//	
//}
