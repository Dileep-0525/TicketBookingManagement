package com.dileep.tb.entity;

import java.time.LocalDate;

import com.dileep.tb.base.AudingNameBaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "events")
public class EventEntity extends AudingNameBaseEntity{
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
	@Column(nullable = false, length = 255)
	private String title;
	@Column(columnDefinition = "text")
	private String description;
	@Column(length = 50)
	private String language;
	@Column(name = "duration_minutes")
	private Integer durationMinutes;
	@Column(length = 100)
	private String genre;
	@Column(name = "release_date")
	private LocalDate releaseDate;
//	@Column(nullable = false, length = 30)
//	private EventStatus status;
//	@Column(name = "created_at")
//	private LocalDateTime createdAt;
//	@Column(name = "updated_at")
//	private LocalDateTime updatedAt;
}
