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
@Table(name = "venues")
public class VenueEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, length = 255)
	private String name;
	@Column(length = 255)
	private String address;
	@Column(length = 100)
	private String city;
	@Column(length = 100)
	private String state;
	@Column(length = 50)
	private String country;
	@Column(name = "postal_code", length = 20)
	private String postalCode;
	@Column(length = 30)
	private String status;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
}
