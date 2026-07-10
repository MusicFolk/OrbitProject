package com.teamorbit.orbit.controller;

import com.teamorbit.orbit.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// Admin dashboard: manage users, events and comments (slide 4 + slide 6)
@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping
    public String dashboard() {
        return "admin/dashboard";
    }

    @PostMapping("/users/{id}/deactivate")
    public String deactivateUser(@PathVariable Long id) {
        adminService.deactivateUser(id);
        return "redirect:/admin";
    }

    @PostMapping("/events/{id}/remove")
    public String removeEvent(@PathVariable Long id) {
        adminService.removeEvent(id);
        return "redirect:/admin";
    }

    @PostMapping("/comments/{id}/remove")
    public String removeComment(@PathVariable Long id) {
        adminService.removeComment(id);
        return "redirect:/admin";
    }
}
