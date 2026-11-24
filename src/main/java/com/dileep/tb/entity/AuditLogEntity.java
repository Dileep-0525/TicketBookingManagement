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
@Table(name = "audit_logs")
public class AuditLogEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private UserEntity user;
	@Column(length = 100)
	private String action;
	@Column(name = "entity_type", length = 50)
	private String entityType;
	@Column(name = "entity_id", length = 50)
	private String entityId;
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "old_value", columnDefinition = "jsonb")
	private Map<String, Object> oldValue;
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "new_value", columnDefinition = "jsonb")
	private Map<String, Object> newValue;
	@Column(name = "ip_address", length = 50)
	private String ipAddress;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
}
