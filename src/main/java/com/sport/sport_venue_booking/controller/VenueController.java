package com.sport.sport_venue_booking.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;

import com.sport.sport_venue_booking.dto.VenueRequest;
import com.sport.sport_venue_booking.entity.Venue;
import com.sport.sport_venue_booking.service.VenueService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * VenueController
 *
 * Exposes REST APIs for managing sports venues.
 * Acts as the entry point for venue-related operations.
 */

@RestController
@RequestMapping("/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueService venueService;
    
    /**
     * Create a new venue.
     *
     * URL: POST /venues
     * Status: 201 CREATED
     *
     * @param request VenueRequest containing venue details
     * @return created Venue
     */

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Venue createVenue(@Valid @RequestBody VenueRequest request) {
        return venueService.addVenue(request);
    }

    /**
     * Retrieve all venues.
     *
     * URL: GET /venues
     * Status: 200 OK
     *
     * @return list of all venues
     */
    
    @GetMapping
    public List<Venue> getAllVenues() {
        return venueService.listVenues();
    }

    /**
     * Retrieve a specific venue by its ID.
     * 
     * URL: GET /venues/{venueId}
     * Status: 200 OK
     *
     * @param venueId ID of the venue
     * @return Venue details
     */
    
    @GetMapping("/{venueId}")
    public Venue getVenue(@PathVariable Long venueId) {
        return venueService.getVenueById(venueId);
    }

    /**
     * Delete a venue by its ID.
     *
     * URL: DELETE /venues/{venueId}
     * Status: 204 NO CONTENT
     *
     * @param venueId ID of the venue to delete
     */
    
    @DeleteMapping("/{venueId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVenue(@PathVariable Long venueId) {
        venueService.deleteVenue(venueId);
    }
    
    /**
     * Retrieve venues that have available slots for a given sport and time range.
     *
     * URL: GET /venues/available?sportId={sportId}&startTime={start}&endTime={end}
     * Status: 200 OK
     *
     * @param sportId   sport identifier used for filtering venues
     * @param startTime start of the desired time range (ISO-8601 format)
     * @param endTime   end of the desired time range (ISO-8601 format)
     * @return list of venues with available slots
     */

    @GetMapping("/available")
    public List<Venue> getAvailableVenues(
            @RequestParam String sportId,
            @RequestParam @DateTimeFormat(iso = ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = ISO.DATE_TIME) LocalDateTime endTime) {

        return venueService.getAvailableVenues(sportId, startTime, endTime);
    }
}