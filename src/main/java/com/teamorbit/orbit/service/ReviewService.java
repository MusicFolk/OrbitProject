package com.teamorbit.orbit.service;

import com.teamorbit.orbit.dto.request.ReviewRequest;
import com.teamorbit.orbit.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Nice-to-have (slide 5): leave ratings after an event has passed
@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public void leaveReview(Long eventId, Long userId, ReviewRequest request) {
        // TODO: verify event.dateTime is in the past before allowing a review
        throw new UnsupportedOperationException("TODO");
    }
}
