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
@Table(name = "seats")
public class SeatEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "screen_id", nullable = false)
	private ScreenEntity screen;
	@Column(name = "seat_number", nullable = false, length = 20)
	private String seatNumber;
	@Column(name = "row_label", length = 10)
	private String rowLabel;
	@Enumerated(EnumType.STRING)
	@Column(name = "seat_type", length = 30)
	private SeatType seatType;
	@Column(length = 30)
	private String status;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
}
