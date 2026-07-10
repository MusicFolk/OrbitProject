package com.teamorbit.orbit.controller;

import com.teamorbit.orbit.dto.request.RsvpRequest;
import com.teamorbit.orbit.service.RsvpService;
import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events/{eventId}/rsvps")
@RequiredArgsConstructor
public class RsvpController {

    private final RsvpService rsvpService;

    @PostMapping
    public void rsvp(@PathVariable Long eventId, @RequestBody RsvpRequest request) {
        // TODO: userId from authenticated principal
    }

    // Organizer-only: view event's list of attendees (slide 4)
    @GetMapping("/attendees")
    public Object attendees(@PathVariable Long eventId) {
        return rsvpService.getAttendees(eventId, null /* TODO: requesting organizer id */);
    }
}
