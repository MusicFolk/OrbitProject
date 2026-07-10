package com.teamorbit.orbit.service;

import com.teamorbit.orbit.dto.request.EventRequest;
import com.teamorbit.orbit.dto.response.EventResponse;
import com.teamorbit.orbit.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    // Create, edit, delete events (slide 4)
    public EventResponse create(EventRequest request, Long organizerId) {
        throw new UnsupportedOperationException("TODO");
    }

    public EventResponse update(Long eventId, EventRequest request, Long organizerId) {
        throw new UnsupportedOperationException("TODO");
    }

    public void delete(Long eventId, Long organizerId) {
        throw new UnsupportedOperationException("TODO");
    }

    // Browse and search available events (slide 4)
    public List<EventResponse> search(String keyword) {
        throw new UnsupportedOperationException("TODO");
    }

    // Filter events by city, category or date (slide 4) - use EventRepository's
    // JpaSpecificationExecutor with a Specification built from these params
    public List<EventResponse> filter(String city, Long categoryId, String date) {
        throw new UnsupportedOperationException("TODO");
    }

    public EventResponse getById(Long eventId) {
        throw new UnsupportedOperationException("TODO");
    }
}
