package com.sport.sport_venue_booking.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VenueRequest {
	
	@NotBlank
    private String name;

    @NotBlank
    private String location;

    @NotBlank
    private String sportId;

    @Min(1)
    private Integer capacity;
}
