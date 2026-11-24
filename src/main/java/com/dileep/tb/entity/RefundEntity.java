package com.dileep.tb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "refunds")
public class RefundEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "refund_reference", nullable = false, unique = true, length = 50)
	private String refundReference;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "payment_id", nullable = false)
	private PaymentEntity payment;
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal amount;
	@Column(length = 255)
	private String reason;
	@Enumerated(EnumType.STRING)
//	@Column(nullable = false, length = 30)
//	private RefundStatus status;
	@Column(name = "provider_reference", length = 100)
	private String providerReference;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "completed_at")
	private LocalDateTime completedAt;
}
