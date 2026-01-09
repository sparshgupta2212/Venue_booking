package com.sport.sport_venue_booking.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SlotRequest {
	
	@NotNull
    private LocalDateTime startTime;

    @NotNull
    private LocalDateTime endTime;
}
