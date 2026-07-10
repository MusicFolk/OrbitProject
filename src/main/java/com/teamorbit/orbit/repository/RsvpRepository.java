package com.teamorbit.orbit.repository;

import com.teamorbit.orbit.model.Rsvp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RsvpRepository extends JpaRepository<Rsvp, Long> {
    List<Rsvp> findByEventId(Long eventId); // organizer's attendee list (slide 4)
    List<Rsvp> findByUserId(Long userId);   // user's upcoming/past events (slide 5)
    Optional<Rsvp> findByUserIdAndEventId(Long userId, Long eventId);
}
