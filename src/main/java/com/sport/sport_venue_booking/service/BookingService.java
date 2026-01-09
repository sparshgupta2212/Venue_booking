package com.sport.sport_venue_booking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sport.sport_venue_booking.entity.Booking;
import com.sport.sport_venue_booking.entity.Slot;
import com.sport.sport_venue_booking.repository.BookingRepository;
import com.sport.sport_venue_booking.repository.SlotRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

/**
 * BookingService
 *
 * Contains all business logic related to booking:
 * - Creating a booking
 * - Cancelling a booking
 * - Fetching booking details
 *
 * Design principles:
 * - All booking operations are transactional
 * - Concurrency safety is ensured using pessimistic locking
 * - Controllers remain thin and delegate logic here
 */

@Service
@RequiredArgsConstructor
public class BookingService {
	
    // Repository used to lock and update slot state
	private final SlotRepository slotRepository;
	
    // Repository used to persist and query booking data
	private final BookingRepository bookingRepository;
	
	/**
     * Create a booking for a given slot and user.
     *
     * Business Logic:
     * - Slot is locked using pessimistic locking (FOR UPDATE)
     * - Prevents multiple users from booking the same slot concurrently
     * - Slot and booking are updated atomically within a transaction
     *
     * @param slotId ID of the slot to be booked
     * @param userId ID of the user making the booking
     * @return created Booking
     */

	@Transactional
	public Booking addBook(Long slotId, Long userId) {

        // Lock the slot row to prevent concurrent bookings
		Slot slot = slotRepository.findByIdForUpdate(slotId).orElseThrow(() -> new RuntimeException("Slot not found"));

        // Business rule: slot cannot be booked twice
		if (slot.isBooked()) {
			throw new RuntimeException("Slot is already booked");
		}

		slot.setBooked(true);
        // Create new booking entity
		Booking booking = new Booking();
		booking.setSlot(slot);
		booking.setUserId(userId);
		booking.setStatus(Booking.Status.BOOKED);
        // Persist slot and booking within the same transaction
		slotRepository.save(slot);
		return bookingRepository.save(booking);

	}
	
	/**
     * Cancel an existing booking.
     *
     * Business Logic:
     * - Booking must exist and not be already cancelled
     * - Slot is locked before updating to avoid race conditions
     * - Slot is marked as available again
     *
     * This operation is transactional and idempotent.
     *
     * @param bookingId ID of the booking to cancel
     */

	@Transactional
	public void cancelBooking(Long bookingId) {

        // Fetch booking details
		Booking booking = bookingRepository.findById(bookingId)
				.orElseThrow(() -> new RuntimeException("Booking not found"));

		if (booking.getStatus() == Booking.Status.CANCELLED) {
			throw new RuntimeException("Slot is already cancelled");
		}

		Slot slot = slotRepository.findByIdForUpdate(booking.getSlot().getId())
				.orElseThrow(() -> new RuntimeException("Slot not found"));
		
        // Update booking and slot state
		booking.setStatus(Booking.Status.CANCELLED);
		booking.setSlot(null);
		slot.setBooked(false);
		slotRepository.save(slot);
		bookingRepository.save(booking);
	}

	 /**
     * Fetch booking details by booking ID.
     *
     * @param bookingId ID of the booking
     * @return Booking details
     */
	public Booking getBookingById(Long bookingId) {
		return bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
	}
	
	/**
     * List bookings.
     *
     * Behavior:
     * - If userId is null → return all bookings
     * - If userId is provided → return bookings for that user only
     *
     * @param userId optional user ID for filtering
     * @return list of bookings
     */

	public List<Booking> listBookings(Long userId) {
		return userId == null ? bookingRepository.findAll() : bookingRepository.findByUserId(userId);
	}
}
