package com.sport.sport_venue_booking.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.jpa.repository.Lock;

import com.sport.sport_venue_booking.entity.Slot;

import jakarta.persistence.LockModeType;

/**
 * SlotRepository
 *
 * Repository responsible for all database interactions related to Slot entity.
 *
 * Responsibilities:
 * - Persist and retrieve slot data
 * - Check slot availability
 * - Detect overlapping slots
 * - Provide concurrency-safe access using database locks
 */

@EnableJpaRepositories
public interface SlotRepository extends JpaRepository<Slot, Long> {
    
	/**
     * Retrieve all slots for a given venue.
     *
     * Spring Data JPA automatically derives the query from method name.
     *
     * @param venueId ID of the venue
     * @return list of slots belonging to the venue
     */
    List<Slot> findByVenueId(Long venueId);

    /**
     * Find available slots for a given sport and time range.
     *
     * This query is used for availability search.
     *
     * @param sport sport identifier
     * @param start requested start time
     * @param end requested end time
     * @return list of available slots
     */
    
    @Query("""
        select s from Slot s 
        where s.venue.sportId=:sport 
        and s.startTime<=:end 
        and s.endTime>=:start 
        and s.booked=false
    """)
    List<Slot> searchAvailable(String sport, LocalDateTime start, LocalDateTime end);
    
    /**
     * Check if a slot overlaps with any existing slot for the same venue.
     *
     * Used during slot creation to prevent conflicting time ranges.
     *
     * @param venueId ID of the venue
     * @param start proposed slot start time
     * @param end proposed slot end time
     * @return true if an overlapping slot exists, false otherwise
     */
    @Query("""
            select count(s)>0 from Slot s 
            where s.venue.id=:venueId
            and s.startTime < :end
            and s.endTime > :start
        """)
    boolean existsOverlap(Long venueId, LocalDateTime start, LocalDateTime end);

    /**
     * Retrieve a slot by ID using a pessimistic write lock.
     *
     * @param id slot ID
     * @return optional Slot entity with write lock applied
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Slot s where s.id = :id")
    Optional<Slot> findByIdForUpdate(Long id);
}
