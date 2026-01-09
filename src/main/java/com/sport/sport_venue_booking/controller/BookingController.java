package com.sport.sport_venue_booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;

import com.sport.sport_venue_booking.entity.Booking;
import com.sport.sport_venue_booking.service.BookingService;

import lombok.RequiredArgsConstructor;

/**
* BookingController
*
* Handles all REST APIs related to booking:
* - Create booking
* - Cancel booking
* - Fetch booking details
* - List bookings (optionally filtered by user)
*/

@RestController
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    /**
     * Create a booking for a given slot and user.
     *
     * URL: POST /slots/{slotId}/{userId}/book
     * Status: 201 CREATED
     *
     * @param slotId ID of the slot to be booked
     * @param userId ID of the user making the booking
     * @return created Booking entity
     */
    
    @PostMapping("/slots/{slotId}/{userId}/book")
    @ResponseStatus(HttpStatus.CREATED)
    public Booking createBooking(@PathVariable Long slotId,
                                 @PathVariable Long userId) {
        return bookingService.addBook(slotId, userId);
    }

    /**
     * Cancel an existing booking.
     *
     * URL: PUT /bookings/{bookingId}/cancel
     * Status: 204 NO CONTENT
     *
     * @param bookingId ID of the booking to cancel
     */
    
    @PutMapping("/bookings/{bookingId}/cancel")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
    }

    /**
     * Fetch booking details by booking ID.
     *
     * URL: GET /bookings/{bookingId}
     * Status: 200 OK
     *
     * @param bookingId ID of the booking
     * @return Booking details
     */
    
    @GetMapping("/bookings/{bookingId}")
    public Booking getBooking(@PathVariable Long bookingId) {
        return bookingService.getBookingById(bookingId);
    }

    /**
     * List bookings.
     * Optionally filter by user ID.
     * URL: GET /bookings?userId={userId}
     * Status: 200 OK
     *
     * @param userId optional user ID for filtering bookings
     * @return list of bookings
     */
    
    @GetMapping("/bookings")
    public List<Booking> listBookings(@RequestParam(required = false) Long userId) {
        return bookingService.listBookings(userId);
    }
}
