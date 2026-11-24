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
@Table(name = "idempotency_keys")
public class IdempotencyKeyEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "idempotency_key", nullable = false, length = 100)
	private String idempotencyKey;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private UserEntity user;
	@Column(name = "request_hash", length = 255)
	private String requestHash;
	@Column(name = "response_status")
	private Integer responseStatus;
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "response_body", columnDefinition = "jsonb")
	private Map<String, Object> responseBody;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "expires_at")
	private LocalDateTime expiresAt;
}
