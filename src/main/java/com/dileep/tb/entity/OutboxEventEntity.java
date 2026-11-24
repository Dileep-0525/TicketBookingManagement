package com.dileep.tb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "outbox_events")
public class OutboxEventEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "aggregate_type", length = 50)
	private String aggregateType;
	@Column(name = "aggregate_id", length = 100)
	private String aggregateId;
	@Column(name = "event_type", length = 100)
	private String eventType;
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(columnDefinition = "jsonb")
	private Map<String, Object> payload;
	@Column(length = 30)
	private String status;
	@Column(name = "retry_count")
	private Integer retryCount;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "published_at")
	private LocalDateTime publishedAt;
}
