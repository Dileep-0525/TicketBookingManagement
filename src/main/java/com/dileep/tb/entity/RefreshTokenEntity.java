package com.dileep.tb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "refresh_tokens")
public class RefreshTokenEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id", nullable = false)
	private UserEntity user;
	@Column(name = "token_hash", nullable = false, length = 255)
	private String tokenHash;
	@Column(name = "expires_at", nullable = false)
	private LocalDateTime expiresAt;
	@Column(name = "revoked_at")
	private LocalDateTime revokedAt;
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;
}
