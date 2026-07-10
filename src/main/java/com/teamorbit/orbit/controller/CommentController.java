package com.teamorbit.orbit.controller;

import com.teamorbit.orbit.dto.request.CommentRequest;
import com.teamorbit.orbit.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events/{eventId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public void addComment(@PathVariable Long eventId, @RequestBody CommentRequest request) {
        // TODO: userId from authenticated principal
    }
}
