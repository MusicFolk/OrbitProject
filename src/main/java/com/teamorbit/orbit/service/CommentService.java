package com.teamorbit.orbit.service;

import com.teamorbit.orbit.dto.request.CommentRequest;
import com.teamorbit.orbit.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public void addComment(Long eventId, Long userId, CommentRequest request) {
        throw new UnsupportedOperationException("TODO");
    }

    public void removeComment(Long commentId) {
        throw new UnsupportedOperationException("TODO");
    }
}
