package com.sport.sport_venue_booking.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"venue_id","start_time","end_time"})
}, name = "slots")
public class Slot {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "slot_id")
    private Long id;

    @ManyToOne
    private Venue venue;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private boolean booked;
}
