package com.sport.sport_venue_booking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sport.sport_venue_booking.dto.VenueRequest;
import com.sport.sport_venue_booking.entity.Slot;
import com.sport.sport_venue_booking.entity.Venue;
import com.sport.sport_venue_booking.repository.SlotRepository;
import com.sport.sport_venue_booking.repository.VenueRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

/**
 * VenueService
 *
 * Contains business logic related to venue management.
 * Responsibilities include:
 * - Creating venues
 * - Validating sportId using an external service
 * - Fetching venue details
 * - Deleting venues
 * - Finding available venues based on slot availability
 */

@Service
@RequiredArgsConstructor
public class VenueService {

	// Repository for venue persistence and queries
    private final VenueRepository venueRepository;

    // Repository for slot-related queries used in availability checks
    private final SlotRepository slotRepository;

    /**
     * Create a new venue.
     *
     * Business Logic:
     * - Validates the sportId by calling an external sports service
     * - Ensures only supported sports can be associated with venues
     * - Persists venue details if validation succeeds
     *
     * This method is transactional to guarantee atomicity.
     *
     * @param request VenueRequest containing venue details
     * @return created Venue
     */

	@Transactional
	public Venue addVenue(VenueRequest request) {

		// Validate sportId against external sports list service
		try {
			RestTemplate restTemplate = new RestTemplate();
			String url = "https://stapubox.com/sportslist/";
			String response = restTemplate.getForObject(url, String.class);
			ObjectMapper objectMapper = new ObjectMapper();
			JsonNode root = objectMapper.readTree(response);
			// Handle both wrapped and direct response formats
			JsonNode dataNode = (root != null && root.has("data")) ? root.get("data") : root;
			
			boolean found = false;
			// Iterate through sports list to verify sportId
			if (dataNode != null && dataNode.isArray()) {
				for (JsonNode n : dataNode) {
					if (n.has("sport_id") && n.get("sport_id").asText().equals(request.getSportId())) {
						found = true;
						break;
					}
				}
			}
			// Reject venue creation if sportId is invalid
			if (!found) {
				throw new RuntimeException("Invalid sportId - not present in external sports list");
			}
		} catch (Exception ex) {
			throw new RuntimeException("Failed to validate sportId: " + ex.getMessage());
		}
		// Create and populate Venue entity
		Venue venue = new Venue();
		venue.setName(request.getName());
		venue.setLocation(request.getLocation());
		venue.setSportId(request.getSportId());
		venue.setCapacity(request.getCapacity());
		venue.setActive(true);

		return venueRepository.save(venue);
	}

	/**
     * Retrieve all venues.
     *
     * @return list of all venues
     */
	
	public List<Venue> listVenues() {
		return venueRepository.findAll();
	}

	/**
     * Retrieve venue details by venue ID.
     *
     * @param id venue ID
     * @return Venue details
     */
	
	public Venue getVenueById(Long id) {
		return venueRepository.findById(id).orElseThrow(() -> new RuntimeException("Venue not found"));
	}
	
	/**
     * Delete a venue by ID.
     *
     * Business rule:
     * - Venue must exist before deletion
     *
     * @param id venue ID
     */

	public void deleteVenue(Long id) {
		if (!venueRepository.existsById(id)) {
			throw new RuntimeException("Venue not found");
		}
		venueRepository.deleteById(id);
	}

	/**
     * Retrieve venues that have at least one available slot
     * for a given sport and time range.
     *
     * @param sportId sport identifier
     * @param start start of desired time range
     * @param end end of desired time range
     * @return list of venues with available slots
     */

	
	public List<Venue> getAvailableVenues(String sportId, LocalDateTime start, LocalDateTime end) {

		List<Slot> slots = slotRepository.searchAvailable(sportId, start, end);

		return slots.stream().map(Slot::getVenue).distinct().toList();
	}
}
