//package com.dileep.tb.outbox;
//
//import java.time.Instant;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.EnumType;
//import jakarta.persistence.Enumerated;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import lombok.Getter;
//import lombok.Setter;
//
//@Entity
//@Table(name = "outbox_events")
//@Getter
//@Setter
//public class OutboxEvent {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//
//	private String aggregateType;
//
//	private Long aggregateId;
//
//	private String eventType;
//
//	@Column(columnDefinition = "jsonb")
//	private String payload;
//
//	@Enumerated(EnumType.STRING)
//	private OutboxStatus status;
//	
//	private Integer retryCount;
//
//	private Instant createdAt;
//
//	private Instant publishedAt;
//}
