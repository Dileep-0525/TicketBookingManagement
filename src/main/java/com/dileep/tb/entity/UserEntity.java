package com.dileep.tb.entity;

import java.time.LocalDateTime;

import com.dileep.tb.enums.UserStatusEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "users")
public class UserEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "first_name", nullable = false, length = 100)
	private String firstName;
	@Column(name = "last_name", nullable = false, length = 100)
	private String lastName;
	@Column(nullable = false, unique = true, length = 255)
	private String email;
	@Column(name = "phone_number", unique = true, length = 20)
	private String phoneNumber;
	@Column(name = "password_hash", nullable = false, length = 255)
	private String passwordHash;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	private UserStatusEnum status;
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
}
