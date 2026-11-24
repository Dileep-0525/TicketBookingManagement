package com.dileep.tb.idempotency;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="idempotencykey")
@Getter
@Setter
public class IdempotencyKey {

	@Id
	private Long id;
	private Long userId;
//	private idempotencyKey;
//	private requestHash;
//	private responseStatus
//	private responseBody;
//	private status;
	private LocalDate createdAt;
	private LocalDate expiresAt;
	
}
