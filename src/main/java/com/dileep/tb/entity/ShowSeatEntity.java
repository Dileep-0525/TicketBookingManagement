package com.dileep.tb.entity;

import com.ticketbooking.enums.ShowType;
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
@Table(name = "show_seats")
public class ShowSeatEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "show_id", nullable = false)
	private ShowEntity show;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "seat_id", nullable = false)
	private SeatEntity seat;
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal price;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	private ShowType status;
	@Column(nullable = false)
	private Long version;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
}
