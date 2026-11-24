package com.dileep.tb.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking_items")
public class BookingItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "booking_id", nullable = false)
    private Long bookingId;

    @Column(name = "show_seat_id", nullable = false)
    private Long showSeatId;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice;
}