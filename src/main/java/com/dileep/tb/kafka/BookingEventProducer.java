package com.dileep.tb.kafka;

public interface BookingEventProducer {

	void publishBookingCreated(BookingCreatedEvent event);

	void publishBookingConfirmed(BookingConfirmedEvent event);

	void publishBookingCancelled(BookingCancelledEvent event);

	void publishBookingFailed(BookingFailedEvent event);

}
