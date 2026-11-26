package com.dileep.tb.booking;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.dileep.tb.common.response.PageResponse;
import com.dileep.tb.entity.BookingEntity;
import com.dileep.tb.entity.BookingItemEntity;

public interface BookingService {

	BookingResponse createBookingEntity(Long userId, CreateBookingRequest request, String idempotencyKey);

	BookingResponse getBookingEntity(Long BookingEntityId, Long userId);

//	PageResponse<BookingResponse> getUserBookingEntitys(Long userId, Pageable pageable);

	CancelBookingResponse cancelBookingEntity(Long BookingEntityId, Long userId, String idempotencyKey);

	void confirmBookingEntity(Long BookingEntityId);

	void failBookingEntity(Long BookingEntityId, String reason);

	List<BookingEntity> getBookingEntityByReference(String BookingEntityReference);

	BookingEntity getUserBookingEntity(Long BookingEntityId, Long userId);

	List<BookingEntity> getUserBookingEntitys(Long userId);

	List<BookingEntity> getShowBookingEntitys(Long showId);

	BookingEntity updateBookingEntity(Long id, BookingEntity entity);

	BookingEntity cancelBookingEntity(Long BookingEntityId, Long userId);

	void deleteBookingEntity(Long id);

	void validateBookingEntity(Long BookingEntityId);

	void validateBookingEntityOwnership(BookingEntity BookingEntity, Long userId);

	void validateBookingEntityState(BookingEntity BookingEntity);

	void changeBookingEntityStatus(Long BookingEntityId, BookingStatusEnum status);

	void calculateBookingEntityAmount(Long holdId);

	BookingItemEntity createBookingEntityItems(Long BookingEntityId, List<BookingItemEntity> items);

	BookingItemEntity getBookingEntityItems(Long BookingEntityId);

	void deleteBookingEntityItems(Long BookingEntityId);

}
