package com.teamorbit.orbit.controller;

import com.teamorbit.orbit.dto.request.ReviewRequest;
import com.teamorbit.orbit.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

// Nice-to-have (slide 5): leave a rating after the event has passed
@RestController
@RequestMapping("/events/{eventId}/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public void leaveReview(@PathVariable Long eventId, @RequestBody ReviewRequest request) {
        // TODO: userId from authenticated principal
    }
}
