package com.dileep.tb.entity;

import java.time.LocalDateTime;

import com.dileep.tb.enums.SeatTypeEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
	private SeatTypeEnum seatType;
	@Column(length = 30)
	private String status;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
}
