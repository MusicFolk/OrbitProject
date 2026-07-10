package com.teamorbit.orbit.controller;

import com.teamorbit.orbit.service.RsvpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// View a user's upcoming and past events (slide 5)
@Controller
@RequestMapping("/me")
@RequiredArgsConstructor
public class UserController {

    private final RsvpService rsvpService;

    @GetMapping("/events")
    public String myEvents(Model model) {
        // TODO: split into upcoming/past using rsvpService.getUserEvents
        return "events/list";
    }
}
