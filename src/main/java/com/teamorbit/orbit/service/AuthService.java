package com.teamorbit.orbit.service;

import com.teamorbit.orbit.dto.request.LoginRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    public void authenticate(LoginRequest request) {
        // TODO: authenticate via AuthenticationManager, establish session/token
        throw new UnsupportedOperationException("TODO");
    }
}
