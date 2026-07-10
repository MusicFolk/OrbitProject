package com.teamorbit.orbit.service;

import com.teamorbit.orbit.dto.request.RegisterRequest;
import com.teamorbit.orbit.dto.response.UserResponse;
import com.teamorbit.orbit.model.User;
import com.teamorbit.orbit.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(RegisterRequest request) {
        // TODO: check existsByEmail, throw DuplicateResourceException, encode password, save
        throw new UnsupportedOperationException("TODO");
    }

    public UserResponse getById(Long id) {
        // TODO: fetch and map to UserResponse
        throw new UnsupportedOperationException("TODO");
    }
}
