package com.dileep.tb.outbox;

import org.springframework.stereotype.Component;

@Component
public class OutboxEventPublisher {

	void publishPendingEvents() {
		
	}

	void publishEvent(OutboxEvent event) {
		
	}

	void handlePublishSuccess(OutboxEvent event) {
		
	}

	void handlePublishFailure(OutboxEvent event, Exception exception) {
		
	}

}
