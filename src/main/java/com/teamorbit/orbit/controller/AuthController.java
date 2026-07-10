package com.teamorbit.orbit.controller;

import com.teamorbit.orbit.dto.request.LoginRequest;
import com.teamorbit.orbit.dto.request.RegisterRequest;
import com.teamorbit.orbit.service.AuthService;
import com.teamorbit.orbit.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

// Serves Thymeleaf login/register pages (templates/auth/*)
@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @GetMapping("/auth/login")
    public String loginPage() {
        return "auth/login";
    }

    @GetMapping("/auth/register")
    public String registerPage() {
        return "auth/register";
    }

    @PostMapping("/auth/register")
    public String register(RegisterRequest request) {
        userService.register(request);
        return "redirect:/auth/login";
    }
}
