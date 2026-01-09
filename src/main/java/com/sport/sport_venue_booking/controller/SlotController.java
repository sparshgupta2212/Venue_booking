package com.sport.sport_venue_booking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.http.HttpStatus;

import com.sport.sport_venue_booking.dto.SlotRequest;
import com.sport.sport_venue_booking.entity.Slot;
import com.sport.sport_venue_booking.service.SlotService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * SlotController
 *
 * Exposes REST APIs for managing time slots under a venue.
 * Slots are treated as child resources of venues.
 */

@RestController
@RequestMapping("/venues/{venueId}/slots")
@RequiredArgsConstructor
public class SlotController {

    private final SlotService slotService;

    /**
     * Create a new time slot for a given venue.
     *
     * URL: POST /venues/{venueId}/slots
     * Status: 201 CREATED
     *
     * @param venueId ID of the venue
     * @param request SlotRequest containing start and end time
     * @return created Slot
     */
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Slot createSlot(@PathVariable Long venueId,
                           @Valid @RequestBody SlotRequest request) {
        return slotService.addSlot(venueId, request);
    }

    /**
     * Retrieve all slots for a given venue.
     *
     * URL: GET /venues/{venueId}/slots
     * Status: 200 OK
     *
     * @param venueId ID of the venue
     * @return list of slots for the venue
     */
    
    @GetMapping
    public List<Slot> listSlots(@PathVariable Long venueId) {
        return slotService.getSlotsByVenue(venueId);
    }
}
