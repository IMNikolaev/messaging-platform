package com.example.messaging_platform.user.service;

import com.example.messaging_platform.common.exception.AppException;
import com.example.messaging_platform.user.dto.RegisterUserRequest;
import com.example.messaging_platform.user.dto.UserResponse;
import com.example.messaging_platform.user.entity.User;
import com.example.messaging_platform.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse register(RegisterUserRequest request) {

        // проверки уникальности
        userRepository.findByUsername(request.getUsername())
                .ifPresent(u -> {
                    throw new AppException(
                            "USERNAME_EXISTS",
                            "Username already exists",
                            409
                    );
                });

        userRepository.findByEmail(request.getEmail())
                .ifPresent(u -> {
                    throw new AppException(
                            "EMAIL_EXISTS",
                            "Email already exists",
                            409
                    );
                });

        userRepository.findByPhone(request.getPhone())
                .ifPresent(u -> {
                    throw new AppException(
                            "PHONE_EXISTS",
                            "Phone already exists",
                            409
                    );
                });

        User user = User.builder()
                .id(UUID.randomUUID())
                .username(request.getUsername())
                .displayName(request.getDisplayName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        User saved = userRepository.save(user);

        return mapToResponse(saved);
    }

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .displayName(user.getDisplayName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .status(user.getStatus())
                .createdAt(user.getCreatedAt())
                .build();
    }
}