package com.example.messaging_platform.user.controller;

import com.example.messaging_platform.user.dto.RegisterUserRequest;
import com.example.messaging_platform.user.dto.UserResponse;
import com.example.messaging_platform.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse register(@RequestBody @Valid RegisterUserRequest request) {
        return userService.register(request);
    }
}