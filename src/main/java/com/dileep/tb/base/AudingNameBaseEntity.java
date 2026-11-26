package com.dileep.tb.base;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class AudingNameBaseEntity extends NameBaseEntity{

	@CreationTimestamp
	@Column(nullable = false,updatable = false)
	private OffsetDateTime createdAt;
	@UpdateTimestamp
	private OffsetDateTime updatedAt;
	@Column(nullable = false,updatable = false)
	private Integer createdBy;
	private Integer updatedBy;
	
	@PrePersist
	protected void onCreate() {
		OffsetDateTime  now = OffsetDateTime .now(ZoneOffset.UTC);
		createdAt = now;
		updatedAt = now;
	}

	@PreUpdate
	protected void onUpdate() {
		updatedAt = OffsetDateTime.now(ZoneOffset.UTC);
	}
	
}
