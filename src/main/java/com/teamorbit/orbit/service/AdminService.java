package com.teamorbit.orbit.service;

import com.teamorbit.orbit.repository.CommentRepository;
import com.teamorbit.orbit.repository.EventRepository;
import com.teamorbit.orbit.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Admin: manage users, events and comments (slide 4 + slide 6 dashboard flow)
@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final CommentRepository commentRepository;

    public void deactivateUser(Long userId) {
        throw new UnsupportedOperationException("TODO");
    }

    public void removeEvent(Long eventId) {
        throw new UnsupportedOperationException("TODO");
    }

    public void removeComment(Long commentId) {
        throw new UnsupportedOperationException("TODO");
    }
}
