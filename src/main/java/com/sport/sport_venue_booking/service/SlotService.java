package com.sport.sport_venue_booking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sport.sport_venue_booking.dto.SlotRequest;
import com.sport.sport_venue_booking.entity.Slot;
import com.sport.sport_venue_booking.entity.Venue;
import com.sport.sport_venue_booking.repository.SlotRepository;
import com.sport.sport_venue_booking.repository.VenueRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

/**
 * SlotService
 *
 * Contains business logic related to slot management.
 * Responsible for creating slots and retrieving slots for a venue.
 *
 */

@Service
@RequiredArgsConstructor
public class SlotService {

	// Repository for slot persistence and overlap checks
    private final SlotRepository slotRepository;

    // Repository for venue lookup and validation
    private final VenueRepository venueRepository;

    /**
     * Create a new slot for a given venue.
     *
     * This operation is transactional to prevent partial writes.
     *
     * @param venueId ID of the venue
     * @param request SlotRequest containing slot timing details
     * @return created Slot
     */
    
	@Transactional
	public Slot addSlot(Long venueId, SlotRequest request) {

		// Validate venue existence
		Venue venue = venueRepository.findById(venueId).orElseThrow(() -> new RuntimeException("Venue not found"));

		// Validate time range
		if (!request.getEndTime().isAfter(request.getStartTime())) {
			throw new RuntimeException("Invalid slot time range");
		}
		
		// Check for overlapping slots at database level
		if (slotRepository.existsOverlap(venueId, request.getStartTime(), request.getEndTime())) {
			throw new RuntimeException("Slot time overlaps with existing slot");
		}

		// Create and populate slot entity
		Slot slot = new Slot();

		slot.setVenue(venue);
		slot.setStartTime(request.getStartTime());
		slot.setEndTime(request.getEndTime());
		slot.setBooked(false);

		return slotRepository.save(slot);
	}
	
	/**
     * Retrieve all slots for a specific venue.
     *
     * @param venueId ID of the venue
     * @return list of slots associated with the venue
     */

	public List<Slot> getSlotsByVenue(Long venueId) {
		return slotRepository.findByVenueId(venueId);
	}
}
