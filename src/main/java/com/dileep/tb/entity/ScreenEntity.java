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
@Table(name = "screens")
public class ScreenEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "venue_id", nullable = false)
	private VenueEntity venue;
	@Column(nullable = false, length = 100)
	private String name;
	@Column(name = "screen_type", length = 50)
	private String screenType;
	@Column(nullable = false)
	private Integer capacity;
	@Column(length = 30)
	private String status;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
}
