package com.jeevi.distributed_rate_limiter.controller;

import com.jeevi.distributed_rate_limiter.dto.LoginRequest;
import com.jeevi.distributed_rate_limiter.dto.LoginResponse;
import com.jeevi.distributed_rate_limiter.dto.RegisterRequest;
import com.jeevi.distributed_rate_limiter.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {

        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return userService.login(request);
    }
}