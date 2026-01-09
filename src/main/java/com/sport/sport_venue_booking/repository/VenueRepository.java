package com.sport.sport_venue_booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.sport.sport_venue_booking.entity.Venue;

@EnableJpaRepositories
public interface VenueRepository extends JpaRepository<Venue, Long> {

}
