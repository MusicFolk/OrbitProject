package com.teamorbit.orbit.service;

import com.teamorbit.orbit.dto.request.RsvpRequest;
import com.teamorbit.orbit.dto.response.AttendeeResponse;
import com.teamorbit.orbit.repository.RsvpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RsvpService {

    private final RsvpRepository rsvpRepository;

    // RSVP to events (Attending/Maybe/No) - slide 4
    public void rsvp(Long eventId, Long userId, RsvpRequest request) {
        throw new UnsupportedOperationException("TODO");
    }

    // View event's attendee list - organizer only (slide 4)
    public List<AttendeeResponse> getAttendees(Long eventId, Long requestingOrganizerId) {
        throw new UnsupportedOperationException("TODO");
    }

    // View a user's upcoming and past events (slide 5, nice-to-have)
    public List<AttendeeResponse> getUserEvents(Long userId, boolean upcoming) {
        throw new UnsupportedOperationException("TODO");
    }
}
