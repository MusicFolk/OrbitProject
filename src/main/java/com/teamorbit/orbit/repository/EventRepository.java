package com.teamorbit.orbit.repository;

import com.teamorbit.orbit.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;
import java.util.List;

// JpaSpecificationExecutor backs the "filter by city / category / date" requirement (slide 4)
public interface EventRepository extends JpaRepository<Event, Long>, JpaSpecificationExecutor<Event> {
    List<Event> findByOrganizerId(Long organizerId);
    List<Event> findByDateTimeAfter(LocalDateTime now);
    List<Event> findByDateTimeBefore(LocalDateTime now);
}
